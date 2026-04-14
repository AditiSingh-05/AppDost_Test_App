package com.example.fooddeliveryapp.viewmodel

import com.example.fooddeliveryapp.TestDispatcherRule
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.repository.CartRepository
import com.example.fooddeliveryapp.data.repository.PromotionRepository
import com.example.fooddeliveryapp.ui.screens.cart.CartEvent
import com.example.fooddeliveryapp.ui.screens.cart.CartViewModel
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CartViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private lateinit var cartRepository: CartRepository
    private lateinit var promotionRepository: PromotionRepository
    private lateinit var viewModel: CartViewModel

    private val testFoodItem = FoodItem(
        id = "food1",
        name = "Test Burger",
        description = "A test burger",
        price = 999,
        imageUrl = "https://example.com/burger.jpg",
        category = "Burgers",
        rating = 4.5f,
        ratingCount = 100,
        calories = 500,
        deliveryTime = "20-30 min"
    )

    private val testCartItems = listOf(
        CartItem(id = "cart1", foodItem = testFoodItem, quantity = 2, totalPrice = 1998),
        CartItem(id = "cart2", foodItem = testFoodItem.copy(id = "food2", name = "Fries"), quantity = 1, totalPrice = 499)
    )

    private val cartFlow = MutableStateFlow<List<CartItem>>(emptyList())

    @Before
    fun setup() {
        cartRepository = mockk(relaxed = true)
        promotionRepository = mockk(relaxed = true)
        every { cartRepository.getCart() } returns cartFlow
        viewModel = CartViewModel(cartRepository, promotionRepository)
    }

    @Test
    fun initialState_isEmpty() {
        assertTrue(viewModel.uiState.value.isEmpty)
        assertEquals(0, viewModel.uiState.value.itemCount)
    }

    @Test
    fun cartItems_reflectedInState() = runTest {
        cartFlow.value = testCartItems
        val state = viewModel.uiState.value
        assertEquals(2, state.items.size)
        assertEquals(3, state.itemCount)
        assertFalse(state.isEmpty)
    }

    @Test
    fun subtotal_calculatedCorrectly() = runTest {
        cartFlow.value = testCartItems
        assertEquals(2497, viewModel.uiState.value.subtotal)
    }

    @Test
    fun deliveryFee_freeAboveThreshold() = runTest {
        cartFlow.value = listOf(
            CartItem(id = "cart1", foodItem = testFoodItem, quantity = 3, totalPrice = 2997)
        )
        assertEquals(0, viewModel.uiState.value.deliveryFee)
    }

    @Test
    fun deliveryFee_chargedBelowThreshold() = runTest {
        cartFlow.value = listOf(
            CartItem(id = "cart1", foodItem = testFoodItem, quantity = 1, totalPrice = 500)
        )
        assertEquals(299, viewModel.uiState.value.deliveryFee)
    }

    @Test
    fun removeItem_callsRepository() = runTest {
        every { cartRepository.removeItem("cart1") } returns flowOf(emptyList())
        viewModel.onEvent(CartEvent.RemoveItem("cart1"))
        verify { cartRepository.removeItem("cart1") }
    }

    @Test
    fun updateQuantity_callsRepository() = runTest {
        every { cartRepository.updateQuantity("cart1", 5) } returns flowOf(emptyList())
        viewModel.onEvent(CartEvent.UpdateQuantity("cart1", 5))
        verify { cartRepository.updateQuantity("cart1", 5) }
    }

    @Test
    fun updateQuantity_zeroRemovesItem() = runTest {
        every { cartRepository.removeItem("cart1") } returns flowOf(emptyList())
        viewModel.onEvent(CartEvent.UpdateQuantity("cart1", 0))
        verify { cartRepository.removeItem("cart1") }
    }

    @Test
    fun clearCart_showsDialog() {
        viewModel.onEvent(CartEvent.ClearCart)
        assertTrue(viewModel.uiState.value.showClearCartDialog)
    }

    @Test
    fun dismissClearCartDialog_hidesDialog() {
        viewModel.onEvent(CartEvent.ClearCart)
        viewModel.onEvent(CartEvent.DismissClearCartDialog)
        assertFalse(viewModel.uiState.value.showClearCartDialog)
    }

    @Test
    fun confirmClearCart_clearsItems() = runTest {
        every { cartRepository.clearCart() } returns flowOf(Unit)
        viewModel.onEvent(CartEvent.ClearCart)
        viewModel.onEvent(CartEvent.ConfirmClearCart)
        assertFalse(viewModel.uiState.value.showClearCartDialog)
    }

    @Test
    fun setTip_updatesState() = runTest {
        every { cartRepository.setTip(500) } returns flowOf(500)
        viewModel.onEvent(CartEvent.SetTip(500))
        assertEquals(500, viewModel.uiState.value.tip)
    }

    @Test
    fun updateCouponCode_updatesState() {
        viewModel.onEvent(CartEvent.UpdateCouponCode("SAVE20"))
        assertEquals("SAVE20", viewModel.uiState.value.couponCode)
    }

    @Test
    fun applyCoupon_withInvalidCode_setsError() = runTest {
        cartFlow.value = testCartItems
        every { promotionRepository.validateCoupon("INVALID", any()) } returns flowOf(null)
        viewModel.onEvent(CartEvent.ApplyCoupon("INVALID"))
        assertEquals("Invalid or expired coupon code", viewModel.uiState.value.couponError)
    }

    @Test
    fun removeCoupon_clearsState() {
        viewModel.onEvent(CartEvent.RemoveCoupon)
        assertEquals(null, viewModel.uiState.value.appliedCoupon)
        assertEquals(0, viewModel.uiState.value.couponDiscount)
        assertEquals("", viewModel.uiState.value.couponCode)
    }

    @Test
    fun setCustomTip_parsesCorrectly() = runTest {
        every { cartRepository.setTip(any()) } returns flowOf(0)
        viewModel.onEvent(CartEvent.SetCustomTip("5.50"))
        assertEquals(550, viewModel.uiState.value.tip)
        assertTrue(viewModel.uiState.value.isCustomTip)
    }

    @Test
    fun setCustomTip_invalidInput_setsZero() = runTest {
        every { cartRepository.setTip(any()) } returns flowOf(0)
        viewModel.onEvent(CartEvent.SetCustomTip("abc"))
        assertEquals(0, viewModel.uiState.value.tip)
    }
}
