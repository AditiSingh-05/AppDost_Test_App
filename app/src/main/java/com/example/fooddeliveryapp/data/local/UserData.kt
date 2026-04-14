package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.DietaryType
import com.example.fooddeliveryapp.data.model.User

object UserData {
    val demoUser = User(
        id = "user_demo",
        name = "Alex Johnson",
        email = "demo@fooddash.com",
        phone = "+1 (555) 123-4567",
        avatarUrl = "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=200",
        dateOfBirth = "1990-05-15",
        favoriteCuisines = listOf("Italian", "Japanese", "Mexican"),
        dietaryPreferences = emptyList(),
        spiceTolerance = 0.6f
    )

    val users = listOf(
        demoUser,
        User("user_1", "Sarah Miller", "sarah@test.com", "+1 (555) 234-5678", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=200", favoriteCuisines = listOf("Sushi", "Salads")),
        User("user_2", "Michael Chen", "michael@test.com", "+1 (555) 345-6789", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200", favoriteCuisines = listOf("Chinese", "Japanese")),
        User("user_3", "Emily Rodriguez", "emily@test.com", "+1 (555) 456-7890", "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=200", dietaryPreferences = listOf(DietaryType.VEGETARIAN)),
        User("user_4", "James Wilson", "james@test.com", "+1 (555) 567-8901", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=200", favoriteCuisines = listOf("Burgers", "Pizza"))
    )
}
