package com.example.fooddeliveryapp.util

import kotlinx.coroutines.delay

object ApiSimulator {
    private const val MIN_DELAY = 50L
    private const val MAX_DELAY = 300L

    suspend fun <T> simulateApiCall(block: () -> T): T {
        delay((MIN_DELAY..MAX_DELAY).random())
        return block()
    }

    suspend fun simulateDelay() {
        delay((MIN_DELAY..MAX_DELAY).random())
    }
}
