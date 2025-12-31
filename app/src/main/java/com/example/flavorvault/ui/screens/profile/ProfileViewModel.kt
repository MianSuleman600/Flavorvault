package com.example.flavorvault.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flavorvault.FlavorVaultApp
import com.example.flavorvault.data.local.entities.RecipeEntity
import com.example.flavorvault.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {
    private val authRepository = AuthRepository()
    private val dao = FlavorVaultApp.database.recipeDao()

    private val _bookmarkedRecipes = MutableStateFlow<List<RecipeEntity>>(emptyList())
    val bookmarkedRecipes: StateFlow<List<RecipeEntity>> = _bookmarkedRecipes.asStateFlow()

    val currentUser = authRepository.getCurrentUser()

    init {
        loadBookmarks()
    }

    private fun loadBookmarks() {
        viewModelScope.launch {
            // Filter by user ID so different logged-in users don't see each other's local data
            dao.getAllBookmarks(currentUser?.id).collectLatest { list ->
                _bookmarkedRecipes.value = list
            }
        }
    }

    fun logout(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                authRepository.signOut()
                onSuccess()
            } catch (e: Exception) {
                // Log error
            }
        }
    }
}