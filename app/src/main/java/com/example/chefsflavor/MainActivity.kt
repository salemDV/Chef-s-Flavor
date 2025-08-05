package com.example.chefsflavor

import ChefApp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chefsflavor.ui.RecipesViewModel
import com.example.chefsflavor.ui.bottomBar.BottomTab
import com.example.chefsflavor.ui.theme.ChefsFlavorTheme
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        FirebaseApp.initializeApp(this)
        setContent {
            ChefsFlavorTheme {
                var selectedTab by remember { mutableStateOf(BottomTab.Home) }



                val viewModel: RecipesViewModel = viewModel(factory = RecipesViewModel.Factory)
                    LaunchedEffect(Unit) {
                        viewModel.getRecipes()
                    }




                ChefApp(
                    favorite = { recipeId ->
                        viewModel.like(recipeId)
                    }
                )


//                UiScreen(
//                        modifier = Modifier.padding(),
//                        uiState = viewModel.uiState,
//                        onClikRecipe = {
//
//                        },
//                        onClikNotifications = {
//
//                        },
//                        onClikProfile = {
//
//                                        },
//                        onQueryChange = {
//
//                        },
//                        retryAction = {
//                            viewModel.getRecipes()}
//
//                    )
               }

        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ChefsFlavorTheme {
        Greeting("Android")
    }
}