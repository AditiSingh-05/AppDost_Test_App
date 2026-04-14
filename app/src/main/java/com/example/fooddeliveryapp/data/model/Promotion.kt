package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class DiscountType {
    PERCENTAGE, FIXED, FREE_DELIVERY, BOGO
}

@Serializable
data class Promotion(
    val id: String,
    val code: String,
    val title: String,
    val description: String,
    val bannerUrl: String,
    val discountType: DiscountType,
    val discountValue: Int,
    val minOrder: Int,
    val maxDiscount: Int,
    val validUntil: Long,
    val conditions: String
)
