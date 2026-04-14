package com.example.fooddeliveryapp.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.repository.AuthRepository
import com.example.fooddeliveryapp.util.PasswordStrength
import com.example.fooddeliveryapp.util.Validators
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RegisterUiState(
    val currentStep: Int = 0,
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val favoriteCuisines: List<String> = emptyList(),
    val dietaryPreferences: List<String> = emptyList(),
    val spiceTolerance: Float = 0.5f,
    val addressLabel: String = "Home",
    val street: String = "",
    val apt: String = "",
    val city: String = "",
    val state: String = "",
    val zipCode: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val passwordStrength: PasswordStrength = PasswordStrength.WEAK,
    val registerSuccess: Boolean = false,
    val nameError: String? = null,
    val emailError: String? = null,
    val phoneError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val isPasswordVisible: Boolean = false
)

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onNameChanged(name: String) {
        _uiState.update { it.copy(name = name, nameError = null) }
    }

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email, emailError = null) }
    }

    fun onPhoneChanged(phone: String) {
        _uiState.update { it.copy(phone = phone, phoneError = null) }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update {
            it.copy(
                password = password,
                passwordError = null,
                passwordStrength = Validators.getPasswordStrength(password)
            )
        }
    }

    fun onConfirmPasswordChanged(confirmPassword: String) {
        _uiState.update { it.copy(confirmPassword = confirmPassword, confirmPasswordError = null) }
    }

    fun onTogglePasswordVisibility() {
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun toggleCuisine(cuisine: String) {
        _uiState.update {
            val current = it.favoriteCuisines.toMutableList()
            if (current.contains(cuisine)) current.remove(cuisine) else current.add(cuisine)
            it.copy(favoriteCuisines = current)
        }
    }

    fun toggleDietary(dietary: String) {
        _uiState.update {
            val current = it.dietaryPreferences.toMutableList()
            if (current.contains(dietary)) current.remove(dietary) else current.add(dietary)
            it.copy(dietaryPreferences = current)
        }
    }

    fun onSpiceToleranceChanged(value: Float) {
        _uiState.update { it.copy(spiceTolerance = value) }
    }

    fun onAddressLabelChanged(label: String) {
        _uiState.update { it.copy(addressLabel = label) }
    }

    fun onStreetChanged(street: String) {
        _uiState.update { it.copy(street = street) }
    }

    fun onAptChanged(apt: String) {
        _uiState.update { it.copy(apt = apt) }
    }

    fun onCityChanged(city: String) {
        _uiState.update { it.copy(city = city) }
    }

    fun onStateChanged(state: String) {
        _uiState.update { it.copy(state = state) }
    }

    fun onZipCodeChanged(zipCode: String) {
        _uiState.update { it.copy(zipCode = zipCode) }
    }

    fun validateStep1(): Boolean {
        val state = _uiState.value
        var valid = true
        if (!Validators.isValidName(state.name)) {
            _uiState.update { it.copy(nameError = "Please enter your name") }
            valid = false
        }
        if (!Validators.isValidEmail(state.email)) {
            _uiState.update { it.copy(emailError = "Please enter a valid email") }
            valid = false
        }
        if (!Validators.isValidPhone(state.phone)) {
            _uiState.update { it.copy(phoneError = "Please enter a valid phone number") }
            valid = false
        }
        if (!Validators.isValidPassword(state.password)) {
            _uiState.update { it.copy(passwordError = "Password must be at least 8 characters with upper, lower, and digit") }
            valid = false
        }
        if (state.password != state.confirmPassword) {
            _uiState.update { it.copy(confirmPasswordError = "Passwords do not match") }
            valid = false
        }
        return valid
    }

    fun nextStep() {
        val state = _uiState.value
        when (state.currentStep) {
            0 -> if (validateStep1()) _uiState.update { it.copy(currentStep = 1) }
            1 -> _uiState.update { it.copy(currentStep = 2) }
        }
    }

    fun previousStep() {
        _uiState.update { it.copy(currentStep = (it.currentStep - 1).coerceAtLeast(0)) }
    }

    fun skipStep() {
        _uiState.update { it.copy(currentStep = it.currentStep + 1) }
    }

    fun onSubmit() {
        val state = _uiState.value
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            authRepository.register(state.name, state.email, state.phone, state.password).collect { result ->
                result.onSuccess {
                    _uiState.update { it.copy(isLoading = false, registerSuccess = true) }
                }.onFailure { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message ?: "Registration failed") }
                }
            }
        }
    }
}
