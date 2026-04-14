package com.example.fooddeliveryapp.viewmodel

import com.example.fooddeliveryapp.TestDispatcherRule
import com.example.fooddeliveryapp.data.model.User
import com.example.fooddeliveryapp.data.repository.AuthRepository
import com.example.fooddeliveryapp.ui.screens.auth.RegisterViewModel
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RegisterViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private lateinit var authRepository: AuthRepository
    private lateinit var viewModel: RegisterViewModel

    @Before
    fun setup() {
        authRepository = mockk(relaxed = true)
        viewModel = RegisterViewModel(authRepository)
    }

    @Test
    fun initialState_isStep0() {
        assertEquals(0, viewModel.uiState.value.currentStep)
        assertFalse(viewModel.uiState.value.isLoading)
    }

    @Test
    fun onNameChanged_updatesName() {
        viewModel.onNameChanged("John Doe")
        assertEquals("John Doe", viewModel.uiState.value.name)
    }

    @Test
    fun onEmailChanged_updatesEmail() {
        viewModel.onEmailChanged("john@test.com")
        assertEquals("john@test.com", viewModel.uiState.value.email)
    }

    @Test
    fun onPhoneChanged_updatesPhone() {
        viewModel.onPhoneChanged("1234567890")
        assertEquals("1234567890", viewModel.uiState.value.phone)
    }

    @Test
    fun onPasswordChanged_updatesPasswordAndStrength() {
        viewModel.onPasswordChanged("Str0ngP@ss!")
        assertEquals("Str0ngP@ss!", viewModel.uiState.value.password)
    }

    @Test
    fun validateStep1_withAllInvalid_setsErrors() {
        val result = viewModel.validateStep1()
        assertFalse(result)
        assertEquals("Please enter your name", viewModel.uiState.value.nameError)
        assertEquals("Please enter a valid email", viewModel.uiState.value.emailError)
    }

    @Test
    fun validateStep1_withPasswordMismatch_setsError() {
        viewModel.onNameChanged("John Doe")
        viewModel.onEmailChanged("john@test.com")
        viewModel.onPhoneChanged("1234567890")
        viewModel.onPasswordChanged("Password1")
        viewModel.onConfirmPasswordChanged("Different1")
        val result = viewModel.validateStep1()
        assertFalse(result)
        assertEquals("Passwords do not match", viewModel.uiState.value.confirmPasswordError)
    }

    @Test
    fun validateStep1_withValidData_returnsTrue() {
        viewModel.onNameChanged("John Doe")
        viewModel.onEmailChanged("john@test.com")
        viewModel.onPhoneChanged("1234567890")
        viewModel.onPasswordChanged("Password1")
        viewModel.onConfirmPasswordChanged("Password1")
        assertTrue(viewModel.validateStep1())
    }

    @Test
    fun nextStep_withValidStep1_movesToStep1() {
        viewModel.onNameChanged("John Doe")
        viewModel.onEmailChanged("john@test.com")
        viewModel.onPhoneChanged("1234567890")
        viewModel.onPasswordChanged("Password1")
        viewModel.onConfirmPasswordChanged("Password1")
        viewModel.nextStep()
        assertEquals(1, viewModel.uiState.value.currentStep)
    }

    @Test
    fun nextStep_withInvalidStep1_staysOnStep0() {
        viewModel.nextStep()
        assertEquals(0, viewModel.uiState.value.currentStep)
    }

    @Test
    fun previousStep_goesBack() {
        viewModel.onNameChanged("John Doe")
        viewModel.onEmailChanged("john@test.com")
        viewModel.onPhoneChanged("1234567890")
        viewModel.onPasswordChanged("Password1")
        viewModel.onConfirmPasswordChanged("Password1")
        viewModel.nextStep()
        viewModel.previousStep()
        assertEquals(0, viewModel.uiState.value.currentStep)
    }

    @Test
    fun previousStep_doesNotGoBelowZero() {
        viewModel.previousStep()
        assertEquals(0, viewModel.uiState.value.currentStep)
    }

    @Test
    fun toggleCuisine_addsAndRemoves() {
        viewModel.toggleCuisine("Italian")
        assertTrue(viewModel.uiState.value.favoriteCuisines.contains("Italian"))
        viewModel.toggleCuisine("Italian")
        assertFalse(viewModel.uiState.value.favoriteCuisines.contains("Italian"))
    }

    @Test
    fun toggleDietary_addsAndRemoves() {
        viewModel.toggleDietary("Vegetarian")
        assertTrue(viewModel.uiState.value.dietaryPreferences.contains("Vegetarian"))
        viewModel.toggleDietary("Vegetarian")
        assertFalse(viewModel.uiState.value.dietaryPreferences.contains("Vegetarian"))
    }

    @Test
    fun onSubmit_withSuccess_setsRegisterSuccess() = runTest {
        val testUser = User("u1", "John", "john@test.com", "+1234567890", "")
        every { authRepository.register(any(), any(), any(), any()) } returns flowOf(Result.success(testUser))
        viewModel.onNameChanged("John Doe")
        viewModel.onEmailChanged("john@test.com")
        viewModel.onPhoneChanged("1234567890")
        viewModel.onPasswordChanged("Password1")
        viewModel.onSubmit()
        assertTrue(viewModel.uiState.value.registerSuccess)
    }

    @Test
    fun onSubmit_withFailure_setsError() = runTest {
        every { authRepository.register(any(), any(), any(), any()) } returns flowOf(Result.failure(Exception("Email already registered")))
        viewModel.onSubmit()
        assertEquals("Email already registered", viewModel.uiState.value.error)
    }

    @Test
    fun onTogglePasswordVisibility_toggles() {
        assertFalse(viewModel.uiState.value.isPasswordVisible)
        viewModel.onTogglePasswordVisibility()
        assertTrue(viewModel.uiState.value.isPasswordVisible)
    }
}
