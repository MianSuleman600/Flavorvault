package com.example.flavorvault.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.flavorvault.data.remote.dto.RecipeDto
import com.example.flavorvault.data.repository.AuthRepository
import com.example.flavorvault.data.repository.RecipeRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*

class HomeViewModel : ViewModel() {
    private val recipeRepository = RecipeRepository()
    private val authRepository = AuthRepository()

    private val _searchQuery = MutableStateFlow("a")

    // Reactive Auth Check
    val isLoggedIn: StateFlow<Boolean> = flow {
        emit(authRepository.isUserLoggedIn())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    // Paging Data Flow
    @OptIn(ExperimentalCoroutinesApi::class)
    val pagedRecipes: Flow<PagingData<RecipeDto>> = _searchQuery
        .debounce(500L)
        .flatMapLatest { query ->
            recipeRepository.getPagedRecipes(query)
        }
        .cachedIn(viewModelScope)

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }
}