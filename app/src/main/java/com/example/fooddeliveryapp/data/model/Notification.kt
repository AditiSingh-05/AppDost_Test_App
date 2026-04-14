package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class NotificationType {
    ORDER_UPDATE, PROMOTION, REWARD, GENERAL
}

@Serializable
data class Notification(
    val id: String,
    val type: NotificationType,
    val title: String,
    val body: String,
    val timestamp: Long,
    val isRead: Boolean = false,
    val actionRoute: String? = null
)
