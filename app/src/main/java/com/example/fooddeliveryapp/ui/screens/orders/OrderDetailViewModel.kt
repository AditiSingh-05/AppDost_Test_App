package com.example.fooddeliveryapp.ui.screens.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.Order
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OrderDetailUiState(
    val order: Order? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class OrderDetailViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OrderDetailUiState())
    val uiState: StateFlow<OrderDetailUiState> = _uiState.asStateFlow()

    fun loadOrder(orderId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            orderRepository.getOrderById(orderId).collect { order ->
                _uiState.update { it.copy(order = order, isLoading = false) }
            }
        }
    }

    fun reorder() {
        val order = _uiState.value.order ?: return
        viewModelScope.launch {
            order.items.forEach { orderItem ->
                val cartItem = CartItem(
                    id = "cart_${System.currentTimeMillis()}_${orderItem.foodItem.id}",
                    foodItem = orderItem.foodItem,
                    quantity = orderItem.quantity,
                    selectedCustomizations = orderItem.customizations,
                    selectedAddOns = emptyList(),
                    specialInstructions = orderItem.specialInstructions,
                    totalPrice = orderItem.totalPrice
                )
                cartRepository.addItem(cartItem).collect {}
            }
        }
    }
}
