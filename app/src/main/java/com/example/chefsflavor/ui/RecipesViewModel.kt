package com.example.chefsflavor.ui

import UserPreferencesRepository
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.chefsflavor.ChefApplication
import com.example.chefsflavor.Modle.RecipesData
import com.example.chefsflavor.data.RecipesDataRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException


sealed interface RecipesUiState {
    data class Success(
        val recipe : List<RecipesData>,
        val sweet : List<RecipesData>,
        val chicken : List<RecipesData>
        ) : RecipesUiState
  //  object LogIn:RecipesUiState
    object Loading : RecipesUiState
    object Error : RecipesUiState
}

class RecipesViewModel(
    val recipesDataRepository: RecipesDataRepository,
    val userPreferencesRepository: UserPreferencesRepository

    ): ViewModel() {

    var uiState : RecipesUiState by mutableStateOf(RecipesUiState.Loading)
    private set
    fun getRecipes(){
        viewModelScope.launch {
            uiState = RecipesUiState.Loading
          //  uiState =RecipesUiState.LogIn
            uiState=try {
                RecipesUiState.Success(
                    recipe = recipesDataRepository.getRandomRecipes(),
                    sweet = recipesDataRepository.getSweetRecipes(),
                    chicken = recipesDataRepository.getChickenRecipes()
                    )
            }catch (e : IOException){
                RecipesUiState.Error
            }catch (e: HttpException){
                RecipesUiState.Error
            }
        }
    }


    val likeUistate: StateFlow<LikeRecipesUiState> =
        userPreferencesRepository.likeRecipe.map {likeRecipe ->
        LikeRecipesUiState(likeRecipe)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LikeRecipesUiState(emptySet())
    )
    fun like(recipesId:String){
        viewModelScope.launch {
            userPreferencesRepository.like(recipesId)
        }
    }

val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()

    var userProfile by mutableStateOf(UserProfile())
        private set

    fun UserProfileData(){

        val uid = auth.currentUser?.uid?:return

        db.collection("users").document(uid).get()
            .addOnSuccessListener {document->
                if (document.exists()){
                    val name = document.getString("name") ?: ""
                    val email = document.getString("email")?: ""
                    val password = document.getString("password")?: ""
                    userProfile = UserProfile(name,email,password)

                }
            }

    }


    companion object {
        val Factory : ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]as ChefApplication)
                val recipesDataRepository = application.container.recipesDataRepository

                RecipesViewModel(recipesDataRepository = recipesDataRepository,
                    userPreferencesRepository = application.userPreferencesRepository)
            }
        }

    }

}



//بيانات الوصفات المفضلة
    data class LikeRecipesUiState(
        val like: Set<String>,
        val likeRecipes: String = if (like.isNotEmpty()) "Liked" else "Not Liked"
    )

data class UserProfile(
    val name: String = "",
    val email: String = "",
    val password: String = ""
)

