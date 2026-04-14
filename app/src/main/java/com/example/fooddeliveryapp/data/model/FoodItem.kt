package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CustomizationOption(
    val name: String,
    val priceModifier: Int
)

@Serializable
data class Customization(
    val name: String,
    val options: List<CustomizationOption>,
    val required: Boolean = true
)

@Serializable
data class AddOn(
    val name: String,
    val price: Int
)

@Serializable
data class FoodItem(
    val id: String,
    val name: String,
    val description: String,
    val price: Int,
    val imageUrl: String,
    val category: String,
    val rating: Float,
    val ratingCount: Int,
    val calories: Int,
    val allergens: List<String> = emptyList(),
    val dietary: List<DietaryType> = emptyList(),
    val deliveryTime: String,
    val isPopular: Boolean = false,
    val isFeatured: Boolean = false,
    val customizations: List<Customization> = emptyList(),
    val addOns: List<AddOn> = emptyList(),
    val spiceLevel: Int = 0
)

@Serializable
enum class DietaryType {
    VEGETARIAN, VEGAN, GLUTEN_FREE, HALAL, KOSHER, NUT_FREE
}
