package com.example.fooddeliveryapp.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.repository.AuthRepository
import com.example.fooddeliveryapp.util.Constants
import com.example.fooddeliveryapp.util.Validators
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val rememberMe: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isPasswordVisible: Boolean = false,
    val failedAttempts: Int = 0,
    val isRateLimited: Boolean = false,
    val rateLimitEndTime: Long = 0,
    val loginSuccess: Boolean = false,
    val emailError: String? = null,
    val passwordError: String? = null
)

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email, emailError = null, error = null) }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update { it.copy(password = password, passwordError = null, error = null) }
    }

    fun onToggleRememberMe() {
        _uiState.update { it.copy(rememberMe = !it.rememberMe) }
    }

    fun onTogglePasswordVisibility() {
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun onSubmit() {
        val state = _uiState.value
        if (state.isRateLimited && System.currentTimeMillis() < state.rateLimitEndTime) {
            _uiState.update { it.copy(error = "Too many failed attempts. Please try again later.") }
            return
        }

        var hasError = false
        if (!Validators.isValidEmail(state.email)) {
            _uiState.update { it.copy(emailError = "Please enter a valid email") }
            hasError = true
        }
        if (state.password.length < Constants.MIN_PASSWORD_LENGTH) {
            _uiState.update { it.copy(passwordError = "Password must be at least ${Constants.MIN_PASSWORD_LENGTH} characters") }
            hasError = true
        }
        if (hasError) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            authRepository.login(state.email, state.password).collect { result ->
                result.onSuccess {
                    if (state.rememberMe) {
                        authRepository.setRememberMe(true)
                    }
                    _uiState.update { it.copy(isLoading = false, loginSuccess = true) }
                }.onFailure { e ->
                    val newAttempts = state.failedAttempts + 1
                    val isRateLimited = newAttempts >= Constants.MAX_FAILED_LOGIN_ATTEMPTS
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = e.message ?: "Login failed",
                            failedAttempts = newAttempts,
                            isRateLimited = isRateLimited,
                            rateLimitEndTime = if (isRateLimited) System.currentTimeMillis() + Constants.RATE_LIMIT_DURATION_MS else 0
                        )
                    }
                }
            }
        }
    }
}
