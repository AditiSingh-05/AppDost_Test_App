package com.example.fooddeliveryapp.repository

import com.example.fooddeliveryapp.data.repository.FoodRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FoodRepositoryTest {

    private lateinit var repository: FoodRepository

    @Before
    fun setup() {
        repository = FoodRepository()
    }

    @Test
    fun getAllItems_returnsNonEmptyList() = runTest {
        val items = repository.getAllItems().first()
        assertTrue(items.isNotEmpty())
    }

    @Test
    fun getItemById_withValidId_returnsItem() = runTest {
        val allItems = repository.getAllItems().first()
        val firstId = allItems.first().id
        val item = repository.getItemById(firstId).first()
        assertNotNull(item)
        assertEquals(firstId, item!!.id)
    }

    @Test
    fun getItemById_withInvalidId_returnsNull() = runTest {
        val item = repository.getItemById("nonexistent").first()
        assertNull(item)
    }

    @Test
    fun getItemsByCategory_returnsFilteredItems() = runTest {
        val allItems = repository.getAllItems().first()
        val category = allItems.first().category
        val filtered = repository.getItemsByCategory(category).first()
        assertTrue(filtered.isNotEmpty())
        assertTrue(filtered.all { it.category.equals(category, ignoreCase = true) })
    }

    @Test
    fun searchItems_findsMatchingItems() = runTest {
        val allItems = repository.getAllItems().first()
        val searchTerm = allItems.first().name.split(" ").first()
        val results = repository.searchItems(searchTerm).first()
        assertTrue(results.isNotEmpty())
    }

    @Test
    fun searchItems_withNoMatch_returnsEmpty() = runTest {
        val results = repository.searchItems("xyznonexistent123").first()
        assertTrue(results.isEmpty())
    }

    @Test
    fun getFilteredItems_withPriceSort_returnsSorted() = runTest {
        val (items, _) = repository.getFilteredItems(sortBy = "price_low").first()
        for (i in 0 until items.size - 1) {
            assertTrue(items[i].price <= items[i + 1].price)
        }
    }

    @Test
    fun getFilteredItems_withRatingFilter_returnsAboveThreshold() = runTest {
        val (items, _) = repository.getFilteredItems(minRating = 4.5f).first()
        assertTrue(items.all { it.rating >= 4.5f })
    }

    @Test
    fun getFilteredItems_withPagination_limitsResults() = runTest {
        val (items, total) = repository.getFilteredItems(page = 0, pageSize = 2).first()
        assertTrue(items.size <= 2)
        assertTrue(total >= items.size)
    }

    @Test
    fun getFeaturedItems_returnsFeaturedOnly() = runTest {
        val items = repository.getFeaturedItems().first()
        assertTrue(items.all { it.isFeatured })
    }

    @Test
    fun getPopularItems_returnsPopularOnly() = runTest {
        val items = repository.getPopularItems().first()
        assertTrue(items.all { it.isPopular })
    }
}
