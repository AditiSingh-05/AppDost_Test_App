package com.example.fooddeliveryapp.ui.screens.account

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.ui.theme.ThemeMode
import com.example.fooddeliveryapp.util.Constants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val language: String = "English",
    val pushNotifications: Boolean = true,
    val emailNotifications: Boolean = true,
    val orderUpdates: Boolean = true,
    val promotionalEmails: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : ViewModel() {

    private val themeModeKey = stringPreferencesKey(Constants.THEME_MODE_KEY)

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            val prefs = dataStore.data.first()
            val themeName = prefs[themeModeKey] ?: ThemeMode.SYSTEM.name
            _uiState.update {
                it.copy(themeMode = ThemeMode.valueOf(themeName))
            }
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        _uiState.update { it.copy(themeMode = mode) }
        viewModelScope.launch {
            dataStore.edit { it[themeModeKey] = mode.name }
        }
    }

    fun setLanguage(language: String) {
        _uiState.update { it.copy(language = language) }
    }

    fun togglePushNotifications() {
        _uiState.update { it.copy(pushNotifications = !it.pushNotifications) }
    }

    fun toggleEmailNotifications() {
        _uiState.update { it.copy(emailNotifications = !it.emailNotifications) }
    }

    fun toggleOrderUpdates() {
        _uiState.update { it.copy(orderUpdates = !it.orderUpdates) }
    }

    fun togglePromotionalEmails() {
        _uiState.update { it.copy(promotionalEmails = !it.promotionalEmails) }
    }
}
