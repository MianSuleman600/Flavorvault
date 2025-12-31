package com.example.flavorvault.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flavorvault.data.local.entities.RecipeEntity
import com.example.flavorvault.data.remote.dto.RecipeDto
import com.example.flavorvault.data.repository.AuthRepository
import com.example.flavorvault.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {
    private val repository = RecipeRepository()
    private val authRepository = AuthRepository()

    private val _recipe = MutableStateFlow<RecipeDto?>(null)
    val recipe = _recipe.asStateFlow()

    private val _isBookmarked = MutableStateFlow(false)
    val isBookmarked = _isBookmarked.asStateFlow()

    fun loadRecipe(id: String) {
        viewModelScope.launch {
            // 1. Fetch details from API
            val details = repository.getRecipeDetails(id)
            _recipe.value = details

            // 2. Check if this recipe is already in our local Vault
            val userId = authRepository.getCurrentUser()?.id
            _isBookmarked.value = repository.isRecipeBookmarked(id, userId)
        }
    }

    fun toggleBookmark(recipeDto: RecipeDto) {
        viewModelScope.launch {
            val userId = authRepository.getCurrentUser()?.id

            if (_isBookmarked.value) {
                // If it's already there, remove it
                repository.removeBookmark(recipeDto.idMeal, userId)
                _isBookmarked.value = false
            } else {
                // If it's not there, save it
                val entity = RecipeEntity(
                    id = recipeDto.idMeal,
                    title = recipeDto.strMeal,
                    imageUrl = recipeDto.strMealThumb,
                    category = recipeDto.strCategory,
                    userId = userId
                )
                repository.bookmarkRecipe(entity)
                _isBookmarked.value = true
            }
        }
    }

    fun getIngredients(dto: RecipeDto): List<Pair<String, String>> {
        val list = mutableListOf<Pair<String, String>>()
        val ingredients = listOf(
            dto.strIngredient1, dto.strIngredient2, dto.strIngredient3,
            dto.strIngredient4, dto.strIngredient5, dto.strIngredient6,
            dto.strIngredient7, dto.strIngredient8, dto.strIngredient9, dto.strIngredient10
        )
        val measures = listOf(
            dto.strMeasure1, dto.strMeasure2, dto.strMeasure3,
            dto.strMeasure4, dto.strMeasure5, dto.strMeasure6,
            dto.strMeasure7, dto.strMeasure8, dto.strMeasure9, dto.strMeasure10
        )
        for (i in ingredients.indices) {
            val ingredient = ingredients[i]
            val measure = measures.getOrNull(i)
            if (!ingredient.isNullOrBlank()) {
                list.add(Pair(ingredient, measure ?: ""))
            }
        }
        return list
    }
}