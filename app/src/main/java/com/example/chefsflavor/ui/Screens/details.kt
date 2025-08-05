package com.example.chefsflavor.ui.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.chefsflavor.Modle.ExtendedIngredients
import com.example.chefsflavor.Modle.RecipesData
import com.example.chefsflavor.R
import com.example.chefsflavor.ui.theme.ChefsFlavorTheme


@Composable
fun Grp() {
    Box(){
        Column(Modifier.background(Color.Gray)) {
            Box(    modifier = Modifier.fillMaxWidth().fillMaxHeight(),) {

                Image(painter = painterResource(id = R.drawable.e6a53dfc81caf57e9c8e5ea22677d1dd_w750_h500),contentDescription ="",
                    modifier = Modifier.fillMaxWidth().height(280.dp),
                )


                Card(
                    shape = RoundedCornerShape(30.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .padding(horizontal = 0.dp)
                        .offset(y = 240.dp) // نزّلها قليلاً لتظهر فوق الصورة
                        .fillMaxWidth()
                ) {


                    Titls(
                        titl =  "Description ",
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    TimeStar(
                        time = 3,
                        likse =1.3
                    )
                    Titls(titl = "Description ")

                    Text("\"Description \"DescriptionDescriptionvvvDescriptionDescriptionDescription")

                    Titls(titl = "Ingredients")


                }
            }
        }
        Card(
            shape = RoundedCornerShape(0.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .padding(horizontal = 0.dp)
                .offset(y = 460.dp) // نزّلها قليلاً لتظهر فوق الصورة
                .fillMaxWidth()
        ) {


            Titls(
                titl =  "Description ",
                modifier = Modifier.padding(top = 16.dp)
            )

            TimeStar(
                time = 3,
                likse =1.3
            )
            Titls(titl = "Description ")

            Text("\"Description \"DescriptionDescriptionvvvDescriptionDescriptionDescription")

            Titls(titl = "Ingredients")



        }

    }

}






@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun  DetailsScreen(
    extendedIngredients: List<ExtendedIngredients>,
    recipesData: RecipesData,
    onClikBack: () -> Unit,
    modifier: Modifier = Modifier,) {

    LazyColumn(
        modifier = modifier
            .padding().background(Color.Transparent
            ).fillMaxSize(),

        //.verticalScroll(rememberScrollState()) // دعم التمرير
    ) {


        // كل المكونات
        item (){
            Box {
//                ImageRecipe(
//                    onClikBack = onClikBack,
//                    recipesData = recipesData
//                )

                Card(
                    shape = RoundedCornerShape(30.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = modifier
                        .padding(horizontal = 0.dp)
                        .offset(y = 350.dp) // نزّلها قليلاً لتظهر فوق الصورة
                        .fillMaxWidth()
                ) {


                    Titls(
                        titl = recipesData.title,
                        modifier = Modifier.padding(top = 16.dp)
                    )

                    val likes = recipesData.aggregateLikes?.toDouble() ?: 0.0
                    TimeStar(
                        time = recipesData.readyInMinutes,
                        likse = likes
                    )
                    Titls(titl = "Description ")

                    Description(
                        recipesData = recipesData,
                    )

                    Titls(titl = "Ingredients")


                }
            }
        }
        items(extendedIngredients,) { ingredient ->

            Ingredients(extendedIngredients = ingredient)

        }


    }

}


@Composable
fun  Sheet(
    modifier: Modifier = Modifier,
    extendedIngredients: List<ExtendedIngredients>,
    recipesData: RecipesData,
    favoriteRecipe:Set<String>,
    onClikfavoriteRecipe:(RecipesData)->Unit,
    onClikBack: () -> Unit,

    ) {
    val isfavorite = favoriteRecipe.contains(recipesData.id.toString())



    LazyColumn (modifier = modifier.fillMaxSize().padding(top = 0.dp)//.verticalScroll(rememberScrollState())
     ){
         item {
             Box() {

                 ImageRecipe(
                     onClikBack = onClikBack,
                     recipesData = recipesData,
                     favorite = isfavorite,
                     onClikfavorite = {onClikfavoriteRecipe(recipesData)}
                 )

                 Card(
                     shape = RoundedCornerShape(30.dp),
                     colors = CardDefaults.cardColors(containerColor = Color.White),
                     modifier = modifier.padding(top = 275.dp)
                         .fillMaxWidth()
                 ) {


                     Titls(
                         titl = recipesData.title,
                         modifier = Modifier.padding(top = 24.dp)
                     )

                     val likes = recipesData.aggregateLikes?.toDouble() ?: 0.0
                     TimeStar(
                         time = recipesData.readyInMinutes,
                         likse = likes
                     )
                     Titls(titl = "Description ")

                     Description(
                         recipesData = recipesData,
                     )

                    Titls(titl = "Ingredients")

//                     LazyColumn(
//                         modifier = Modifier
//                             .fillMaxWidth()
//                             .weight(1f)
//                     ) {
//                         items(extendedIngredients) { ingredient ->
//                             Ingredients(extendedIngredients = ingredient)
//                         }
//
//                     }

//             IngredientsList(
//                 extendedIngredients = extendedIngredients
//             )

                 }
             }

         }
             items(extendedIngredients,) { ingredient ->

                 Ingredients(extendedIngredients = ingredient)
             }


     }




//    LazyColumn(
//        modifier = modifier
//            .background(Color.Gray)
//    ) {
//        item {
//            Box {
//                // صورة الوصفة في الخلف
//                ImageRecipe(
//                    onClikBack = onClikBack,
//                    recipesData = recipesData
//                )
//
//                // البطاقة البيضاء فوق الصورة
//                Card(
//                    shape = RoundedCornerShape(30.dp),
//                    colors = CardDefaults.cardColors(containerColor = Color.White),
//                    modifier = Modifier
//                        .padding(horizontal = 0.dp)
//                        .offset(y = 350.dp) // نزّلها قليلاً لتظهر فوق الصورة
//                        .fillMaxWidth()
//                ) {
//                    Column(modifier = Modifier.padding(0.dp)) {
//                        Titls(
//                            titl = recipesData.title,
//                            modifier = Modifier.padding(top = 16.dp)
//                        )
//
//                        val likes = recipesData.aggregateLikes?.toDouble() ?: 0.0
//                        TimeStar(
//                            time = recipesData.readyInMinutes,
//                            likse = likes
//                        )
//
//                        Titls(titl = "Description ")
//                        Description(recipesData = recipesData)
//
//                        Titls(titl = "Ingredients")
//                    }
//                }
//            }
//        }
//
//        // قائمة المكونات
//        items(extendedIngredients) { ingredient ->
//            Card(
//                shape = RoundedCornerShape(30.dp),
//                colors = CardDefaults.cardColors(containerColor = Color.White),
//                modifier = Modifier.padding(8.dp)
//            ) {}
//                Ingredients(extendedIngredients = ingredient)
//
//        }
//    }



//       LazyColumn(
//            modifier = modifier
//                .padding().background(Color.Transparent
//                ),
//
//               //.verticalScroll(rememberScrollState()) // دعم التمرير
//        ) {
//
//           item{}
//            // كل المكونات
//            item {
//                Box {
//                    ImageRecipe(
//                        onClikBack = onClikBack,
//                        recipesData = recipesData
//                    )
//
//                    Card(
//                        shape = RoundedCornerShape(30.dp),
//                        colors = CardDefaults.cardColors(containerColor = Color.White),
//                        modifier = modifier
//                            .padding(horizontal = 0.dp)
//                            .offset(y = 350.dp) // نزّلها قليلاً لتظهر فوق الصورة
//                            .fillMaxWidth()
//                    ) {
//
//
//                        Titls(
//                            titl = recipesData.title,
//                            modifier = Modifier.padding(top = 16.dp)
//                        )
//
//                        val likes = recipesData.aggregateLikes?.toDouble() ?: 0.0
//                        TimeStar(
//                            time = recipesData.readyInMinutes,
//                            likse = likes
//                        )
//                        Titls(titl = "Description ")
//
//                        Description(
//                            recipesData = recipesData,
//                        )
//
//                        Titls(titl = "Ingredients")
//
//
//                    }
//                }
//            }
//
//           items(extendedIngredients) { ingredient ->
//               Card(shape = RoundedCornerShape(30.dp),
//                   colors = CardDefaults.cardColors(containerColor = Color.White )
//               ){
//                   Ingredients(extendedIngredients = ingredient)
//
//               }

           }


//            IngredientsList(
//                extendedIngredients = extendedIngredients
//
//            )

        //}




//}



@Composable
fun  ImageRecipe(
    modifier: Modifier = Modifier,
    recipesData: RecipesData,
    onClikBack: () -> Unit,
    favorite:Boolean,
    onClikfavorite: () -> Unit,

    ) {
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = modifier) {
        Box{


            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(recipesData.image)
                    .crossfade(true)
                    .build(),
                contentDescription = recipesData.title,
                modifier = Modifier.fillMaxWidth().height(350.dp),
                // placeholder = painterResource(R.drawable.group_7) ,
                error =  painterResource(R.drawable.fork_plate_spoon_icon_illustration_vector),
                contentScale = ContentScale.Crop,
            )


            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.padding( top = 28.dp).fillMaxWidth().padding(horizontal = 8.dp)) {


                Card(colors = CardDefaults.cardColors(Color(0xBAFFFFFF)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = modifier.size(38.dp)

                    ) {
                    IconButton(onClick = onClikBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack ,
                            tint = Color.Black,
                            contentDescription = "Back",
                            modifier = Modifier.size(24.dp),
                        )
                    }
                }

                Card(colors = CardDefaults.cardColors(Color(0xB9FFFFFF)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = modifier.size(38.dp)

                ) {
                   // var favorite by remember { mutableStateOf(false) }

                    IconButton(onClick = {onClikfavorite()}) {
                        Icon(
                            imageVector =if (favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder ,
                            tint =  if (favorite)Color(0xE4FF8D00) else Color.Black,
                            contentDescription = "favorite",
                            modifier = Modifier.size(24.dp),
                        )
                    }
                }

            }
        }
    }

}

@Composable
fun  Titls(
    modifier: Modifier = Modifier,
    titl:String
    ) {
    Row(verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End){
        Text(
            text = titl,
            fontWeight = FontWeight.Bold,
            fontSize =19.sp ,
            lineHeight = 25.sp,
           // style = TextStyle.Default,
            color = Color.Black,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = modifier.padding(10.dp)
        )

    }

}

@Composable
fun  TimeStar(
    modifier: Modifier = Modifier,
    time:Int,
    likse:Double


    ) {
    Row(
        modifier=modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End,

    ) {
        Row(modifier =Modifier.padding(8.dp)) {
            Image(
                painter = painterResource(id = R.drawable.timeclock_tiemp_3924),
                contentDescription = "",
                contentScale = ContentScale.Crop,
                modifier = modifier.size(20.dp),
                //تغيير لون الصورة
                colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.Gray)
            )
//            Text(text = "Time ",
//                fontSize = 19.sp,
//                color = Color.Gray,
//                fontWeight = FontWeight.Bold
//            )
            Text(text="${time}:min" ,
                color = Color.Gray,
                fontSize = 12.sp
               // fontWeight = FontWeight.Bold
            )

        }

        Row(modifier =Modifier.padding(8.dp)) {
            Icon(
                imageVector = Icons.Default.Star,
                tint = Color(0xFFFFC400),
                contentDescription = "Star",
                modifier =modifier.size(20.dp)
            )
            Text(text = "${likse}" ,
                fontWeight = FontWeight.Bold)
        }

    }

}


@Composable
fun  Description(
    modifier: Modifier = Modifier,
    recipesData: RecipesData
    ) {
    var expanded by remember { mutableStateOf(false) }

    Card(colors = CardDefaults
        .cardColors(containerColor = Color.Transparent),
        onClick = {expanded = !expanded}
        ) {
        Text(
            text = recipesData.instructions?: "No instructions available." ,
            modifier = modifier.padding(8.dp, bottom = 8.dp),
            color = Color.Black,
            //  fontSize = TODO(),
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Light,
            lineHeight = 26.sp,
            overflow = TextOverflow.Ellipsis,
            //التحكم في  النص و كم سطر حينعرض فبل النقر
            maxLines = if (expanded) Int.MAX_VALUE else 5


        )
        //دالة توسيع البطاقة
//        AnimatedVisibility(visible = expanded)
//
//        {
//            Text(
//                text = recipesData.summary?: "No instructions available." ,
//                modifier = modifier.padding(8.dp, bottom = 8.dp),
//                color = Color.Black,
//                //  fontSize = TODO(),
//                fontStyle = FontStyle.Normal,
//                fontWeight = FontWeight.Light,
//                lineHeight = 26.sp,
//                overflow = TextOverflow.Ellipsis,
//            )
//        }
        }

}




@Composable
fun IngredientsList(
    extendedIngredients: List<ExtendedIngredients>
) {
    LazyRow( modifier= Modifier. fillMaxHeight()) {
        items(extendedIngredients) { ingredient ->
            Ingredients(extendedIngredients = ingredient)
        }
    }
}




//بطاقة مكونات الوصفة
@Composable
fun  Ingredients(
    modifier: Modifier = Modifier,
 //   //recipesData: RecipesData,
    extendedIngredients: ExtendedIngredients

    ) {
    Card(
        colors = CardDefaults.cardColors(Color.White),
        //shape = RoundedCornerShape(15.dp),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
                ,

            ) {



                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data("https://spoonacular.com/cdn/ingredients_100x100/${extendedIngredients.image}")
                        .crossfade(true)
                        .build(),
                    contentDescription = extendedIngredients.name,
                    modifier = Modifier.size(50.dp).fillMaxHeight()
                        .padding(4.dp).clip(RoundedCornerShape(35.dp)),
                    // placeholder = painterResource(R.drawable.group_7) ,
                    error =  painterResource(R.drawable.rectangle),
                    contentScale = ContentScale.Crop,
                )

//
                Text(
                    text = extendedIngredients.name,
                    fontWeight = FontWeight.Light,
                    fontSize = 15.sp,
                    modifier = Modifier
                    )
            }
            Text(text = "${extendedIngredients.amount} ${extendedIngredients.unit}",
                modifier = Modifier.padding(4.dp),
                fontSize = 10.sp,
                color = Color.Gray
                )




        }
        Divider(color = Color(0x19888888), )

    }


}
//
@Composable
fun  Steps(
    modifier: Modifier = Modifier,
    steps:String
) {
    Column {

    }
}












@Preview(showBackground = true)
@Composable
fun GreetingPrevi() {
    ChefsFlavorTheme {

        Grp()


    }
}
