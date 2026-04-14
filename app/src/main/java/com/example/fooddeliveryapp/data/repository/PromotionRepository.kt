package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.local.PromotionData
import com.example.fooddeliveryapp.data.model.Promotion
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class PromotionRepository {

    fun getActivePromotions(): Flow<List<Promotion>> = flow {
        ApiSimulator.simulateDelay()
        emit(PromotionData.promotions.filter { it.validUntil > System.currentTimeMillis() })
    }

    fun validateCoupon(code: String, cartTotal: Int): Flow<Promotion?> = flow {
        ApiSimulator.simulateDelay()
        val promo = PromotionData.promotions.find {
            it.code.equals(code, ignoreCase = true) &&
                    it.validUntil > System.currentTimeMillis() &&
                    cartTotal >= it.minOrder
        }
        emit(promo)
    }

    fun getUserCoupons(): Flow<List<Promotion>> = flow {
        ApiSimulator.simulateDelay()
        emit(PromotionData.promotions.filter { it.validUntil > System.currentTimeMillis() })
    }
}
