package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderItem(
    val foodItem: FoodItem,
    val quantity: Int,
    val customizations: Map<String, String> = emptyMap(),
    val specialInstructions: String = "",
    val unitPrice: Int,
    val totalPrice: Int
)

@Serializable
enum class OrderStatus {
    PLACED, CONFIRMED, PREPARING, READY, PICKED_UP, ON_THE_WAY, DELIVERED, CANCELLED, SCHEDULED
}

@Serializable
data class Order(
    val id: String,
    val items: List<OrderItem>,
    val status: OrderStatus,
    val createdAt: Long,
    val deliveryAddress: Address,
    val deliveryTime: String,
    val subtotal: Int,
    val deliveryFee: Int,
    val serviceFee: Int,
    val tax: Int,
    val tip: Int = 0,
    val couponDiscount: Int = 0,
    val total: Int,
    val driverInfo: DriverInfo? = null
)
