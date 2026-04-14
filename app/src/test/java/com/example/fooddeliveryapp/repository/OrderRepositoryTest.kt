package com.example.fooddeliveryapp.repository

import com.example.fooddeliveryapp.data.model.Address
import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.model.OrderStatus
import com.example.fooddeliveryapp.data.repository.OrderRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class OrderRepositoryTest {

    private lateinit var repository: OrderRepository

    private val testAddress = Address(
        id = "addr1", label = "Home", street = "123 Main St",
        city = "Chicago", state = "IL", zipCode = "60601", isDefault = true
    )

    private val testFoodItem = FoodItem(
        id = "food1", name = "Burger", description = "Tasty",
        price = 999, imageUrl = "", category = "Burgers", rating = 4.5f,
        ratingCount = 100, calories = 500, deliveryTime = "20 min"
    )

    private val testCartItems = listOf(
        CartItem(id = "cart1", foodItem = testFoodItem, quantity = 2, totalPrice = 1998)
    )

    @Before
    fun setup() {
        repository = OrderRepository()
    }

    @Test
    fun getOrders_returnsNonEmptyList() = runTest {
        val orders = repository.getOrders().first()
        assertTrue(orders.isNotEmpty())
    }

    @Test
    fun getOrders_sortedByDateDescending() = runTest {
        val orders = repository.getOrders().first()
        for (i in 0 until orders.size - 1) {
            assertTrue(orders[i].createdAt >= orders[i + 1].createdAt)
        }
    }

    @Test
    fun getOrderById_withValidId_returnsOrder() = runTest {
        val orders = repository.getOrders().first()
        val id = orders.first().id
        val order = repository.getOrderById(id).first()
        assertNotNull(order)
        assertEquals(id, order!!.id)
    }

    @Test
    fun getOrderById_withInvalidId_returnsNull() = runTest {
        val order = repository.getOrderById("nonexistent").first()
        assertEquals(null, order)
    }

    @Test
    fun createOrder_addsNewOrder() = runTest {
        val initialCount = repository.getOrders().first().size
        repository.createOrder(
            testCartItems, testAddress,
            subtotal = 1998, deliveryFee = 299, serviceFee = 70,
            tax = 178, tip = 300, couponDiscount = 0
        ).first()
        val newCount = repository.getOrders().first().size
        assertEquals(initialCount + 1, newCount)
    }

    @Test
    fun createOrder_setsStatusToPlaced() = runTest {
        val order = repository.createOrder(
            testCartItems, testAddress,
            subtotal = 1998, deliveryFee = 299, serviceFee = 70,
            tax = 178, tip = 300, couponDiscount = 0
        ).first()
        assertEquals(OrderStatus.PLACED, order.status)
    }

    @Test
    fun createOrder_calculatesCorrectTotal() = runTest {
        val order = repository.createOrder(
            testCartItems, testAddress,
            subtotal = 1998, deliveryFee = 299, serviceFee = 70,
            tax = 178, tip = 300, couponDiscount = 100
        ).first()
        assertEquals(1998 + 299 + 70 + 178 + 300 - 100, order.total)
    }

    @Test
    fun cancelOrder_updatesStatus() = runTest {
        val order = repository.createOrder(
            testCartItems, testAddress,
            subtotal = 1998, deliveryFee = 299, serviceFee = 70,
            tax = 178, tip = 300, couponDiscount = 0
        ).first()
        val success = repository.cancelOrder(order.id).first()
        assertTrue(success)
        val cancelled = repository.getOrderById(order.id).first()
        assertEquals(OrderStatus.CANCELLED, cancelled?.status)
    }

    @Test
    fun cancelOrder_withInvalidId_returnsFalse() = runTest {
        val success = repository.cancelOrder("nonexistent").first()
        assertFalse(success)
    }

    @Test
    fun simulateOrderProgress_advancesStatus() = runTest {
        val order = repository.createOrder(
            testCartItems, testAddress,
            subtotal = 1998, deliveryFee = 299, serviceFee = 70,
            tax = 178, tip = 300, couponDiscount = 0
        ).first()
        val updated = repository.simulateOrderProgress(order.id).first()
        assertNotNull(updated)
        assertEquals(OrderStatus.CONFIRMED, updated!!.status)
    }

    @Test
    fun getActiveOrders_returnsOnlyActive() = runTest {
        val activeOrders = repository.getActiveOrders().first()
        val inactiveStatuses = listOf(OrderStatus.DELIVERED, OrderStatus.CANCELLED)
        assertTrue(activeOrders.none { it.status in inactiveStatuses })
    }
}
