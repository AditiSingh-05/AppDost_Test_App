package com.example.fooddeliveryapp.repository

import com.example.fooddeliveryapp.data.model.CartItem
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.repository.CartRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CartRepositoryTest {

    private lateinit var repository: CartRepository

    private val testFoodItem = FoodItem(
        id = "food1", name = "Test Burger", description = "A test burger",
        price = 999, imageUrl = "https://example.com/img.jpg",
        category = "Burgers", rating = 4.5f, ratingCount = 100,
        calories = 500, deliveryTime = "20 min"
    )

    private val testCartItem = CartItem(
        id = "cart1", foodItem = testFoodItem, quantity = 1, totalPrice = 999
    )

    @Before
    fun setup() {
        repository = CartRepository()
    }

    @Test
    fun getCart_initiallyEmpty() = runTest {
        val cart = repository.getCart().first()
        assertTrue(cart.isEmpty())
    }

    @Test
    fun addItem_addsToCart() = runTest {
        val result = repository.addItem(testCartItem).first()
        assertEquals(1, result.size)
        assertEquals("cart1", result[0].id)
    }

    @Test
    fun addItem_duplicateMergesQuantity() = runTest {
        repository.addItem(testCartItem).first()
        val duplicateItem = testCartItem.copy(id = "cart2")
        val result = repository.addItem(duplicateItem).first()
        assertEquals(1, result.size)
        assertEquals(2, result[0].quantity)
    }

    @Test
    fun removeItem_removesFromCart() = runTest {
        repository.addItem(testCartItem).first()
        val result = repository.removeItem("cart1").first()
        assertTrue(result.isEmpty())
    }

    @Test
    fun removeItem_nonExistentDoesNothing() = runTest {
        repository.addItem(testCartItem).first()
        val result = repository.removeItem("nonexistent").first()
        assertEquals(1, result.size)
    }

    @Test
    fun updateQuantity_updatesCorrectly() = runTest {
        repository.addItem(testCartItem).first()
        val result = repository.updateQuantity("cart1", 3).first()
        assertEquals(3, result[0].quantity)
        assertEquals(2997, result[0].totalPrice)
    }

    @Test
    fun clearCart_emptiesCart() = runTest {
        repository.addItem(testCartItem).first()
        repository.clearCart().first()
        val cart = repository.getCart().first()
        assertTrue(cart.isEmpty())
    }

    @Test
    fun setTip_updatesTipState() = runTest {
        val tip = repository.setTip(500).first()
        assertEquals(500, tip)
    }

    @Test
    fun getTip_returnsCurrentTip() = runTest {
        repository.setTip(400).first()
        val tip = repository.getTip().first()
        assertEquals(400, tip)
    }

    @Test
    fun isItemInCart_returnsTrueWhenPresent() = runTest {
        repository.addItem(testCartItem).first()
        val inCart = repository.isItemInCart("food1").first()
        assertTrue(inCart)
    }

    @Test
    fun isItemInCart_returnsFalseWhenAbsent() = runTest {
        val inCart = repository.isItemInCart("food1").first()
        assertFalse(inCart)
    }

    @Test
    fun getCartItemForFood_returnsItem() = runTest {
        repository.addItem(testCartItem).first()
        val item = repository.getCartItemForFood("food1").first()
        assertEquals("cart1", item?.id)
    }

    @Test
    fun getCartItemForFood_returnsNullWhenAbsent() = runTest {
        val item = repository.getCartItemForFood("nonexistent").first()
        assertNull(item)
    }

    @Test
    fun getCartItemCount_returnsCorrectCount() = runTest {
        repository.addItem(testCartItem).first()
        val secondItem = CartItem(
            id = "cart2",
            foodItem = testFoodItem.copy(id = "food2"),
            quantity = 2,
            totalPrice = 1998
        )
        repository.addItem(secondItem).first()
        val count = repository.getCartItemCount().first()
        assertEquals(3, count)
    }
}
