package com.example.fooddeliveryapp.ui.screens.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.Order
import com.example.fooddeliveryapp.data.model.OrderStatus
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class OrderFilter { ALL, ACTIVE, COMPLETED, CANCELLED }

data class OrderHistoryUiState(
    val orders: List<Order> = emptyList(),
    val filteredOrders: List<Order> = emptyList(),
    val activeFilter: OrderFilter = OrderFilter.ALL,
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false
)

sealed interface OrderHistoryEvent {
    data class SetFilter(val filter: OrderFilter) : OrderHistoryEvent
    object RefreshOrders : OrderHistoryEvent
    data class Reorder(val order: Order) : OrderHistoryEvent
}

@HiltViewModel
class OrderHistoryViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OrderHistoryUiState())
    val uiState: StateFlow<OrderHistoryUiState> = _uiState.asStateFlow()

    init {
        loadOrders()
    }

    private fun loadOrders() {
        viewModelScope.launch {
            val orders = orderRepository.getOrders().first()
            _uiState.update {
                it.copy(
                    orders = orders,
                    filteredOrders = filterOrders(orders, it.activeFilter),
                    isLoading = false,
                    isRefreshing = false
                )
            }
        }
    }

    fun onEvent(event: OrderHistoryEvent) {
        when (event) {
            is OrderHistoryEvent.SetFilter -> {
                _uiState.update {
                    it.copy(
                        activeFilter = event.filter,
                        filteredOrders = filterOrders(it.orders, event.filter)
                    )
                }
            }
            is OrderHistoryEvent.RefreshOrders -> {
                _uiState.update { it.copy(isRefreshing = true) }
                loadOrders()
            }
            is OrderHistoryEvent.Reorder -> reorder(event.order)
        }
    }

    private fun reorder(order: Order) {
        viewModelScope.launch {
            order.items.forEach { item ->
                val cartItem = com.example.fooddeliveryapp.data.model.CartItem(
                    id = "cart_${System.currentTimeMillis()}_${item.foodItem.id}",
                    foodItem = item.foodItem,
                    quantity = item.quantity,
                    selectedCustomizations = item.customizations,
                    specialInstructions = item.specialInstructions,
                    totalPrice = item.totalPrice
                )
                cartRepository.addItem(cartItem).first()
            }
        }
    }

    private fun filterOrders(orders: List<Order>, filter: OrderFilter): List<Order> {
        return when (filter) {
            OrderFilter.ALL -> orders
            OrderFilter.ACTIVE -> orders.filter {
                it.status in listOf(
                    OrderStatus.PLACED, OrderStatus.CONFIRMED, OrderStatus.PREPARING,
                    OrderStatus.READY, OrderStatus.PICKED_UP, OrderStatus.ON_THE_WAY, OrderStatus.SCHEDULED
                )
            }
            OrderFilter.COMPLETED -> orders.filter { it.status == OrderStatus.DELIVERED }
            OrderFilter.CANCELLED -> orders.filter { it.status == OrderStatus.CANCELLED }
        }
    }
}
