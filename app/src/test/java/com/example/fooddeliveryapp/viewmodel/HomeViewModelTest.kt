package com.example.fooddeliveryapp.viewmodel

import com.example.fooddeliveryapp.TestDispatcherRule
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.model.Promotion
import com.example.fooddeliveryapp.data.repository.FoodRepository
import com.example.fooddeliveryapp.data.repository.PromotionRepository
import com.example.fooddeliveryapp.ui.screens.home.HomeViewModel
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
class HomeViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private lateinit var foodRepository: FoodRepository
    private lateinit var promotionRepository: PromotionRepository
    private lateinit var viewModel: HomeViewModel

    private val testItems = listOf(
        FoodItem(
            id = "1", name = "Burger", description = "Tasty", price = 999,
            imageUrl = "", category = "Burgers", rating = 4.5f, ratingCount = 100,
            calories = 500, deliveryTime = "20 min", isFeatured = true
        ),
        FoodItem(
            id = "2", name = "Pizza", description = "Cheesy", price = 1299,
            imageUrl = "", category = "Pizza", rating = 4.8f, ratingCount = 200,
            calories = 800, deliveryTime = "25 min", isPopular = true
        )
    )

    @Before
    fun setup() {
        foodRepository = mockk(relaxed = true)
        promotionRepository = mockk(relaxed = true)
        every { foodRepository.getFeaturedItems() } returns flowOf(testItems.filter { it.isFeatured })
        every { foodRepository.getPopularItems() } returns flowOf(testItems.filter { it.isPopular })
        every { promotionRepository.getActivePromotions() } returns flowOf(emptyList())
    }

    @Test
    fun init_loadsData() = runTest {
        viewModel = HomeViewModel(foodRepository, promotionRepository)
        val state = viewModel.uiState.value
        assertEquals(1, state.featuredItems.size)
        assertEquals("Burger", state.featuredItems[0].name)
        assertEquals(1, state.popularItems.size)
        assertEquals("Pizza", state.popularItems[0].name)
    }

    @Test
    fun init_loadsCategoriesImmediately() = runTest {
        viewModel = HomeViewModel(foodRepository, promotionRepository)
        assertTrue(viewModel.uiState.value.categories.isNotEmpty())
    }

    @Test
    fun refresh_reloadsData() = runTest {
        viewModel = HomeViewModel(foodRepository, promotionRepository)
        val newItems = listOf(
            FoodItem(
                id = "3", name = "Sushi", description = "Fresh", price = 1599,
                imageUrl = "", category = "Japanese", rating = 4.9f, ratingCount = 50,
                calories = 400, deliveryTime = "30 min", isFeatured = true
            )
        )
        every { foodRepository.getFeaturedItems() } returns flowOf(newItems)
        viewModel.refresh()
        assertEquals("Sushi", viewModel.uiState.value.featuredItems[0].name)
    }

    @Test
    fun loadingState_setToFalseAfterLoad() = runTest {
        viewModel = HomeViewModel(foodRepository, promotionRepository)
        assertFalse(viewModel.uiState.value.isLoading)
    }
}
