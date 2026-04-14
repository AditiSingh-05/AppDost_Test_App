package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.model.AddOn
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class CartRepository {

    private val cartState = MutableStateFlow<List<CartItem>>(emptyList())
    private val tipState = MutableStateFlow(0)
    private val couponCodeState = MutableStateFlow<String?>(null)

    fun getCart(): Flow<List<CartItem>> = cartState

    fun getCartItemCount(): Flow<Int> = cartState.map { items -> items.sumOf { it.quantity } }

    fun addItem(cartItem: CartItem): Flow<List<CartItem>> = flow {
        val current = cartState.value.toMutableList()
        val existingIndex = current.indexOfFirst {
            it.foodItem.id == cartItem.foodItem.id &&
                    it.selectedCustomizations == cartItem.selectedCustomizations &&
                    it.selectedAddOns == cartItem.selectedAddOns
        }
        if (existingIndex >= 0) {
            val existing = current[existingIndex]
            current[existingIndex] = existing.copy(
                quantity = existing.quantity + cartItem.quantity,
                totalPrice = existing.totalPrice + cartItem.totalPrice
            )
        } else {
            current.add(cartItem)
        }
        cartState.value = current
        emit(current)
    }

    fun removeItem(id: String): Flow<List<CartItem>> = flow {
        cartState.value = cartState.value.filter { it.id != id }
        emit(cartState.value)
    }

    fun updateQuantity(id: String, quantity: Int): Flow<List<CartItem>> = flow {
        val current = cartState.value.toMutableList()
        val index = current.indexOfFirst { it.id == id }
        if (index >= 0) {
            val item = current[index]
            val unitPrice = item.totalPrice / item.quantity
            current[index] = item.copy(quantity = quantity, totalPrice = unitPrice * quantity)
        }
        cartState.value = current
        emit(current)
    }

    fun updateCartItem(cartItem: CartItem): Flow<List<CartItem>> = flow {
        val current = cartState.value.toMutableList()
        val index = current.indexOfFirst { it.id == cartItem.id }
        if (index >= 0) {
            current[index] = cartItem
        }
        cartState.value = current
        emit(current)
    }

    fun clearCart(): Flow<Unit> = flow {
        cartState.value = emptyList()
        tipState.value = 0
        couponCodeState.value = null
        emit(Unit)
    }

    fun setTip(amount: Int): Flow<Int> = flow {
        tipState.value = amount
        emit(amount)
    }

    fun getTip(): Flow<Int> = tipState

    fun isItemInCart(foodItemId: String): Flow<Boolean> = cartState.map { items ->
        items.any { it.foodItem.id == foodItemId }
    }

    fun getCartItemForFood(foodItemId: String): Flow<CartItem?> = cartState.map { items ->
        items.find { it.foodItem.id == foodItemId }
    }
}
