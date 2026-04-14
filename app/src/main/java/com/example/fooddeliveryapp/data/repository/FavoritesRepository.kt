package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class FavoritesRepository {

    private val favoritesState = MutableStateFlow<Set<String>>(emptySet())

    fun getFavorites(): Flow<Set<String>> = favoritesState

    fun addFavorite(itemId: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        favoritesState.value = favoritesState.value + itemId
        emit(true)
    }

    fun removeFavorite(itemId: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        favoritesState.value = favoritesState.value - itemId
        emit(true)
    }

    fun isFavorite(itemId: String): Flow<Boolean> = favoritesState.map { it.contains(itemId) }

    fun toggleFavorite(itemId: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        val current = favoritesState.value
        if (current.contains(itemId)) {
            favoritesState.value = current - itemId
            emit(false)
        } else {
            favoritesState.value = current + itemId
            emit(true)
        }
    }
}
