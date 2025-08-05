package com.example.chefsflavor.ui.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.chefsflavor.Modle.RecipesData
import com.example.chefsflavor.R
import com.example.chefsflavor.ui.LikeRecipesUiState
import com.example.chefsflavor.ui.RecipesUiState
import com.example.chefsflavor.ui.RecipesViewModel
import com.example.chefsflavor.ui.bottomBar.BottomTab
import com.example.chefsflavor.ui.theme.ChefsFlavorTheme

@Composable
fun UiScreen(uiState: RecipesUiState,
             uilikeState: LikeRecipesUiState,
             onClikRecipe:(RecipesData)->Unit,
             onClikNotifications: () -> Unit,
             onClikProfile: () -> Unit,
             onClikfavoriteRecipe:(RecipesData) ->Unit,
             retryAction: () -> Unit,
             viewModel: RecipesViewModel,
             modifier: Modifier = Modifier) {
            val listLike = uilikeState.like
   // var searchQuery by remember { mutableStateOf("") }
   // val listflight = remember { mutableStateOf

    when(uiState){

        is RecipesUiState.Success -> HomeScreen(
            recipesData = uiState.recipe, recipesweetData = uiState.sweet,
            recipesChickenData = uiState.chicken,
         //   query = "",
            onClikRecipe = onClikRecipe,
            onClikNotifications = onClikNotifications,
           // onQueryChange = { onQueryChange },
            onClikProfile = onClikProfile,
            modifier = modifier,
            listfavorit = listLike,
            viewModel = viewModel ,
            onClikfavoriteRecipe = {recipesId-> onClikfavoriteRecipe(recipesId) }
        )
     //   is RecipesUiState.LogIn -> LogInScreen(query = searchQuery, onQueryChange = { searchQuery = it })

        is RecipesUiState.Loading -> LoadingScreen()
        is  RecipesUiState.Error -> ErrorScreen(retryAction = retryAction)
}




}

    fun searchtx(textSearch: String, recipesData: List<RecipesData>)
    :List<RecipesData>{
    return recipesData.filter { recipesData ->
        recipesData.title.contains(textSearch,ignoreCase = true)
    }
    }

