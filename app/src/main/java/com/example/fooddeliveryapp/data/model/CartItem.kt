package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CartItem(
    val id: String,
    val foodItem: FoodItem,
    val quantity: Int,
    val selectedCustomizations: Map<String, String> = emptyMap(),
    val selectedAddOns: List<AddOn> = emptyList(),
    val specialInstructions: String = "",
    val totalPrice: Int
)
