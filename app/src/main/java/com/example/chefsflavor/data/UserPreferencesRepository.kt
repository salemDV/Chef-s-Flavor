
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class UserPreferencesRepository(
    private val dataStore: DataStore<Preferences>
) {
    //2
    val likeRecipe : Flow<Set<String>> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                Log.e(TAG, "Error reading preferences", exception)
                emit(emptyPreferences())
            } else {
                throw exception
            }

    }
    .map { preferences ->
        preferences[LIKE_RECIPES]?: emptySet()
        }

//3
    suspend fun like(recipesId:String){
        dataStore.edit { preferences ->
            val currentLikes = preferences[LIKE_RECIPES]?: emptySet()

            val newLikes = if (recipesId in currentLikes){
                currentLikes - recipesId
            }else{
                currentLikes + recipesId
            }
            preferences[LIKE_RECIPES] = newLikes
        }

    }


//1
    companion object{
        private val LIKE_RECIPES = stringSetPreferencesKey("like_recipes")
        const val TAG = "UserPreferencesRepo"

    }



}