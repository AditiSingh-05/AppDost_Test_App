package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Review(
    val id: String,
    val userId: String,
    val userName: String,
    val foodItemId: String,
    val rating: Float,
    val text: String,
    val date: Long,
    val photos: List<String> = emptyList(),
    val helpfulCount: Int = 0,
    val tags: List<String> = emptyList()
)
