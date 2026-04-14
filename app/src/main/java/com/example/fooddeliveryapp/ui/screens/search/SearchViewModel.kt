package com.example.fooddeliveryapp.ui.screens.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.local.CategoryData
import com.example.fooddeliveryapp.data.model.Category
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.repository.FoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SearchUiState(
    val query: String = "",
    val selectedCategory: String? = null,
    val items: List<FoodItem> = emptyList(),
    val totalCount: Int = 0,
    val categories: List<Category> = CategoryData.categories,
    val isLoading: Boolean = false,
    val error: String? = null,
    val page: Int = 0,
    val hasMore: Boolean = false,
    val sortBy: String = "relevance",
    val minRating: Float? = null,
    val maxPrice: Int? = null,
    val dietary: List<String> = emptyList(),
    val recentSearches: List<String> = listOf("Pizza", "Burger", "Sushi", "Coffee")
)

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val foodRepository: FoodRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        val categoryArg = savedStateHandle.get<String>("type")
        if (!categoryArg.isNullOrBlank()) {
            _uiState.update { it.copy(selectedCategory = categoryArg) }
        }
        search()
    }

    fun onQueryChanged(query: String) {
        _uiState.update { it.copy(query = query) }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)
            search(reset = true)
        }
    }

    fun onCategorySelected(category: String?) {
        _uiState.update { it.copy(selectedCategory = if (it.selectedCategory == category) null else category) }
        search(reset = true)
    }

    fun onSortChanged(sortBy: String) {
        _uiState.update { it.copy(sortBy = sortBy) }
        search(reset = true)
    }

    fun onMinRatingChanged(rating: Float?) {
        _uiState.update { it.copy(minRating = rating) }
        search(reset = true)
    }

    fun onMaxPriceChanged(price: Int?) {
        _uiState.update { it.copy(maxPrice = price) }
        search(reset = true)
    }

    fun toggleDietary(dietary: String) {
        _uiState.update {
            val current = it.dietary.toMutableList()
            if (current.contains(dietary)) current.remove(dietary) else current.add(dietary)
            it.copy(dietary = current)
        }
        search(reset = true)
    }

    fun loadMore() {
        if (_uiState.value.hasMore && !_uiState.value.isLoading) {
            _uiState.update { it.copy(page = it.page + 1) }
            search(reset = false)
        }
    }

    fun clearFilters() {
        _uiState.update { it.copy(selectedCategory = null, minRating = null, maxPrice = null, dietary = emptyList(), sortBy = "relevance") }
        search(reset = true)
    }

    private fun search(reset: Boolean = false) {
        val state = _uiState.value
        val page = if (reset) 0 else state.page
        if (reset) {
            _uiState.update { it.copy(page = 0) }
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            foodRepository.getFilteredItems(
                query = state.query,
                category = state.selectedCategory,
                minRating = state.minRating,
                maxPrice = state.maxPrice,
                dietary = state.dietary,
                sortBy = state.sortBy,
                page = page,
                pageSize = 20
            )
                .catch { e -> _uiState.update { it.copy(error = e.message, isLoading = false) } }
                .collect { (items, total) ->
                    _uiState.update {
                        it.copy(
                            items = if (reset) items else it.items + items,
                            totalCount = total,
                            isLoading = false,
                            hasMore = (if (reset) items.size else it.items.size + items.size) < total
                        )
                    }
                }
        }
    }
}
