package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Reward(
    val id: String,
    val name: String,
    val pointsCost: Int,
    val description: String
)

@Serializable
data class RewardTier(
    val name: String,
    val pointsRequired: Int,
    val benefits: List<String>
)

@Serializable
data class PointsHistoryItem(
    val id: String,
    val description: String,
    val points: Int,
    val date: Long,
    val isEarned: Boolean
)
