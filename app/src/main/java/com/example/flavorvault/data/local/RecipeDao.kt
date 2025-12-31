package com.example.flavorvault.data.local

import androidx.room.*
import com.example.flavorvault.data.local.entities.RecipeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {
    @Query("SELECT * FROM recipes WHERE userId = :uid OR userId IS NULL")
    fun getAllBookmarks(uid: String?): Flow<List<RecipeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(recipe: RecipeEntity)

    // NEW: Check if a recipe is already bookmarked
    @Query("SELECT EXISTS(SELECT * FROM recipes WHERE id = :recipeId AND (userId = :userId OR userId IS NULL))")
    suspend fun isRecipeBookmarked(recipeId: String, userId: String?): Boolean

    // NEW: Delete by ID and UserID (more precise than @Delete)
    @Query("DELETE FROM recipes WHERE id = :recipeId AND (userId = :userId OR userId IS NULL)")
    suspend fun deleteBookmarkById(recipeId: String, userId: String?)

    @Delete
    suspend fun deleteBookmark(recipe: RecipeEntity)
}