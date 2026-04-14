package com.example.fooddeliveryapp.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.local.CategoryData
import com.example.fooddeliveryapp.data.model.Category
import com.example.fooddeliveryapp.data.model.FoodItem
import com.example.fooddeliveryapp.data.model.Promotion
import com.example.fooddeliveryapp.data.repository.FoodRepository
import com.example.fooddeliveryapp.data.repository.PromotionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val categories: List<Category> = emptyList(),
    val featuredItems: List<FoodItem> = emptyList(),
    val popularItems: List<FoodItem> = emptyList(),
    val promotions: List<Promotion> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val foodRepository: FoodRepository,
    private val promotionRepository: PromotionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            _uiState.update { it.copy(categories = CategoryData.categories) }

            launch {
                foodRepository.getFeaturedItems()
                    .catch { e -> _uiState.update { it.copy(error = e.message) } }
                    .collect { items -> _uiState.update { it.copy(featuredItems = items) } }
            }

            launch {
                foodRepository.getPopularItems()
                    .catch { e -> _uiState.update { it.copy(error = e.message) } }
                    .collect { items -> _uiState.update { it.copy(popularItems = items) } }
            }

            launch {
                promotionRepository.getActivePromotions()
                    .catch { e -> _uiState.update { it.copy(error = e.message) } }
                    .collect { promos ->
                        _uiState.update { it.copy(promotions = promos, isLoading = false) }
                    }
            }
        }
    }

    fun refresh() {
        loadHomeData()
    }
}
