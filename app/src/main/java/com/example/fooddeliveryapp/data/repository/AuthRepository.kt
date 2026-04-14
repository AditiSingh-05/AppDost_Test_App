package com.example.fooddeliveryapp.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.fooddeliveryapp.data.local.UserData
import com.example.fooddeliveryapp.data.model.User
import com.example.fooddeliveryapp.util.ApiSimulator
import com.example.fooddeliveryapp.util.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class AuthRepository(private val dataStore: DataStore<Preferences>) {

    private val authTokenKey = stringPreferencesKey(Constants.AUTH_TOKEN_KEY)
    private val rememberMeKey = booleanPreferencesKey(Constants.REMEMBER_ME_KEY)
    private val onboardingCompletedKey = booleanPreferencesKey(Constants.ONBOARDING_COMPLETED_KEY)

    private val currentUserState = MutableStateFlow<User?>(null)

    fun login(email: String, password: String): Flow<Result<User>> = flow {
        ApiSimulator.simulateDelay()
        val isDemo = email == "demo@fooddash.com" && password == "Password123!"
        val isTest = email.endsWith("@test.com") && password == "Test1234!"
        if (isDemo || isTest) {
            val user = if (isDemo) UserData.demoUser else UserData.users.find { it.email == email } ?: UserData.demoUser.copy(email = email)
            currentUserState.value = user
            dataStore.edit { it[authTokenKey] = "token_${user.id}_${System.currentTimeMillis()}" }
            emit(Result.success(user))
        } else {
            emit(Result.failure(Exception("Invalid email or password")))
        }
    }

    fun register(name: String, email: String, phone: String, password: String): Flow<Result<User>> = flow {
        ApiSimulator.simulateDelay()
        if (UserData.users.any { it.email == email }) {
            emit(Result.failure(Exception("Email already registered")))
        } else {
            val newUser = User(
                id = "user_${System.currentTimeMillis()}",
                name = name,
                email = email,
                phone = phone,
                avatarUrl = "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=200"
            )
            currentUserState.value = newUser
            dataStore.edit { it[authTokenKey] = "token_${newUser.id}_${System.currentTimeMillis()}" }
            emit(Result.success(newUser))
        }
    }

    fun logout(): Flow<Unit> = flow {
        currentUserState.value = null
        dataStore.edit { it.remove(authTokenKey) }
        emit(Unit)
    }

    fun getCurrentUser(): Flow<User?> = flow {
        emit(currentUserState.value)
    }

    fun isLoggedIn(): Flow<Boolean> = flow {
        val prefs = dataStore.data.first()
        val token = prefs[authTokenKey]
        if (token != null && currentUserState.value == null) {
            currentUserState.value = UserData.demoUser
        }
        emit(token != null)
    }

    fun isOnboardingCompleted(): Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[onboardingCompletedKey] ?: false
    }

    suspend fun setOnboardingCompleted() {
        dataStore.edit { it[onboardingCompletedKey] = true }
    }

    suspend fun setRememberMe(remember: Boolean) {
        dataStore.edit { it[rememberMeKey] = remember }
    }

    fun getRememberMe(): Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[rememberMeKey] ?: false
    }
}
