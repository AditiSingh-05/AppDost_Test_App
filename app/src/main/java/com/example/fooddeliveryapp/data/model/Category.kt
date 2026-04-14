package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: String,
    val name: String,
    val icon: String,
    val itemCount: Int,
    val imageUrl: String
)
