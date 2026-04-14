package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.local.OrderData
import com.example.fooddeliveryapp.data.model.Address
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.DriverInfo
import com.example.fooddeliveryapp.data.model.Order
import com.example.fooddeliveryapp.data.model.OrderItem
import com.example.fooddeliveryapp.data.model.OrderStatus
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class OrderRepository {

    private val ordersState = MutableStateFlow(OrderData.orders.toMutableList())

    fun getOrders(): Flow<List<Order>> = flow {
        ApiSimulator.simulateDelay()
        emit(ordersState.value.sortedByDescending { it.createdAt })
    }

    fun getOrderById(id: String): Flow<Order?> = flow {
        ApiSimulator.simulateDelay()
        emit(ordersState.value.find { it.id == id })
    }

    fun getActiveOrders(): Flow<List<Order>> = flow {
        ApiSimulator.simulateDelay()
        val activeStatuses = listOf(
            OrderStatus.PLACED, OrderStatus.CONFIRMED, OrderStatus.PREPARING,
            OrderStatus.READY, OrderStatus.PICKED_UP, OrderStatus.ON_THE_WAY
        )
        emit(ordersState.value.filter { it.status in activeStatuses }.sortedByDescending { it.createdAt })
    }

    fun createOrder(
        cartItems: List<CartItem>,
        address: Address,
        subtotal: Int,
        deliveryFee: Int,
        serviceFee: Int,
        tax: Int,
        tip: Int,
        couponDiscount: Int
    ): Flow<Order> = flow {
        ApiSimulator.simulateDelay()
        val orderItems = cartItems.map {
            OrderItem(
                foodItem = it.foodItem,
                quantity = it.quantity,
                customizations = it.selectedCustomizations,
                specialInstructions = it.specialInstructions,
                unitPrice = it.totalPrice / it.quantity,
                totalPrice = it.totalPrice
            )
        }
        val newOrder = Order(
            id = "ord_${System.currentTimeMillis()}",
            items = orderItems,
            status = OrderStatus.PLACED,
            createdAt = System.currentTimeMillis(),
            deliveryAddress = address,
            deliveryTime = "25-35 min",
            subtotal = subtotal,
            deliveryFee = deliveryFee,
            serviceFee = serviceFee,
            tax = tax,
            tip = tip,
            couponDiscount = couponDiscount,
            total = subtotal + deliveryFee + serviceFee + tax + tip - couponDiscount
        )
        ordersState.value = (ordersState.value + newOrder).toMutableList()
        emit(newOrder)
    }

    fun cancelOrder(id: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        val index = ordersState.value.indexOfFirst { it.id == id }
        if (index >= 0) {
            val updated = ordersState.value.toMutableList()
            updated[index] = updated[index].copy(status = OrderStatus.CANCELLED)
            ordersState.value = updated
            emit(true)
        } else {
            emit(false)
        }
    }

    fun simulateOrderProgress(id: String): Flow<Order?> = flow {
        ApiSimulator.simulateDelay()
        val index = ordersState.value.indexOfFirst { it.id == id }
        if (index >= 0) {
            val order = ordersState.value[index]
            val nextStatus = when (order.status) {
                OrderStatus.PLACED -> OrderStatus.CONFIRMED
                OrderStatus.CONFIRMED -> OrderStatus.PREPARING
                OrderStatus.PREPARING -> OrderStatus.READY
                OrderStatus.READY -> OrderStatus.PICKED_UP
                OrderStatus.PICKED_UP -> OrderStatus.ON_THE_WAY
                OrderStatus.ON_THE_WAY -> OrderStatus.DELIVERED
                else -> order.status
            }
            val driver = if (nextStatus == OrderStatus.PICKED_UP || nextStatus == OrderStatus.ON_THE_WAY || nextStatus == OrderStatus.DELIVERED) {
                DriverInfo("Marcus Thompson", "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=200", "Toyota Camry", "IL-FD1234", 4.8f, "+1 (555) 111-2222")
            } else order.driverInfo
            val updated = ordersState.value.toMutableList()
            updated[index] = updated[index].copy(status = nextStatus, driverInfo = driver)
            ordersState.value = updated
            emit(updated[index])
        } else {
            emit(null)
        }
    }
}
