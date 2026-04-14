package com.example.fooddeliveryapp.ui.screens.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.User
import com.example.fooddeliveryapp.data.repository.AuthRepository
import com.example.fooddeliveryapp.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val avatarUrl: String = "",
    val dateOfBirth: String = "",
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val nameError: String? = null,
    val phoneError: String? = null,
    val saveSuccess: Boolean = false
)

sealed interface ProfileEvent {
    data class UpdateName(val name: String) : ProfileEvent
    data class UpdatePhone(val phone: String) : ProfileEvent
    data class UpdateDOB(val dob: String) : ProfileEvent
    data class UpdateAvatar(val url: String) : ProfileEvent
    object Save : ProfileEvent
    object ClearSaveSuccess : ProfileEvent
}

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private var currentUser: User? = null

    init {
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            userRepository.getProfile().collect { user ->
                currentUser = user
                _uiState.update {
                    it.copy(
                        name = user.name,
                        email = user.email,
                        phone = user.phone,
                        avatarUrl = user.avatarUrl,
                        dateOfBirth = user.dateOfBirth,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onEvent(event: ProfileEvent) {
        when (event) {
            is ProfileEvent.UpdateName -> {
                _uiState.update { it.copy(name = event.name, nameError = null) }
            }
            is ProfileEvent.UpdatePhone -> {
                _uiState.update { it.copy(phone = event.phone, phoneError = null) }
            }
            is ProfileEvent.UpdateDOB -> {
                _uiState.update { it.copy(dateOfBirth = event.dob) }
            }
            is ProfileEvent.UpdateAvatar -> {
                _uiState.update { it.copy(avatarUrl = event.url) }
            }
            is ProfileEvent.Save -> saveProfile()
            is ProfileEvent.ClearSaveSuccess -> {
                _uiState.update { it.copy(saveSuccess = false) }
            }
        }
    }

    private fun saveProfile() {
        val state = _uiState.value
        var hasError = false

        if (state.name.length < 2 || state.name.length > 50) {
            _uiState.update { it.copy(nameError = "Name must be 2-50 characters") }
            hasError = true
        }

        if (state.phone.isNotBlank() && !state.phone.matches(Regex("^\\+?[0-9]{10,15}$"))) {
            _uiState.update { it.copy(phoneError = "Invalid phone number") }
            hasError = true
        }

        if (hasError) return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            val updatedUser = currentUser?.copy(
                name = state.name,
                phone = state.phone,
                avatarUrl = state.avatarUrl,
                dateOfBirth = state.dateOfBirth
            ) ?: return@launch

            userRepository.updateProfile(updatedUser).collect { user ->
                currentUser = user
                _uiState.update { it.copy(isSaving = false, saveSuccess = true) }
            }
        }
    }
}
