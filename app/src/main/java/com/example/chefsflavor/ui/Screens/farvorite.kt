package com.example.chefsflavor.ui.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.chefsflavor.Modle.RecipesData

@Composable
fun FavoriteScreen(recipesData: List<RecipesData>,
                   onClikfavoriteRecipe:(RecipesData) ->Unit,
                   onClikRecipe:(RecipesData)->Unit,
                   listfavorit:Set<String>,
//                   recipesweetData: List<RecipesData>,
//                   recipesChickenData: List<RecipesData>,
) {

       Column(horizontalAlignment = Alignment.CenterHorizontally,
           verticalArrangement = Arrangement.Top,modifier = Modifier.padding(top =50.dp )) {
           if (recipesData.isEmpty()) {
           Box(
               modifier = Modifier.fillMaxSize().padding(),
               contentAlignment = Alignment.Center
           ) {

               Text("لا توجد وصفات مفضلة حتى الآن", color = Color.Gray)
           }
       } else {
           Recipesfarvorit(
               recipesData = recipesData,
               onClikRecipe = onClikRecipe,
               onClikfavoriteRecipe = {recipesId-> onClikfavoriteRecipe(recipesId) },
               favoriteRecipe = listfavorit)
          }
       }
}





@Composable
fun Recipesfarvorit(recipesData: List<RecipesData>,
                onClikRecipe:(RecipesData)->Unit,
                favoriteRecipe: Set<String>,
                onClikfavoriteRecipe:(RecipesData)->Unit,

                modifier: Modifier = Modifier
){
    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ){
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