@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               recipesData: List<RecipesData>,
               recipesweetData: List<RecipesData>,
               recipesChickenData: List<RecipesData>,
               listfavorit:Set<String>,
               onClikfavoriteRecipe:(RecipesData) ->Unit,
               onClikProfile: () -> Unit,
               onClikNotifications: () -> Unit,
               onClikRecipe: (RecipesData) -> Unit,
               viewModel: RecipesViewModel= viewModel(),
               navController: NavHostController = rememberNavController()

) {
    var selectedTab by rememberSaveable { mutableStateOf(BottomTab.Home) }


    Scaffold (
            topBar = {

            Profile(
                viewModel = viewModel,
                onClikProfile = onClikProfile,
                onClikNotifications = onClikNotifications,
                modifier = modifier.padding(top = 8.dp),

            ) },
//            bottomBar = {
//                BottomBarm(
//            selectedTab = selectedTab,
//            onTabSelected = { tab ->
//                selectedTab = tab
//                navController.navigate(tab.name) {
//                    launchSingleTop = true
//                    restoreState = true
//                    popUpTo(navController.graph.startDestinationId) {
//                        saveState = true
//                    }
//                }
//            }
//       )
//            }

          )
        {modifiers->

            var searchQuery by remember { mutableStateOf("") }
            val listrecipes = remember { mutableStateOf(recipesData)}
            val listchickenrecipes = remember { mutableStateOf(recipesChickenData)}
            val listsweetrecipes = remember { mutableStateOf(recipesweetData)}


            Column(modifier = modifier
                .padding(modifiers)
                .fillMaxSize()
                //يساعد على امكانية تمرير الشاشة الى الاسفل
                 .verticalScroll(rememberScrollState())
            ) {
                  Box(modifier = modifier.padding()) {
                    Column {
//
//                Sheet  (
//                    modifier = modifier.padding(modifiers),
//                    extendedIngredients = recipesData[0].extendedIngredients ,
//                    recipesData = recipesData[0] ,
//                    onClikBack = {}
//                )
                        Messages()

                        SearchField(
                            query = searchQuery,
                            onQueryChange = {query->
                                searchQuery=query
                                listrecipes.value = searchtx(query,recipesData,)
                                listchickenrecipes.value = searchtx(query,recipesChickenData,)
                                listsweetrecipes.value = searchtx(query,recipesweetData,)

                            }
                        )
                        Recommended(textRc = "Recommended")
                        RecipesList(
                            recipesData = listrecipes.value
                                    //اذا ممررت الكائن في الاسفل مباشرة ف حقل البحث يقدر يفلترو
                                   // recipesData
                            ,
                            onClikRecipe = onClikRecipe,
                            onClikfavoriteRecipe = {recipesId-> onClikfavoriteRecipe(recipesId) },
                            favoriteRecipe = listfavorit
                        )
                        Recommended(textRc = "Sweet Recipes")
                        RecipesList(
                            recipesData = listsweetrecipes.value
                            //اذا ممررت الكائن في الاسفل مباشرة ف حقل البحث يقدر يفلترو
                            // recipesData
                            ,
                            onClikRecipe = onClikRecipe,
                            onClikfavoriteRecipe = {recipesId-> onClikfavoriteRecipe(recipesId) },
                            favoriteRecipe = listfavorit
                        )
                        Recommended(textRc = "Chicken Recipes")
                        RecipesList(
                            recipesData = listchickenrecipes.value
                            //اذا ممررت الكائن في الاسفل مباشرة ف حقل البحث يقدر يفلترو
                            // recipesData
                            ,
                            onClikRecipe = onClikRecipe,
                            onClikfavoriteRecipe = {recipesId-> onClikfavoriteRecipe(recipesId) },
                            favoriteRecipe = listfavorit
                        )



                    }
//                    BottomBar(
//                        onClickHome = { },
//                        onClickFavorite = {},
//                        selected = "Home",
//                    )

                }

            }
        }
        


}

