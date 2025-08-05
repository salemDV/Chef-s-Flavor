package com.example.chefsflavor.data

import com.example.chefsflavor.Modle.RecipesData
import com.example.chefsflavor.notwork.RecipesApiService

interface RecipesDataRepository {
    suspend fun getRandomRecipes():List<RecipesData>
    suspend fun getSweetRecipes():List<RecipesData>
    suspend fun getChickenRecipes():List<RecipesData>
}
private val Keytwo = "68511de6cb0a493b865df59fc81a6909"
private val Key = "87814e947d6d42629e3c4df804797bb8"


class NetworkRecipesRepository(val recipesApiService : RecipesApiService):RecipesDataRepository{

    override suspend fun getRandomRecipes(): List<RecipesData> {
        val recipes=recipesApiService.getRandomRecipes(
            apiKey = Key,
            number = 5
        )
        return recipes.recipes

    }

    override suspend fun getSweetRecipes(): List<RecipesData> {
        val recipes=recipesApiService.getSweetRecipes(
            apiKey = Key,
            number = 5 ,
            tags = "dessert",
        )
        return recipes.recipes
    }

    override suspend fun getChickenRecipes(): List<RecipesData> {
        val recipes=recipesApiService.getChickenRecipes(
            apiKey =Key ,
            number = 5,
            tags = "chicken",

        )
        return recipes.recipes
    }

}
