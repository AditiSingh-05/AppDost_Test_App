package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.local.ReviewData
import com.example.fooddeliveryapp.data.model.Review
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow

class ReviewRepository {

    private val reviewsState = MutableStateFlow(ReviewData.reviews.toMutableList())

    fun getReviewsForItem(itemId: String): Flow<List<Review>> = flow {
        ApiSimulator.simulateDelay()
        emit(reviewsState.value.filter { it.foodItemId == itemId }.sortedByDescending { it.date })
    }

    fun submitReview(review: Review): Flow<Review> = flow {
        ApiSimulator.simulateDelay()
        val newReview = review.copy(id = "rev_${System.currentTimeMillis()}")
        reviewsState.value = (listOf(newReview) + reviewsState.value).toMutableList()
        emit(newReview)
    }

    fun markHelpful(reviewId: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        val index = reviewsState.value.indexOfFirst { it.id == reviewId }
        if (index >= 0) {
            val updated = reviewsState.value.toMutableList()
            updated[index] = updated[index].copy(helpfulCount = updated[index].helpfulCount + 1)
            reviewsState.value = updated
            emit(true)
        } else {
            emit(false)
        }
    }
}
