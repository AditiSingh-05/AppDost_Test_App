package com.example.fooddeliveryapp.ui.screens.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fooddeliveryapp.data.model.PointsHistoryItem
import com.example.fooddeliveryapp.data.model.Reward
import com.example.fooddeliveryapp.data.model.RewardTier
import com.example.fooddeliveryapp.data.repository.RewardsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RewardsUiState(
    val pointsBalance: Int = 0,
    val tiers: List<RewardTier> = emptyList(),
    val currentTierIndex: Int = 0,
    val rewards: List<Reward> = emptyList(),
    val allRewards: List<Reward> = emptyList(),
    val pointsHistory: List<PointsHistoryItem> = emptyList(),
    val isLoading: Boolean = true,
    val showHistory: Boolean = false,
    val redeemingId: String? = null,
    val snackbarMessage: String? = null,
    val pointsToNextTier: Int = 0,
    val nextTierName: String = ""
)

sealed interface RewardsEvent {
    data class RedeemReward(val id: String) : RewardsEvent
    object ToggleHistory : RewardsEvent
    object DismissSnackbar : RewardsEvent
}

@HiltViewModel
class RewardsViewModel @Inject constructor(
    private val rewardsRepository: RewardsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RewardsUiState())
    val uiState: StateFlow<RewardsUiState> = _uiState.asStateFlow()

    init {
        loadRewards()
    }

    private fun loadRewards() {
        viewModelScope.launch {
            val balance = rewardsRepository.getPointsBalance().first()
            val tiers = rewardsRepository.getRewardsTier().first()
            val rewards = rewardsRepository.getRedeemableRewards().first()
            val history = rewardsRepository.getPointsHistory().first()

            val currentTierIndex = tiers.indexOfLast { balance >= it.pointsRequired }.coerceAtLeast(0)
            val nextTierIndex = (currentTierIndex + 1).coerceAtMost(tiers.size - 1)
            val nextTier = tiers[nextTierIndex]
            val pointsToNext = if (currentTierIndex < tiers.size - 1) nextTier.pointsRequired - balance else 0

            _uiState.update {
                it.copy(
                    pointsBalance = balance,
                    tiers = tiers,
                    currentTierIndex = currentTierIndex,
                    rewards = rewards,
                    allRewards = com.example.fooddeliveryapp.data.local.RewardsData.rewards,
                    pointsHistory = history,
                    isLoading = false,
                    pointsToNextTier = pointsToNext.coerceAtLeast(0),
                    nextTierName = if (currentTierIndex < tiers.size - 1) nextTier.name else ""
                )
            }
        }
    }

    fun onEvent(event: RewardsEvent) {
        when (event) {
            is RewardsEvent.RedeemReward -> redeemReward(event.id)
            is RewardsEvent.ToggleHistory -> _uiState.update { it.copy(showHistory = !it.showHistory) }
            is RewardsEvent.DismissSnackbar -> _uiState.update { it.copy(snackbarMessage = null) }
        }
    }

    private fun redeemReward(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(redeemingId = id) }
            val success = rewardsRepository.redeemReward(id).first()
            if (success) {
                val newBalance = rewardsRepository.getPointsBalance().first()
                val history = rewardsRepository.getPointsHistory().first()
                val tiers = _uiState.value.tiers
                val currentTierIndex = tiers.indexOfLast { newBalance >= it.pointsRequired }.coerceAtLeast(0)
                val nextTierIndex = (currentTierIndex + 1).coerceAtMost(tiers.size - 1)
                val pointsToNext = if (currentTierIndex < tiers.size - 1) tiers[nextTierIndex].pointsRequired - newBalance else 0

                _uiState.update {
                    it.copy(
                        pointsBalance = newBalance,
                        currentTierIndex = currentTierIndex,
                        pointsHistory = history,
                        redeemingId = null,
                        snackbarMessage = "Reward redeemed successfully!",
                        pointsToNextTier = pointsToNext.coerceAtLeast(0),
                        nextTierName = if (currentTierIndex < tiers.size - 1) tiers[nextTierIndex].name else ""
                    )
                }
            } else {
                _uiState.update {
                    it.copy(redeemingId = null, snackbarMessage = "Not enough points to redeem this reward")
                }
            }
        }
    }
}
