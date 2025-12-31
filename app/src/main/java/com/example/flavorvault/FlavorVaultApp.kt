package com.example.flavorvault

import android.app.Application
import androidx.room.Room
import com.example.flavorvault.data.local.RecipeDatabase

class FlavorVaultApp : Application() {
    companion object {
        lateinit var database: RecipeDatabase
            private set
    }

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            this,
            RecipeDatabase::class.java,
            "flavor_vault_db"
        )
            .fallbackToDestructiveMigration() // Helps if you change your DB schema later
            .build()
    }
}