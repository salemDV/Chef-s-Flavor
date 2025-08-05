package com.example.chefsflavor.data

import com.example.chefsflavor.notwork.RecipesApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface AppContainer {
    val recipesDataRepository : RecipesDataRepository
}

val json = Json {
    ignoreUnknownKeys = true // مهم لتجاهل الحقول غير المعروفة في JSON
}
class DefaultAppContainer():AppContainer{
   private val Url = "https://api.spoonacular.com/"
    val retrofit : Retrofit = Retrofit.Builder()

        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(Url)
        .build()
    val retrofitServices : RecipesApiService by lazy {
        retrofit.create(RecipesApiService::class.java)
    }


    override val recipesDataRepository: RecipesDataRepository by lazy {
        NetworkRecipesRepository(retrofitServices)

    }

}