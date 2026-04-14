package com.example.fooddeliveryapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import com.example.fooddeliveryapp.TestDispatcherRule
import com.example.fooddeliveryapp.data.model.Address
import com.example.fooddeliveryapp.data.model.Order
import com.example.fooddeliveryapp.data.model.OrderStatus
import com.example.fooddeliveryapp.data.repository.OrderRepository
import com.example.fooddeliveryapp.ui.screens.orders.OrderTrackingViewModel
import com.example.fooddeliveryapp.ui.screens.orders.TrackingEvent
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
class OrderTrackingViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private lateinit var orderRepository: OrderRepository

    private val testAddress = Address(
        id = "addr1",
        label = "Home",
        street = "123 Main St",
        city = "Chicago",
        state = "IL",
        zipCode = "60601",
        isDefault = true
    )

    private val testOrder = Order(
        id = "ord1",
        items = emptyList(),
        status = OrderStatus.PREPARING,
        createdAt = System.currentTimeMillis(),
        deliveryAddress = testAddress,
        deliveryTime = "25-35 min",
        subtotal = 2000,
        deliveryFee = 299,
        serviceFee = 70,
        tax = 178,
        tip = 300,
        couponDiscount = 0,
        total = 2847
    )

    @Before
    fun setup() {
        orderRepository = mockk(relaxed = true)
    }

    private fun createViewModel(orderId: String = "ord1"): OrderTrackingViewModel {
        val savedStateHandle = SavedStateHandle(mapOf("id" to orderId))
        return OrderTrackingViewModel(savedStateHandle, orderRepository)
    }

    @Test
    fun init_loadsOrder() = runTest {
        every { orderRepository.getOrderById("ord1") } returns flowOf(testOrder)
        val viewModel = createViewModel()
        assertEquals(testOrder, viewModel.uiState.value.order)
        assertFalse(viewModel.uiState.value.isLoading)
    }

    @Test
    fun init_setsCorrectStep() = runTest {
        every { orderRepository.getOrderById("ord1") } returns flowOf(testOrder)
        val viewModel = createViewModel()
        assertEquals(2, viewModel.uiState.value.currentStep)
    }

    @Test
    fun init_withDeliveredOrder_showsRating() = runTest {
        val deliveredOrder = testOrder.copy(status = OrderStatus.DELIVERED)
        every { orderRepository.getOrderById("ord1") } returns flowOf(deliveredOrder)
        val viewModel = createViewModel()
        assertTrue(viewModel.uiState.value.showRating)
        assertTrue(viewModel.uiState.value.isDelivered)
    }

    @Test
    fun init_withNonExistentOrder_stopsLoading() = runTest {
        every { orderRepository.getOrderById("missing") } returns flowOf(null)
        val viewModel = createViewModel("missing")
        assertFalse(viewModel.uiState.value.isLoading)
    }

    @Test
    fun toggleOrderDetails_togglesVisibility() = runTest {
        every { orderRepository.getOrderById("ord1") } returns flowOf(testOrder)
        val viewModel = createViewModel()
        assertFalse(viewModel.uiState.value.showOrderDetails)
        viewModel.onEvent(TrackingEvent.ToggleOrderDetails)
        assertTrue(viewModel.uiState.value.showOrderDetails)
        viewModel.onEvent(TrackingEvent.ToggleOrderDetails)
        assertFalse(viewModel.uiState.value.showOrderDetails)
    }

    @Test
    fun setFoodRating_updatesRating() = runTest {
        every { orderRepository.getOrderById("ord1") } returns flowOf(testOrder.copy(status = OrderStatus.DELIVERED))
        val viewModel = createViewModel()
        viewModel.onEvent(TrackingEvent.SetFoodRating(4.0f))
        assertEquals(4.0f, viewModel.uiState.value.foodRating)
    }

    @Test
    fun setDriverRating_updatesRating() = runTest {
        every { orderRepository.getOrderById("ord1") } returns flowOf(testOrder.copy(status = OrderStatus.DELIVERED))
        val viewModel = createViewModel()
        viewModel.onEvent(TrackingEvent.SetDriverRating(5.0f))
        assertEquals(5.0f, viewModel.uiState.value.driverRating)
    }

    @Test
    fun submitRating_hidesRatingSection() = runTest {
        every { orderRepository.getOrderById("ord1") } returns flowOf(testOrder.copy(status = OrderStatus.DELIVERED))
        val viewModel = createViewModel()
        viewModel.onEvent(TrackingEvent.SubmitRating)
        assertFalse(viewModel.uiState.value.showRating)
    }

    @Test
    fun estimatedTime_correctForStep() = runTest {
        every { orderRepository.getOrderById("ord1") } returns flowOf(testOrder)
        val viewModel = createViewModel()
        assertEquals("15-25 min", viewModel.uiState.value.estimatedTime)
    }
}
