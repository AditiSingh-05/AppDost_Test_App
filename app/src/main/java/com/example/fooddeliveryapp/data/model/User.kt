package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val avatarUrl: String,
    val dateOfBirth: String = "",
    val favoriteCuisines: List<String> = emptyList(),
    val dietaryPreferences: List<DietaryType> = emptyList(),
    val spiceTolerance: Float = 0.5f
)
