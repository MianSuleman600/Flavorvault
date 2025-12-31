// data/remote/RecipeApiService.kt
package com.example.flavorvault.data.remote

import com.example.flavorvault.data.remote.dto.RecipeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RecipeApiService {
    @GET("search.php")
    suspend fun searchRecipes(@Query("s") query: String): RecipeResponse

    @GET("filter.php")
    suspend fun getByCategory(@Query("c") category: String): RecipeResponse
}