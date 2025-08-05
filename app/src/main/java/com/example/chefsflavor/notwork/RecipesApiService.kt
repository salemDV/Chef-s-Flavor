package com.example.chefsflavor.notwork

import com.example.chefsflavor.Modle.RecipesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RecipesApiService {
    @GET("recipes/random")
    suspend fun getRandomRecipes(
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int
    ): RecipesResponse
    @GET("recipes/random")
    suspend fun getSweetRecipes(
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int,
        @Query("tags") tags: String = "dessert"
    ): RecipesResponse
    @GET("recipes/random")
    suspend fun getChickenRecipes(
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int,
        @Query("tags") tags: String
    ): RecipesResponse
}