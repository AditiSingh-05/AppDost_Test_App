package com.example.fooddeliveryapp.ui.screens.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.FavoritesRepository
import com.example.fooddeliveryapp.data.repository.FoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FavoritesUiState(
    val favoriteItems: List<FoodItem> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val favoritesRepository: FavoritesRepository,
    private val foodRepository: FoodRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            foodRepository.getAllItems().collect { allItems ->
                favoritesRepository.getFavorites().collect { favIds ->
                    _uiState.update {
                        it.copy(
                            favoriteItems = allItems.filter { item -> item.id in favIds },
                            isLoading = false
                        )
                    }
                }
            }
        }
    }

    fun toggleFavorite(itemId: String) {
        viewModelScope.launch {
            favoritesRepository.toggleFavorite(itemId).collect { }
        }
    }

    fun addToCart(foodItem: FoodItem) {
        viewModelScope.launch {
            val cartItem = CartItem(
                id = "cart_${System.currentTimeMillis()}_${foodItem.id}",
                foodItem = foodItem,
                quantity = 1,
                selectedCustomizations = emptyMap(),
                selectedAddOns = emptyList(),
                specialInstructions = "",
                totalPrice = foodItem.price
            )
            cartRepository.addItem(cartItem).collect { }
        }
    }
}
