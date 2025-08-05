
import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.chefsflavor.ui.RecipesUiState
import com.example.chefsflavor.ui.RecipesViewModel
import com.example.chefsflavor.ui.Screens.FavoriteScreen
import com.example.chefsflavor.ui.Screens.LogInScreen
import com.example.chefsflavor.ui.Screens.NotificationsScreen
import com.example.chefsflavor.ui.Screens.ProfileScreen
import com.example.chefsflavor.ui.Screens.Sheet
import com.example.chefsflavor.ui.Screens.SignUpScreen
import com.example.chefsflavor.ui.Screens.UiScreen
import com.example.chefsflavor.ui.bottomBar.BottomBarm
import com.example.chefsflavor.ui.bottomBar.BottomTab
import com.google.firebase.auth.FirebaseAuth

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ChefApp(
    viewModel : RecipesViewModel = viewModel(),
    favorite: (String)-> Unit,
    navController: NavHostController = rememberNavController()
) {
    val user = FirebaseAuth.getInstance().currentUser
    val isVerified = user?.isEmailVerified == true


        val startDestination = if (user != null && isVerified) {
            "LogInScreen"

        } else {
            "SignUp"

        }



    val auth = FirebaseAuth.getInstance()
    val isLogIn = auth.currentUser != null && auth.currentUser?.isEmailVerified == true

    val likeUiState by viewModel.likeUistate.collectAsState()
    var selectedTab by rememberSaveable { mutableStateOf(BottomTab.Home) }



        NavHost(
            navController = navController,
            //بعدين لازم نشوف طريقة ماتخلي شاشة تسجيل الدخول تتكرر عن كل مرة يتم فيها اعادة تشغيل البرنامج
            startDestination = if (isLogIn)BottomTab.Home.name else "LogInScreen",
            modifier = Modifier
                .fillMaxSize()
                //.verticalScroll(rememberScrollState())
                .padding()
        ) {

            composable("LogInScreen") {

                LogInScreen(

                    onLoginSuccess = {
                        Log.d("NAVIGATION", "تم استدعاء LogInScreen")

                        navController.navigate(BottomTab.Home.name) {
//                        //هذه السطر يزيل الشاشة من المكدسة بحيث حتى لو رجعة ما يرجع لهذه الشاشة وبكذا نتأكد انها ما ماتتكرر
                            popUpTo("LogInScreen") {
                                inclusive = true
                            }
                        }

                    }, onSignUpClick = {
                        navController.navigate("SignUp")
                    }
                )

            }

            composable("SignUp") {

                SignUpScreen(

                    onSignUpSuccess = {
                        Log.d("NAVIGATION", "تم استدعاء onSignUpSuccess")
                        navController.navigate("") {
                            // navController.navigate("LogInScreen") {
//                            //هذه السطر يزيل الشاشة من المكدسة بحيث حتى لو رجعة ما يرجع لهذه الشاشة وبكذا نتأكد انها ما ماتتكرر
                            popUpTo("SignUp") {
                                inclusive = true
                            }
                        }

                    },
                    onLogInClick = {
                        navController.navigate("LogInScreen") {
                            popUpTo("LogInScreen") {
                                inclusive = true
                            }
                        }
                    }
                )

            }
            composable(route = BottomTab.Home.name) {
                Scaffold(

                    bottomBar = {
                        BottomBarm(
                            selectedTab = selectedTab,
                            onTabSelected = { tab ->
                                selectedTab = tab
                                navController.navigate(tab.name) {
                                    launchSingleTop = true
                                    restoreState = true
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                }
                            }
                        )
                    }, containerColor = Color.Transparent


                ) {//innerPadding->
                    UiScreen(
                        uiState = viewModel.uiState,
                        onClikRecipe = { recipe ->
                            navController.navigate("details/${recipe.id}")
                        },
                        onClikNotifications = { navController.navigate("Notifications") },
                        onClikProfile = {
                            navController.navigate("ProfileScreen")
                        },
                        //  onQueryChange = {},
                        retryAction = { viewModel.getRecipes() },
                        // listLike =,
                        onClikfavoriteRecipe = { recipesId ->
                            favorite(recipesId.id.toString())
                        },
                        uilikeState = likeUiState,
                        viewModel = viewModel
                    )
                }
            }

            composable("ProfileScreen") {
                ProfileScreen(
                    // onClikBack = { navController.navigateUp() },
                    viewModel = viewModel

                )

            }
            composable("Notifications") {
                NotificationsScreen()


            }


            composable(BottomTab.Favorite.name) {
                Scaffold(

                    bottomBar = {
                        BottomBarm(
                            selectedTab = selectedTab,
                            onTabSelected = { tab ->
                                selectedTab = tab
                                navController.navigate(tab.name) {
                                    launchSingleTop = true
                                    restoreState = true
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                }
                            }
                        )
                    }, containerColor = Color.Transparent


                ) {//innerPadding->


//                val recipesChicken = (viewModel.uiState as? RecipesUiState.Success)?.chicken ?: emptyList()
                    //  val recipes = (viewModel.uiState as? RecipesUiState.Success)?.let {
//                    state ->
//                    state.recipe + state.sweet + state.chicken
//                }
                    val allRecipes = (viewModel.uiState as? RecipesUiState.Success)?.let {
                        it.recipe + it.sweet + it.chicken
                    } ?: emptyList()


                    val favorites = viewModel.likeUistate.collectAsState().value.like
                    val filteredFavorites = allRecipes.filter { it.id.toString() in favorites }


                    FavoriteScreen(
                        recipesData = filteredFavorites,
                        onClikRecipe = { recipe ->
                            navController.navigate("details/${recipe.id}")
                        },
                        onClikfavoriteRecipe = { recipe ->
                            viewModel.like(recipe.id.toString())
                        },
                        listfavorit = favorites,
                    )
                }
            }


            composable(
                route = "details/{recipeId}",
                arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
            ) { backStackEntry ->

                val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: return@composable

                // val recipe = (viewModel.uiState as? RecipesUiState.Success)?.recipe?.firstOrNull{it.id == recipeId}
                val recipe = (viewModel.uiState as? RecipesUiState.Success)?.let { state ->
                    (state.recipe + state.sweet + state.chicken)
                        .firstOrNull { it.id == recipeId }
                }
                recipe?.let {
                    Sheet(
                        extendedIngredients = it.extendedIngredients,
                        recipesData = it,
                        onClikBack = { navController.navigateUp() },
                        favoriteRecipe = likeUiState.like,
                        onClikfavoriteRecipe = { recipesId ->
                            favorite(recipesId.id.toString())
                        }
                        // onClikFavor = {}
                    )
                }


            }

        }

        //}

}

