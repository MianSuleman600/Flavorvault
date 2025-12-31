package com.example.flavorvault.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class RecipeResponse(
    val meals: List<RecipeDto>?
)