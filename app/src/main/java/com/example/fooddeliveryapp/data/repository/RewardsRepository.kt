package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.local.RewardsData
import com.example.fooddeliveryapp.data.model.PointsHistoryItem
import com.example.fooddeliveryapp.data.model.Reward
import com.example.fooddeliveryapp.data.model.RewardTier
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow

class RewardsRepository {

    private val pointsBalance = MutableStateFlow(RewardsData.pointsBalance)

    fun getRewardsTier(): Flow<List<RewardTier>> = flow {
        ApiSimulator.simulateDelay()
        emit(RewardsData.tiers)
    }

    fun getPointsBalance(): Flow<Int> = flow {
        ApiSimulator.simulateDelay()
        emit(pointsBalance.value)
    }

    fun getRedeemableRewards(): Flow<List<Reward>> = flow {
        ApiSimulator.simulateDelay()
        emit(RewardsData.rewards.filter { it.pointsCost <= pointsBalance.value })
    }

    fun redeemReward(id: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        val reward = RewardsData.rewards.find { it.id == id }
        if (reward != null && pointsBalance.value >= reward.pointsCost) {
            pointsBalance.value -= reward.pointsCost
            emit(true)
        } else {
            emit(false)
        }
    }

    fun getPointsHistory(): Flow<List<PointsHistoryItem>> = flow {
        ApiSimulator.simulateDelay()
        emit(RewardsData.pointsHistory.sortedByDescending { it.date })
    }
}
