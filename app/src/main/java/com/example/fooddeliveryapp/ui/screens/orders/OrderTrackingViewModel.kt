package com.example.fooddeliveryapp.ui.screens.orders

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.DriverInfo
import com.example.fooddeliveryapp.data.model.Order
import com.example.fooddeliveryapp.data.model.OrderStatus
import com.example.fooddeliveryapp.data.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TrackingUiState(
    val order: Order? = null,
    val currentStep: Int = 0,
    val estimatedTime: String = "25-35 min",
    val isDelivered: Boolean = false,
    val isLoading: Boolean = true,
    val showRating: Boolean = false,
    val foodRating: Float = 0f,
    val driverRating: Float = 0f,
    val showOrderDetails: Boolean = false
)

sealed interface TrackingEvent {
    object ToggleOrderDetails : TrackingEvent
    data class SetFoodRating(val rating: Float) : TrackingEvent
    data class SetDriverRating(val rating: Float) : TrackingEvent
    object SubmitRating : TrackingEvent
    object Reorder : TrackingEvent
}

@HiltViewModel
class OrderTrackingViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val orderRepository: OrderRepository
) : ViewModel() {

    private val orderId: String = savedStateHandle["id"] ?: ""

    private val _uiState = MutableStateFlow(TrackingUiState())
    val uiState: StateFlow<TrackingUiState> = _uiState.asStateFlow()

    init {
        loadOrder()
    }

    private fun loadOrder() {
        viewModelScope.launch {
            val order = orderRepository.getOrderById(orderId).first()
            if (order != null) {
                val step = statusToStep(order.status)
                _uiState.update {
                    it.copy(
                        order = order,
                        currentStep = step,
                        isDelivered = order.status == OrderStatus.DELIVERED,
                        isLoading = false,
                        showRating = order.status == OrderStatus.DELIVERED,
                        estimatedTime = getEstimatedTime(step)
                    )
                }
                if (order.status != OrderStatus.DELIVERED && order.status != OrderStatus.CANCELLED) {
                    simulateProgression()
                }
            } else {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    private fun simulateProgression() {
        viewModelScope.launch {
            val delays = listOf(30_000L, 90_000L, 45_000L, 120_000L, 60_000L)
            var stepIndex = _uiState.value.currentStep

            while (stepIndex < 5) {
                val delayMs = if (stepIndex < delays.size) delays[stepIndex] else 30_000L
                delay(delayMs)
                val updated = orderRepository.simulateOrderProgress(orderId).first()
                if (updated != null) {
                    stepIndex = statusToStep(updated.status)
                    _uiState.update {
                        it.copy(
                            order = updated,
                            currentStep = stepIndex,
                            isDelivered = updated.status == OrderStatus.DELIVERED,
                            showRating = updated.status == OrderStatus.DELIVERED,
                            estimatedTime = getEstimatedTime(stepIndex)
                        )
                    }
                } else break
            }
        }
    }

    fun onEvent(event: TrackingEvent) {
        when (event) {
            is TrackingEvent.ToggleOrderDetails -> _uiState.update { it.copy(showOrderDetails = !it.showOrderDetails) }
            is TrackingEvent.SetFoodRating -> _uiState.update { it.copy(foodRating = event.rating) }
            is TrackingEvent.SetDriverRating -> _uiState.update { it.copy(driverRating = event.rating) }
            is TrackingEvent.SubmitRating -> _uiState.update { it.copy(showRating = false) }
            is TrackingEvent.Reorder -> {}
        }
    }

    private fun statusToStep(status: OrderStatus): Int = when (status) {
        OrderStatus.PLACED -> 0
        OrderStatus.CONFIRMED -> 1
        OrderStatus.PREPARING -> 2
        OrderStatus.READY -> 3
        OrderStatus.PICKED_UP, OrderStatus.ON_THE_WAY -> 4
        OrderStatus.DELIVERED -> 5
        else -> 0
    }

    private fun getEstimatedTime(step: Int): String = when (step) {
        0 -> "25-35 min"
        1 -> "20-30 min"
        2 -> "15-25 min"
        3 -> "10-15 min"
        4 -> "5-10 min"
        5 -> "Delivered!"
        else -> "25-35 min"
    }
}
