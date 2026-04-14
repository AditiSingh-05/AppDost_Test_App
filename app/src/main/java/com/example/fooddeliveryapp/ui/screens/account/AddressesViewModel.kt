package com.example.fooddeliveryapp.ui.screens.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.Address
import com.example.fooddeliveryapp.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddressesUiState(
    val addresses: List<Address> = emptyList(),
    val isLoading: Boolean = true,
    val showForm: Boolean = false,
    val editingAddress: Address? = null,
    val formLabel: String = "Home",
    val formStreet: String = "",
    val formApt: String = "",
    val formCity: String = "",
    val formState: String = "",
    val formZipCode: String = "",
    val formInstructions: String = "",
    val maxReached: Boolean = false
)

@HiltViewModel
class AddressesViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddressesUiState())
    val uiState: StateFlow<AddressesUiState> = _uiState.asStateFlow()

    init {
        loadAddresses()
    }

    private fun loadAddresses() {
        viewModelScope.launch {
            userRepository.getAddresses().collect { addresses ->
                _uiState.update {
                    it.copy(
                        addresses = addresses.sortedByDescending { a -> a.isDefault },
                        isLoading = false,
                        maxReached = addresses.size >= 10
                    )
                }
            }
        }
    }

    fun showAddForm() {
        if (_uiState.value.maxReached) return
        _uiState.update {
            it.copy(
                showForm = true,
                editingAddress = null,
                formLabel = "Home",
                formStreet = "",
                formApt = "",
                formCity = "",
                formState = "",
                formZipCode = "",
                formInstructions = ""
            )
        }
    }

    fun showEditForm(address: Address) {
        _uiState.update {
            it.copy(
                showForm = true,
                editingAddress = address,
                formLabel = address.label,
                formStreet = address.street,
                formApt = address.apt,
                formCity = address.city,
                formState = address.state,
                formZipCode = address.zipCode,
                formInstructions = address.deliveryInstructions
            )
        }
    }

    fun hideForm() {
        _uiState.update { it.copy(showForm = false, editingAddress = null) }
    }

    fun updateFormLabel(label: String) { _uiState.update { it.copy(formLabel = label) } }
    fun updateFormStreet(street: String) { _uiState.update { it.copy(formStreet = street) } }
    fun updateFormApt(apt: String) { _uiState.update { it.copy(formApt = apt) } }
    fun updateFormCity(city: String) { _uiState.update { it.copy(formCity = city) } }
    fun updateFormState(state: String) { _uiState.update { it.copy(formState = state) } }
    fun updateFormZipCode(zip: String) { _uiState.update { it.copy(formZipCode = zip) } }
    fun updateFormInstructions(inst: String) { _uiState.update { it.copy(formInstructions = inst) } }

    fun saveAddress() {
        val state = _uiState.value
        if (state.formStreet.isBlank() || state.formCity.isBlank() || state.formState.isBlank() || !state.formZipCode.matches(Regex("^\\d{5}$"))) return

        viewModelScope.launch {
            val editing = state.editingAddress
            if (editing != null) {
                val updated = editing.copy(
                    label = state.formLabel,
                    street = state.formStreet,
                    apt = state.formApt,
                    city = state.formCity,
                    state = state.formState,
                    zipCode = state.formZipCode,
                    deliveryInstructions = state.formInstructions
                )
                userRepository.updateAddress(updated).collect { }
            } else {
                val newAddress = Address(
                    id = "",
                    label = state.formLabel,
                    street = state.formStreet,
                    apt = state.formApt,
                    city = state.formCity,
                    state = state.formState,
                    zipCode = state.formZipCode,
                    deliveryInstructions = state.formInstructions
                )
                userRepository.addAddress(newAddress).collect { }
            }
            hideForm()
            loadAddresses()
        }
    }

    fun deleteAddress(id: String) {
        viewModelScope.launch {
            userRepository.deleteAddress(id).collect { }
            loadAddresses()
        }
    }

    fun setDefault(id: String) {
        viewModelScope.launch {
            userRepository.setDefaultAddress(id).collect { }
            loadAddresses()
        }
    }
}
