package com.example.fooddeliveryapp.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.Address
import com.example.fooddeliveryapp.data.model.Order
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.OrderRepository
import com.example.fooddeliveryapp.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class CheckoutStep { ADDRESS, SCHEDULE, REVIEW }

data class CheckoutUiState(
    val currentStep: CheckoutStep = CheckoutStep.ADDRESS,
    val addresses: List<Address> = emptyList(),
    val selectedAddress: Address? = null,
    val deliveryInstructions: String = "",
    val isASAP: Boolean = true,
    val scheduledDate: String = "",
    val scheduledTime: String = "",
    val subtotal: Int = 0,
    val deliveryFee: Int = 0,
    val serviceFee: Int = 0,
    val tax: Int = 0,
    val tip: Int = 0,
    val couponDiscount: Int = 0,
    val total: Int = 0,
    val itemCount: Int = 0,
    val isLoading: Boolean = false,
    val placedOrder: Order? = null,
    val error: String? = null,
    val showAddAddress: Boolean = false,
    val newAddressLabel: String = "Home",
    val newAddressStreet: String = "",
    val newAddressApt: String = "",
    val newAddressCity: String = "",
    val newAddressState: String = "IL",
    val newAddressZip: String = "",
    val newAddressInstructions: String = ""
)

sealed interface CheckoutEvent {
    data class SelectAddress(val address: Address) : CheckoutEvent
    data class SetDeliveryInstructions(val text: String) : CheckoutEvent
    data class SetASAP(val isASAP: Boolean) : CheckoutEvent
    data class SetScheduledDate(val date: String) : CheckoutEvent
    data class SetScheduledTime(val time: String) : CheckoutEvent
    object NextStep : CheckoutEvent
    object PreviousStep : CheckoutEvent
    object PlaceOrder : CheckoutEvent
    object ToggleAddAddress : CheckoutEvent
    data class UpdateNewAddressField(val field: String, val value: String) : CheckoutEvent
    object SaveNewAddress : CheckoutEvent
}

@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val orderRepository: OrderRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CheckoutUiState())
    val uiState: StateFlow<CheckoutUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val addresses = userRepository.getAddresses().first()
            val cartItems = cartRepository.getCart().first()
            val tip = cartRepository.getTip().first()

            val subtotal = cartItems.sumOf { it.totalPrice }
            val deliveryFee = if (subtotal >= 2500) 0 else 299
            val serviceFee = (subtotal * 0.035).toInt()
            val tax = (subtotal * 0.08875).toInt()

            _uiState.update {
                it.copy(
                    addresses = addresses,
                    selectedAddress = addresses.find { addr -> addr.isDefault } ?: addresses.firstOrNull(),
                    subtotal = subtotal,
                    deliveryFee = deliveryFee,
                    serviceFee = serviceFee,
                    tax = tax,
                    tip = tip,
                    total = subtotal + deliveryFee + serviceFee + tax + tip,
                    itemCount = cartItems.sumOf { item -> item.quantity }
                )
            }
        }
    }

    fun onEvent(event: CheckoutEvent) {
        when (event) {
            is CheckoutEvent.SelectAddress -> _uiState.update { it.copy(selectedAddress = event.address) }
            is CheckoutEvent.SetDeliveryInstructions -> _uiState.update { it.copy(deliveryInstructions = event.text) }
            is CheckoutEvent.SetASAP -> _uiState.update { it.copy(isASAP = event.isASAP) }
            is CheckoutEvent.SetScheduledDate -> _uiState.update { it.copy(scheduledDate = event.date) }
            is CheckoutEvent.SetScheduledTime -> _uiState.update { it.copy(scheduledTime = event.time) }
            is CheckoutEvent.NextStep -> nextStep()
            is CheckoutEvent.PreviousStep -> previousStep()
            is CheckoutEvent.PlaceOrder -> placeOrder()
            is CheckoutEvent.ToggleAddAddress -> _uiState.update { it.copy(showAddAddress = !it.showAddAddress) }
            is CheckoutEvent.UpdateNewAddressField -> updateNewAddressField(event.field, event.value)
            is CheckoutEvent.SaveNewAddress -> saveNewAddress()
        }
    }

    private fun nextStep() {
        _uiState.update {
            val next = when (it.currentStep) {
                CheckoutStep.ADDRESS -> CheckoutStep.SCHEDULE
                CheckoutStep.SCHEDULE -> CheckoutStep.REVIEW
                CheckoutStep.REVIEW -> CheckoutStep.REVIEW
            }
            it.copy(currentStep = next)
        }
    }

    private fun previousStep() {
        _uiState.update {
            val prev = when (it.currentStep) {
                CheckoutStep.ADDRESS -> CheckoutStep.ADDRESS
                CheckoutStep.SCHEDULE -> CheckoutStep.ADDRESS
                CheckoutStep.REVIEW -> CheckoutStep.SCHEDULE
            }
            it.copy(currentStep = prev)
        }
    }

    private fun placeOrder() {
        val state = _uiState.value
        val address = state.selectedAddress ?: return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val cartItems = cartRepository.getCart().first()
                val order = orderRepository.createOrder(
                    cartItems = cartItems,
                    address = address,
                    subtotal = state.subtotal,
                    deliveryFee = state.deliveryFee,
                    serviceFee = state.serviceFee,
                    tax = state.tax,
                    tip = state.tip,
                    couponDiscount = state.couponDiscount
                ).first()
                cartRepository.clearCart().first()
                _uiState.update { it.copy(isLoading = false, placedOrder = order) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = "Failed to place order. Please try again.") }
            }
        }
    }

    private fun updateNewAddressField(field: String, value: String) {
        _uiState.update {
            when (field) {
                "label" -> it.copy(newAddressLabel = value)
                "street" -> it.copy(newAddressStreet = value)
                "apt" -> it.copy(newAddressApt = value)
                "city" -> it.copy(newAddressCity = value)
                "state" -> it.copy(newAddressState = value)
                "zip" -> it.copy(newAddressZip = value)
                "instructions" -> it.copy(newAddressInstructions = value)
                else -> it
            }
        }
    }

    private fun saveNewAddress() {
        val state = _uiState.value
        if (state.newAddressStreet.isBlank() || state.newAddressCity.isBlank() || state.newAddressZip.isBlank()) return

        viewModelScope.launch {
            val address = Address(
                id = "",
                label = state.newAddressLabel,
                street = state.newAddressStreet,
                apt = state.newAddressApt,
                city = state.newAddressCity,
                state = state.newAddressState,
                zipCode = state.newAddressZip,
                deliveryInstructions = state.newAddressInstructions
            )
            val saved = userRepository.addAddress(address).first()
            _uiState.update {
                it.copy(
                    addresses = it.addresses + saved,
                    selectedAddress = saved,
                    showAddAddress = false,
                    newAddressLabel = "Home",
                    newAddressStreet = "",
                    newAddressApt = "",
                    newAddressCity = "",
                    newAddressState = "IL",
                    newAddressZip = "",
                    newAddressInstructions = ""
                )
            }
        }
    }
}