//
//@Composable
//fun LogInScreen(
//    onSignUpSuccess: () -> Unit,
//    modifier: Modifier = Modifier){
//
//   var name by remember { mutableStateOf("") }
//   var email by remember { mutableStateOf("") }
//   var password by remember { mutableStateOf("") }
//    var message by remember { mutableStateOf("") }
//
//
//    val auth = FirebaseAuth.getInstance()
//    val db = FirebaseFirestore.getInstance()
//
//
//    Column(verticalArrangement = Arrangement.Center,
//       horizontalAlignment = Alignment.CenterHorizontally ) {
//
//        Text("Log in",Modifier.padding(5.dp))
//
//        Card(
//            colors = CardDefaults.cardColors(Color(0x7AFFFFFF)),
//            modifier = modifier.padding(16.dp).height(190.dp)
//        ) {
//
//            TextField(
//                value = name,
//                onValueChange = {name = it},
//                placeholder = { Text("Name...") },
//                // leadingIcon = {
//                //    Icon(imageVector = Icons.Default.Search, contentDescription = "Search Icon",)
//                // },
//                singleLine = true,
//                modifier = modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 16.dp)
//                    .padding(16.dp,top = 18.dp),
//                colors = TextFieldDefaults.colors(
//                    cursorColor = Color.White,
//                    focusedIndicatorColor = Color.Transparent,
//                    unfocusedIndicatorColor = Color.Transparent,
//                    // لون الحقل بعد التركيز علية
//                    focusedContainerColor = Color(0x41FF8D00),
//                    //لون الحقل قبل التركيز علية
//                    unfocusedContainerColor = Color(0xA8E7E7E7)
//
//                ),
//                shape = RoundedCornerShape(20.dp)
//            )
//            TextField(
//                value = email,
//                onValueChange = {email = it},
//                placeholder = { Text("email ...") },
//               // leadingIcon = {
//                //    Icon(imageVector = Icons.Default.Search, contentDescription = "Search Icon",)
//               // },
//                singleLine = true,
//                modifier = modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 16.dp)
//                    .padding(16.dp,top = 18.dp),
//                colors = TextFieldDefaults.colors(
//                    cursorColor = Color.White,
//                    focusedIndicatorColor = Color.Transparent,
//                    unfocusedIndicatorColor = Color.Transparent,
//                    // لون الحقل بعد التركيز علية
//                    focusedContainerColor = Color(0x41FF8D00),
//                    //لون الحقل قبل التركيز علية
//                    unfocusedContainerColor = Color(0xA8E7E7E7)
//
//                ),
//                shape = RoundedCornerShape(20.dp)
//            )
//
//
//            TextField(
//                value = password,
//                onValueChange = {password = it},
//                placeholder = {Text("Password...")  },
////                leadingIcon = {
////                    Icon(imageVector = Icons.Default.Search, contentDescription = "Search Icon",)
////                },
//                singleLine = false,
//                modifier = modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 16.dp)
//                    .padding(16.dp,top = 8.dp),
//                colors = TextFieldDefaults.colors(
//                    cursorColor = Color.White,
//                    focusedIndicatorColor = Color.Transparent,
//                    unfocusedIndicatorColor = Color.Transparent,
//                    // لون الحقل بعد التركيز علية
//                    focusedContainerColor = Color(0x41FF8D00),
//                    //لون الحقل قبل التركيز علية
//                    unfocusedContainerColor = Color(0xA8E7E7E7)
//
//                ),
//                shape = RoundedCornerShape(20.dp)
//            )
//
//
//        }
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text("Sign Up",Modifier.padding(5.dp))
//        Button(onClick = {
//
//            auth.createUserWithEmailAndPassword(email , password,)
//                .addOnCompleteListener {task ->
//                    if(task.isSuccessful){
//                        val userId = auth.currentUser ?. uid?: return@addOnCompleteListener
//
//                    val userData = hashMapOf(
//                        "name" to name,
//                        "email" to email)
//
//                        db.collection("users").document(userId)
//
//                            .set(userData)
//                            .addOnSuccessListener {
//                                message="تم إنشاء حساب جديد"
//                                onSignUpSuccess()
//
//                            }
//                            .addOnFailureListener{
//                                message="فشل إنشاء حساب جديد"
//                            }
//                    }else{
//                        Log.d("SingUp", "createUserWithEmailAndPassword: ${task.exception?.message}")
//                    }
//                }
//        },
//
//            colors = ButtonColors(
//            contentColor = Color.White,
//            containerColor = Color(0xFFFF8D00),
//            disabledContainerColor = Color.Transparent,
//            disabledContentColor = Color.Transparent,
//        ), modifier = Modifier.padding(16.dp),
//            enabled = isFormValid,
//            shape = RoundedCornerShape(14.dp)
//
//        ) {
//            Text("انشاء حساب")
//        }
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text(text = message, color = Color.Red)
//    }
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ChefsFlavorTheme {

    }
}



//
@Composable
fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit={},
    modifier: Modifier = Modifier
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("Search...") },
        leadingIcon = {
            Icon(imageVector = Icons.Default.Search, contentDescription = "Search Icon",)
        },
        singleLine = true,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp),
        colors = TextFieldDefaults.colors(
            cursorColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            // لون الحقل بعد التركيز علية
            focusedContainerColor = Color(0x41FF8D00),
            //لون الحقل قبل التركيز علية
            unfocusedContainerColor = Color(0x4ACBCBCB)

        ),
        shape = RoundedCornerShape(25.dp)
    )
}
//
@Composable
fun Recommended(modifier: Modifier = Modifier,textRc:String) {
    Column(
        modifier = modifier
            .padding(16.dp,),
        horizontalAlignment = Alignment.Start,){

        Text(text = textRc,
            fontSize = 19.sp,
            lineHeight = 25.sp,
            fontWeight = FontWeight.Bold,
        )
    }

}
//
@Composable
fun Messages(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(horizontal = 16.dp,)
            .padding(bottom = 16.dp),
        horizontalAlignment = Alignment.Start,){

            Text(text = "What Do You Want To \n Cook Today?",
                fontSize = 20.sp,
                lineHeight = 25.sp,
                fontWeight = FontWeight.Bold,
            )
    }

}


