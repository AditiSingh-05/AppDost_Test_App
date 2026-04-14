package com.example.fooddeliveryapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Faq(
    val id: String,
    val question: String,
    val answer: String,
    val category: String
)
