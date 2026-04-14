package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.local.FoodItemData
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FoodRepository {

    fun getAllItems(): Flow<List<FoodItem>> = flow {
        ApiSimulator.simulateDelay()
        emit(FoodItemData.foodItems)
    }

    fun getItemById(id: String): Flow<FoodItem?> = flow {
        ApiSimulator.simulateDelay()
        emit(FoodItemData.foodItems.find { it.id == id })
    }

    fun getItemsByCategory(category: String): Flow<List<FoodItem>> = flow {
        ApiSimulator.simulateDelay()
        emit(FoodItemData.foodItems.filter { it.category.equals(category, ignoreCase = true) })
    }

    fun searchItems(query: String): Flow<List<FoodItem>> = flow {
        ApiSimulator.simulateDelay()
        val lowerQuery = query.lowercase()
        emit(FoodItemData.foodItems.filter {
            it.name.lowercase().contains(lowerQuery) ||
                    it.description.lowercase().contains(lowerQuery) ||
                    it.category.lowercase().contains(lowerQuery)
        })
    }

    fun getFilteredItems(
        query: String = "",
        category: String? = null,
        minRating: Float? = null,
        maxPrice: Int? = null,
        dietary: List<String> = emptyList(),
        sortBy: String = "relevance",
        page: Int = 0,
        pageSize: Int = 20
    ): Flow<Pair<List<FoodItem>, Int>> = flow {
        ApiSimulator.simulateDelay()
        var items = FoodItemData.foodItems.toList()

        if (query.isNotBlank()) {
            val lowerQuery = query.lowercase()
            items = items.filter {
                it.name.lowercase().contains(lowerQuery) ||
                        it.description.lowercase().contains(lowerQuery) ||
                        it.category.lowercase().contains(lowerQuery)
            }
        }

        if (category != null) {
            items = items.filter { it.category.equals(category, ignoreCase = true) }
        }

        if (minRating != null) {
            items = items.filter { it.rating >= minRating }
        }

        if (maxPrice != null) {
            items = items.filter { it.price <= maxPrice }
        }

        if (dietary.isNotEmpty()) {
            items = items.filter { item ->
                dietary.all { d ->
                    item.dietary.any { it.name.equals(d, ignoreCase = true) }
                }
            }
        }

        items = when (sortBy) {
            "price_low" -> items.sortedBy { it.price }
            "price_high" -> items.sortedByDescending { it.price }
            "rating" -> items.sortedByDescending { it.rating }
            "popular" -> items.sortedByDescending { it.ratingCount }
            else -> items
        }

        val totalCount = items.size
        val paged = items.drop(page * pageSize).take(pageSize)
        emit(paged to totalCount)
    }

    fun getFeaturedItems(): Flow<List<FoodItem>> = flow {
        ApiSimulator.simulateDelay()
        emit(FoodItemData.foodItems.filter { it.isFeatured })
    }

    fun getPopularItems(): Flow<List<FoodItem>> = flow {
        ApiSimulator.simulateDelay()
        emit(FoodItemData.foodItems.filter { it.isPopular })
    }
}