@Composable
fun ProfileScreen(modifier: Modifier = Modifier,
                  viewModel: RecipesViewModel= viewModel()) {

    val uid = viewModel.userProfile
    Column(modifier = modifier.padding(top = 10.dp)){
        Row(modifier = modifier.padding(18.dp,top = 30.dp,)) {

            // الصورة داخل كرت دائري
            Card(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Transparent),
                shape = RoundedCornerShape(50),

                ) {
                Image(
                    painter = painterResource(id = R.drawable.rectangle),
                    contentDescription = "",
                    contentScale = ContentScale.Crop,

                    )
            }

            // النصوص بجانب الصورة
            Column(
                modifier = Modifier.padding(start = 12.dp,bottom = 25.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = "Good Evening",
                    fontSize = 10.sp,
                    color = Color.Gray
                )
                Text(
                    text = uid.name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.Black
                )
            }
        }

        Card(colors = CardDefaults.cardColors(Color.White),
            modifier = Modifier.padding(16.dp).fillMaxWidth()) {
        Column()
        {

            Text(text = "UserName:\n${uid.name}",modifier = Modifier.padding(8.dp))


            Text(text = "Password:\n${uid.password}",modifier = Modifier.padding(8.dp))

            Text(text = "Email:\n${uid.email}",modifier = Modifier.padding(8.dp))

//            Button(
//                onClick = {
//                    //viewModel.LogOut()
//                },
//                content =
//            )
        }


        }


    }


}

@Composable
fun NotificationsScreen(modifier: Modifier = Modifier) {
    Column(verticalArrangement =Arrangement.Center,
        horizontalAlignment =  Alignment.CenterHorizontally
         ) {
        Text("Notifications Screen")
    }
}


//
@Composable
fun Profile(modifier: Modifier = Modifier,onClikProfile:()->Unit,
            onClikNotifications: () -> Unit,
            viewModel: RecipesViewModel= viewModel(),) {
    LaunchedEffect(Unit) {
        viewModel.UserProfileData()
    }
       val uid =viewModel.userProfile
//    Card(
//        modifier = modifier
//            .fillMaxWidth().padding(top = 40.dp, bottom = 13.dp),
//            //.padding(vertical = 11.dp, horizontal = 13.dp),
//        shape = RoundedCornerShape(7.dp),
//        colors = CardDefaults.cardColors(Color.Transparent)
//    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = 30.dp,
                    bottom = 13.dp
                )
                .padding(horizontal = 8.dp)
                .background(Color.Transparent)
        ) {

            // ✅ Row للصورة + النص
            Row(verticalAlignment = Alignment.CenterVertically) {

                // الصورة داخل كرت دائري
                Card(
                    modifier = Modifier
                        .size(50.dp)
                        .background(Color.Transparent)
                        .clickable { onClikProfile() },
                    shape = RoundedCornerShape(50),

                ) {
                    Image(
                        painter = painterResource(id = R.drawable.rectangle),
                        contentDescription = "",
                        contentScale = ContentScale.Crop,

                    )
                }

                // النصوص بجانب الصورة
                Column(
                    modifier = Modifier.padding(start = 12.dp,bottom = 25.dp),
                    verticalArrangement = Arrangement.Top
                ) {
                    Text(
                        text = "Good Evening",
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = uid.name,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Black
                    )
                }
            }

            // ✅ أيقونة الإشعار داخل كرت
            Card(
                modifier = Modifier
                    .padding(8.dp)
                    .align(Alignment.Top),
                shape = RoundedCornerShape(7.dp),
                colors = CardDefaults.cardColors(Color(0x85FF8D00))
            ) {
                IconButton(onClick = onClikNotifications, modifier = Modifier.size(30.dp)) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "",
                        tint = Color.White,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }
        }
    //}

}


