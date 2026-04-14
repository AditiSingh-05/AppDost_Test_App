package com.example.fooddeliveryapp.ui.screens.item

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.AddOn
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.model.Review
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.FavoritesRepository
import com.example.fooddeliveryapp.data.repository.FoodRepository
import com.example.fooddeliveryapp.data.repository.ReviewRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ItemDetailUiState(
    val foodItem: FoodItem? = null,
    val reviews: List<Review> = emptyList(),
    val isFavorite: Boolean = false,
    val quantity: Int = 1,
    val selectedCustomizations: Map<String, String> = emptyMap(),
    val selectedAddOns: List<AddOn> = emptyList(),
    val specialInstructions: String = "",
    val isLoading: Boolean = true,
    val addToCartSuccess: Boolean = false,
    val error: String? = null
) {
    val totalPrice: Int
        get() {
            val item = foodItem ?: return 0
            val basePrice = item.price
            val customizationPrice = selectedCustomizations.values.sumOf { selectedOption ->
                item.customizations.flatMap { it.options }
                    .find { it.name == selectedOption }?.priceModifier ?: 0
            }
            val addOnPrice = selectedAddOns.sumOf { it.price }
            return (basePrice + customizationPrice + addOnPrice) * quantity
        }
}

@HiltViewModel
class ItemDetailViewModel @Inject constructor(
    private val foodRepository: FoodRepository,
    private val reviewRepository: ReviewRepository,
    private val cartRepository: CartRepository,
    private val favoritesRepository: FavoritesRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val itemId: String = savedStateHandle["id"] ?: ""
    private val _uiState = MutableStateFlow(ItemDetailUiState())
    val uiState: StateFlow<ItemDetailUiState> = _uiState.asStateFlow()

    init {
        loadItem()
        loadReviews()
        observeFavorite()
    }

    private fun loadItem() {
        viewModelScope.launch {
            foodRepository.getItemById(itemId)
                .catch { e -> _uiState.update { it.copy(error = e.message, isLoading = false) } }
                .collect { item ->
                    val defaults = item?.customizations
                        ?.filter { it.required && it.options.isNotEmpty() }
                        ?.associate { it.name to it.options.first().name } ?: emptyMap()
                    _uiState.update { it.copy(foodItem = item, isLoading = false, selectedCustomizations = defaults) }
                }
        }
    }

    private fun loadReviews() {
        viewModelScope.launch {
            reviewRepository.getReviewsForItem(itemId)
                .catch { _ -> }
                .collect { reviews -> _uiState.update { it.copy(reviews = reviews) } }
        }
    }

    private fun observeFavorite() {
        viewModelScope.launch {
            favoritesRepository.isFavorite(itemId)
                .collect { isFav -> _uiState.update { it.copy(isFavorite = isFav) } }
        }
    }

    fun onQuantityChanged(quantity: Int) {
        if (quantity in 1..20) {
            _uiState.update { it.copy(quantity = quantity) }
        }
    }

    fun onCustomizationSelected(customizationName: String, optionName: String) {
        _uiState.update {
            val updated = it.selectedCustomizations.toMutableMap()
            updated[customizationName] = optionName
            it.copy(selectedCustomizations = updated)
        }
    }

    fun onToggleAddOn(addOn: AddOn) {
        _uiState.update {
            val current = it.selectedAddOns.toMutableList()
            if (current.contains(addOn)) current.remove(addOn) else current.add(addOn)
            it.copy(selectedAddOns = current)
        }
    }

    fun onSpecialInstructionsChanged(instructions: String) {
        _uiState.update { it.copy(specialInstructions = instructions) }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            favoritesRepository.toggleFavorite(itemId).collect {}
        }
    }

    fun addToCart() {
        val state = _uiState.value
        val item = state.foodItem ?: return

        val cartItem = CartItem(
            id = UUID.randomUUID().toString(),
            foodItem = item,
            quantity = state.quantity,
            selectedCustomizations = state.selectedCustomizations,
            selectedAddOns = state.selectedAddOns,
            specialInstructions = state.specialInstructions,
            totalPrice = state.totalPrice
        )

        viewModelScope.launch {
            cartRepository.addItem(cartItem).collect {
                _uiState.update { it.copy(addToCartSuccess = true) }
            }
        }
    }
}
