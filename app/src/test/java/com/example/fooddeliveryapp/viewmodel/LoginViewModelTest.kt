package com.example.fooddeliveryapp.viewmodel

import com.example.fooddeliveryapp.TestDispatcherRule
import com.example.fooddeliveryapp.data.model.User
import com.example.fooddeliveryapp.data.repository.AuthRepository
import com.example.fooddeliveryapp.ui.screens.auth.LoginViewModel
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private lateinit var authRepository: AuthRepository
    private lateinit var viewModel: LoginViewModel

    private val testUser = User(
        id = "user1",
        name = "Test User",
        email = "demo@fooddash.com",
        phone = "+1234567890",
        avatarUrl = "https://example.com/avatar.jpg"
    )

    @Before
    fun setup() {
        authRepository = mockk(relaxed = true)
        viewModel = LoginViewModel(authRepository)
    }

    @Test
    fun initialState_hasEmptyFields() {
        val state = viewModel.uiState.value
        assertEquals("", state.email)
        assertEquals("", state.password)
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertFalse(state.loginSuccess)
    }

    @Test
    fun onEmailChanged_updatesEmail() {
        viewModel.onEmailChanged("test@test.com")
        assertEquals("test@test.com", viewModel.uiState.value.email)
    }

    @Test
    fun onPasswordChanged_updatesPassword() {
        viewModel.onPasswordChanged("MyPass123")
        assertEquals("MyPass123", viewModel.uiState.value.password)
    }

    @Test
    fun onToggleRememberMe_togglesState() {
        assertFalse(viewModel.uiState.value.rememberMe)
        viewModel.onToggleRememberMe()
        assertTrue(viewModel.uiState.value.rememberMe)
        viewModel.onToggleRememberMe()
        assertFalse(viewModel.uiState.value.rememberMe)
    }

    @Test
    fun onTogglePasswordVisibility_togglesState() {
        assertFalse(viewModel.uiState.value.isPasswordVisible)
        viewModel.onTogglePasswordVisibility()
        assertTrue(viewModel.uiState.value.isPasswordVisible)
    }

    @Test
    fun onSubmit_withInvalidEmail_setsEmailError() {
        viewModel.onEmailChanged("notanemail")
        viewModel.onPasswordChanged("Password123")
        viewModel.onSubmit()
        assertEquals("Please enter a valid email", viewModel.uiState.value.emailError)
    }

    @Test
    fun onSubmit_withShortPassword_setsPasswordError() {
        viewModel.onEmailChanged("test@test.com")
        viewModel.onPasswordChanged("short")
        viewModel.onSubmit()
        assertEquals("Password must be at least 8 characters", viewModel.uiState.value.passwordError)
    }

    @Test
    fun onSubmit_withValidCredentials_loginSuccess() = runTest {
        every { authRepository.login("demo@fooddash.com", "Password123!") } returns flowOf(Result.success(testUser))
        viewModel.onEmailChanged("demo@fooddash.com")
        viewModel.onPasswordChanged("Password123!")
        viewModel.onSubmit()
        assertTrue(viewModel.uiState.value.loginSuccess)
    }

    @Test
    fun onSubmit_withInvalidCredentials_setsError() = runTest {
        every { authRepository.login("test@test.com", "WrongPass1") } returns flowOf(Result.failure(Exception("Invalid email or password")))
        viewModel.onEmailChanged("test@test.com")
        viewModel.onPasswordChanged("WrongPass1")
        viewModel.onSubmit()
        assertEquals("Invalid email or password", viewModel.uiState.value.error)
        assertEquals(1, viewModel.uiState.value.failedAttempts)
    }

    @Test
    fun onSubmit_repeatedFailures_triggersRateLimit() = runTest {
        every { authRepository.login(any(), any()) } returns flowOf(Result.failure(Exception("Invalid")))
        viewModel.onEmailChanged("test@test.com")
        viewModel.onPasswordChanged("WrongPass1")
        repeat(5) { viewModel.onSubmit() }
        assertTrue(viewModel.uiState.value.isRateLimited)
    }

    @Test
    fun onEmailChanged_clearsErrors() {
        viewModel.onEmailChanged("bad")
        viewModel.onPasswordChanged("Password123")
        viewModel.onSubmit()
        viewModel.onEmailChanged("new@test.com")
        assertNull(viewModel.uiState.value.emailError)
        assertNull(viewModel.uiState.value.error)
    }
}
