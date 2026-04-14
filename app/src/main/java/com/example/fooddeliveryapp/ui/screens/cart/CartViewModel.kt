package com.example.fooddeliveryapp.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.DiscountType
import com.example.fooddeliveryapp.data.model.Promotion
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.PromotionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val couponCode: String = "",
    val appliedCoupon: Promotion? = null,
    val couponError: String? = null,
    val couponDiscount: Int = 0,
    val tip: Int = 300,
    val isCustomTip: Boolean = false,
    val customTipText: String = "",
    val isLoading: Boolean = false,
    val showClearCartDialog: Boolean = false
) {
    val isEmpty: Boolean get() = items.isEmpty()
    val itemCount: Int get() = items.sumOf { it.quantity }
    val subtotal: Int get() = items.sumOf { it.totalPrice }
    val deliveryFee: Int get() = if (subtotal >= 2500) 0 else 299
    val serviceFee: Int get() = (subtotal * 0.035).toInt()
    val tax: Int get() = (subtotal * 0.08875).toInt()
    val total: Int get() = subtotal + deliveryFee + serviceFee + tax + tip - couponDiscount
}

sealed interface CartEvent {
    data class RemoveItem(val id: String) : CartEvent
    data class UpdateQuantity(val id: String, val quantity: Int) : CartEvent
    data class EditItem(val cartItem: CartItem) : CartEvent
    data class ApplyCoupon(val code: String) : CartEvent
    object RemoveCoupon : CartEvent
    data class SetTip(val amount: Int) : CartEvent
    data class SetCustomTip(val text: String) : CartEvent
    object ClearCart : CartEvent
    object ConfirmClearCart : CartEvent
    object DismissClearCartDialog : CartEvent
    data class UpdateCouponCode(val code: String) : CartEvent
}

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val promotionRepository: PromotionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    init {
        loadCart()
    }

    private fun loadCart() {
        viewModelScope.launch {
            cartRepository.getCart().collect { items ->
                _uiState.update { it.copy(items = items) }
            }
        }
    }

    fun onEvent(event: CartEvent) {
        when (event) {
            is CartEvent.RemoveItem -> removeItem(event.id)
            is CartEvent.UpdateQuantity -> updateQuantity(event.id, event.quantity)
            is CartEvent.EditItem -> {}
            is CartEvent.ApplyCoupon -> applyCoupon(event.code)
            is CartEvent.RemoveCoupon -> removeCoupon()
            is CartEvent.SetTip -> setTip(event.amount)
            is CartEvent.SetCustomTip -> setCustomTip(event.text)
            is CartEvent.ClearCart -> _uiState.update { it.copy(showClearCartDialog = true) }
            is CartEvent.ConfirmClearCart -> confirmClearCart()
            is CartEvent.DismissClearCartDialog -> _uiState.update { it.copy(showClearCartDialog = false) }
            is CartEvent.UpdateCouponCode -> _uiState.update { it.copy(couponCode = event.code, couponError = null) }
        }
    }

    private fun removeItem(id: String) {
        viewModelScope.launch {
            cartRepository.removeItem(id).first()
        }
    }

    private fun updateQuantity(id: String, quantity: Int) {
        viewModelScope.launch {
            if (quantity <= 0) {
                cartRepository.removeItem(id).first()
            } else {
                cartRepository.updateQuantity(id, quantity).first()
            }
        }
    }

    private fun applyCoupon(code: String) {
        viewModelScope.launch {
            val promo = promotionRepository.validateCoupon(code, _uiState.value.subtotal).first()
            if (promo != null) {
                val discount = calculateDiscount(promo, _uiState.value.subtotal)
                _uiState.update {
                    it.copy(
                        appliedCoupon = promo,
                        couponDiscount = discount,
                        couponError = null
                    )
                }
            } else {
                _uiState.update { it.copy(couponError = "Invalid or expired coupon code") }
            }
        }
    }

    private fun calculateDiscount(promo: Promotion, subtotal: Int): Int {
        return when (promo.discountType) {
            DiscountType.PERCENTAGE -> minOf((subtotal * promo.discountValue / 100), promo.maxDiscount)
            DiscountType.FIXED -> minOf(promo.discountValue, subtotal)
            DiscountType.FREE_DELIVERY -> 299
            DiscountType.BOGO -> minOf(promo.maxDiscount, subtotal / 2)
        }
    }

    private fun removeCoupon() {
        _uiState.update {
            it.copy(appliedCoupon = null, couponDiscount = 0, couponCode = "", couponError = null)
        }
    }

    private fun setTip(amount: Int) {
        _uiState.update { it.copy(tip = amount, isCustomTip = false, customTipText = "") }
        viewModelScope.launch { cartRepository.setTip(amount).first() }
    }

    private fun setCustomTip(text: String) {
        val filtered = text.filter { it.isDigit() || it == '.' }
        val amount = try {
            (filtered.toDouble() * 100).toInt()
        } catch (e: NumberFormatException) {
            0
        }
        _uiState.update { it.copy(tip = amount, isCustomTip = true, customTipText = filtered) }
        viewModelScope.launch { cartRepository.setTip(amount).first() }
    }

    private fun confirmClearCart() {
        viewModelScope.launch {
            cartRepository.clearCart().first()
            _uiState.update {
                it.copy(
                    showClearCartDialog = false,
                    appliedCoupon = null,
                    couponDiscount = 0,
                    couponCode = "",
                    tip = 300,
                    isCustomTip = false,
                    customTipText = ""
                )
            }
        }
    }
}
