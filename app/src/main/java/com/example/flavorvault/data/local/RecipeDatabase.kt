package com.example.flavorvault.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.flavorvault.data.local.entities.RecipeEntity
// Add this import explicitly to help KSP
import com.example.flavorvault.data.local.RecipeDao

@Database(entities = [RecipeEntity::class], version = 1, exportSchema = false)
abstract class RecipeDatabase : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
}