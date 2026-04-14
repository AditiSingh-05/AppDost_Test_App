package com.example.fooddeliveryapp.ui.screens.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.repository.AuthRepository
import com.example.fooddeliveryapp.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AccountHubUiState(
    val name: String = "",
    val email: String = "",
    val avatarUrl: String = ""
)

@HiltViewModel
class AccountHubViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AccountHubUiState())
    val uiState: StateFlow<AccountHubUiState> = _uiState.asStateFlow()

    init {
        loadUser()
    }

    private fun loadUser() {
        viewModelScope.launch {
            userRepository.getProfile().collect { user ->
                _uiState.update {
                    it.copy(
                        name = user.name,
                        email = user.email,
                        avatarUrl = user.avatarUrl
                    )
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout().collect {}
        }
    }
}