//
@Composable
fun RecipesList(recipesData: List<RecipesData>,
                onClikRecipe:(RecipesData)->Unit,
                favoriteRecipe: Set<String>,
                onClikfavoriteRecipe:(RecipesData)->Unit,

                modifier: Modifier = Modifier){
    LazyRow(){
        items(recipesData){ recipe->
            
            val isfavorite = favoriteRecipe.contains(recipe.id.toString())
            
            RecipesCard(
                onClikRecipe = { onClikRecipe(recipe) },
                recipesData = recipe,
                favorite = isfavorite,
                modifier = modifier.padding(0.dp),
                onClikRecipeFavorite = { onClikfavoriteRecipe(recipe) }
                //.padding(top = 100.dp)
            )
        }

    }

}
//
@Composable
fun RecipesCard(recipesData: RecipesData, modifier: Modifier = Modifier,
                onClikRecipe:()->Unit,
                onClikRecipeFavorite:()->Unit,
                favorite:Boolean

                ) {
    Column {
        Card(
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
            .size(160.dp, 160.dp)
            .padding(8.dp),
        //خلقية شفاشة
        colors = CardDefaults.cardColors(Color.Transparent),
        onClick = onClikRecipe
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(recipesData.image)
                    .crossfade(true)
                    .build(),
                contentDescription = recipesData.title,
                modifier = Modifier.fillMaxSize(),
                placeholder = painterResource(R.drawable.fork_plate_spoon_icon_illustration_vector) ,
                error =  painterResource(R.drawable.fork_plate_spoon_icon_illustration_vector),
                contentScale = ContentScale.Crop,
            )

//            Image(
//                painter = painterResource(R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),
//                contentDescription = "",
//                contentScale = ContentScale.Crop, // مهم لقص الصورة بما يناسب الحجم
//                modifier = Modifier.fillMaxSize()
//            )
           // var favorite by remember { mutableStateOf(false) }

            IconButton(onClick = onClikRecipeFavorite,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(0.dp)) {
                Icon(imageVector = if (favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    tint = if (favorite)Color(0xE4FF8D00) else Color.White,
                    contentDescription ="",
                )
            }
            Text(
                    text = recipesData.title,
            fontSize = 13.sp,
            color = Color.White,
            modifier = Modifier
                //
                  .align(Alignment.BottomStart)
                .padding(top = 8.dp, start = 13.dp, bottom = 27.dp)
            .shadow(elevation =10.dp),
            maxLines =  1,
            overflow = TextOverflow.Ellipsis

            )
            Text(text="${recipesData.readyInMinutes}:min" ,
                color = Color.White,
                fontSize = 10.sp,
                // fontWeight = FontWeight.Bold
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(bottom = 8.dp, start = 13.dp)
               // .shadow(elevation =1.dp)
            )



        }

    }
       // var expanded by remember { mutableStateOf(false) }




//        Text(
//            text = recipesData.sourceName,
//            fontSize = 8.sp,
//            color = Color.Black,
//            modifier = Modifier
//               // .align(Alignment.BottomStart)
//                .padding(bottom = 0.dp, start = 18.dp)
//            //.shadow(elevation = 1.dp)
//
//        )




    }

}
//
@Composable
fun LoadingScreen(modifier: Modifier = Modifier){
    var loading by remember { mutableStateOf(true) }
    if (!loading) return
    Box (
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        CircularProgressIndicator(
            modifier = Modifier.size(30.dp),
            color = MaterialTheme.colorScheme.surface,
            trackColor = MaterialTheme.colorScheme.scrim

        )  }

}
//
@Composable
fun ErrorScreen(modifier: Modifier = Modifier,
           retryAction: () -> Unit){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Error", modifier = modifier)
            Button(onClick = retryAction){
                Text(text = "Retry")
            }

        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreviw() {
    ChefsFlavorTheme {

        Grp()


    }
}
