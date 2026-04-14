package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class DriverInfo(
    val name: String,
    val photoUrl: String,
    val vehicle: String,
    val licensePlate: String,
    val rating: Float,
    val phone: String
)
