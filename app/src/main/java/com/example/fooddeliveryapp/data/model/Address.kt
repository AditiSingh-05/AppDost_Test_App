package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Address(
    val id: String,
    val label: String,
    val street: String,
    val apt: String = "",
    val city: String,
    val state: String,
    val zipCode: String,
    val deliveryInstructions: String = "",
    val isDefault: Boolean = false
)
