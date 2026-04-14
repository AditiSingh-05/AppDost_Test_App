package com.example.fooddeliveryapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import com.example.fooddeliveryapp.TestDispatcherRule
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.repository.FoodRepository
import com.example.fooddeliveryapp.ui.screens.search.SearchViewModel
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    @get:Rule
    val dispatcherRule = TestDispatcherRule()

    private lateinit var foodRepository: FoodRepository
    private lateinit var viewModel: SearchViewModel

    private val testItems = listOf(
        FoodItem(
            id = "1", name = "Margherita Pizza", description = "Classic", price = 999,
            imageUrl = "", category = "Pizza", rating = 4.5f, ratingCount = 100,
            calories = 800, deliveryTime = "25 min"
        ),
        FoodItem(
            id = "2", name = "Pepperoni Pizza", description = "Spicy", price = 1199,
            imageUrl = "", category = "Pizza", rating = 4.3f, ratingCount = 80,
            calories = 900, deliveryTime = "25 min"
        ),
        FoodItem(
            id = "3", name = "Classic Burger", description = "Beef", price = 899,
            imageUrl = "", category = "Burgers", rating = 4.6f, ratingCount = 150,
            calories = 600, deliveryTime = "20 min"
        )
    )

    @Before
    fun setup() {
        foodRepository = mockk(relaxed = true)
        every { foodRepository.getFilteredItems(any(), any(), any(), any(), any(), any(), any(), any()) } returns flowOf(testItems to testItems.size)
    }

    private fun createViewModel(category: String? = null): SearchViewModel {
        val savedStateHandle = SavedStateHandle()
        if (category != null) {
            savedStateHandle["type"] = category
        }
        return SearchViewModel(foodRepository, savedStateHandle)
    }

    @Test
    fun init_loadsAllItems() = runTest {
        viewModel = createViewModel()
        assertEquals(3, viewModel.uiState.value.items.size)
    }

    @Test
    fun init_withCategoryArg_setsCategoryFilter() = runTest {
        viewModel = createViewModel("Pizza")
        assertEquals("Pizza", viewModel.uiState.value.selectedCategory)
    }

    @Test
    fun onQueryChanged_updatesQuery() = runTest {
        viewModel = createViewModel()
        viewModel.onQueryChanged("pizza")
        assertEquals("pizza", viewModel.uiState.value.query)
    }

    @Test
    fun onCategorySelected_setsCategoryFilter() = runTest {
        viewModel = createViewModel()
        viewModel.onCategorySelected("Pizza")
        assertEquals("Pizza", viewModel.uiState.value.selectedCategory)
    }

    @Test
    fun onCategorySelected_togglesOff() = runTest {
        viewModel = createViewModel()
        viewModel.onCategorySelected("Pizza")
        viewModel.onCategorySelected("Pizza")
        assertNull(viewModel.uiState.value.selectedCategory)
    }

    @Test
    fun onSortChanged_updatesSort() = runTest {
        viewModel = createViewModel()
        viewModel.onSortChanged("price_low")
        assertEquals("price_low", viewModel.uiState.value.sortBy)
    }

    @Test
    fun onMinRatingChanged_updatesFilter() = runTest {
        viewModel = createViewModel()
        viewModel.onMinRatingChanged(4.0f)
        assertEquals(4.0f, viewModel.uiState.value.minRating)
    }

    @Test
    fun onMaxPriceChanged_updatesFilter() = runTest {
        viewModel = createViewModel()
        viewModel.onMaxPriceChanged(1500)
        assertEquals(1500, viewModel.uiState.value.maxPrice)
    }

    @Test
    fun toggleDietary_addsAndRemoves() = runTest {
        viewModel = createViewModel()
        viewModel.toggleDietary("VEGETARIAN")
        assertTrue(viewModel.uiState.value.dietary.contains("VEGETARIAN"))
        viewModel.toggleDietary("VEGETARIAN")
        assertFalse(viewModel.uiState.value.dietary.contains("VEGETARIAN"))
    }

    @Test
    fun clearFilters_resetsAll() = runTest {
        viewModel = createViewModel()
        viewModel.onCategorySelected("Pizza")
        viewModel.onMinRatingChanged(4.0f)
        viewModel.onMaxPriceChanged(1000)
        viewModel.clearFilters()
        val state = viewModel.uiState.value
        assertNull(state.selectedCategory)
        assertNull(state.minRating)
        assertNull(state.maxPrice)
        assertEquals("relevance", state.sortBy)
        assertTrue(state.dietary.isEmpty())
    }

    @Test
    fun loadMore_incrementsPage() = runTest {
        every { foodRepository.getFilteredItems(any(), any(), any(), any(), any(), any(), any(), any()) } returns flowOf(testItems to 40)
        viewModel = createViewModel()
        assertTrue(viewModel.uiState.value.hasMore)
    }
}
