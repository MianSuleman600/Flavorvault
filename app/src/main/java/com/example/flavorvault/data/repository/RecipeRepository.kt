package com.example.flavorvault.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.flavorvault.FlavorVaultApp
import com.example.flavorvault.data.local.entities.RecipeEntity
import com.example.flavorvault.data.remote.RecipeApiService
import com.example.flavorvault.data.remote.RecipePagingSource
import com.example.flavorvault.data.remote.dto.RecipeDto
import com.example.flavorvault.util.Constants
import kotlinx.coroutines.flow.Flow
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RecipeRepository {
    // Made public so HomeViewModel can pass it to the PagingSource
    val api: RecipeApiService = Retrofit.Builder()
        .baseUrl(Constants.MEAL_DB_BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(RecipeApiService::class.java)

    private val dao = FlavorVaultApp.database.recipeDao()

    // Remote API Logic with Paging
    fun getPagedRecipes(query: String): Flow<PagingData<RecipeDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { RecipePagingSource(api, query) }
        ).flow
    }

    suspend fun getRecipeDetails(id: String): RecipeDto? {
        return api.searchRecipes("").meals?.find { it.idMeal == id }
    }

    // Room Database Logic
    suspend fun bookmarkRecipe(recipe: RecipeEntity) = dao.insertBookmark(recipe)
    suspend fun removeBookmark(recipeId: String, userId: String?) = dao.deleteBookmarkById(recipeId, userId)
    suspend fun isRecipeBookmarked(recipeId: String, userId: String?) = dao.isRecipeBookmarked(recipeId, userId)
    fun getSavedRecipes(userId: String?) = dao.getAllBookmarks(userId)
}