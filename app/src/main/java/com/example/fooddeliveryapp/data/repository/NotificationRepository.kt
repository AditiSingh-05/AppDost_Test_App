package com.example.fooddeliveryapp.data.repository

import com.example.fooddeliveryapp.data.local.NotificationData
import com.example.fooddeliveryapp.data.model.Notification
import com.example.fooddeliveryapp.util.ApiSimulator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow

class NotificationRepository {

    private val notificationsState = MutableStateFlow(NotificationData.notifications.toMutableList())

    fun getNotifications(): Flow<List<Notification>> = flow {
        ApiSimulator.simulateDelay()
        emit(notificationsState.value.sortedByDescending { it.timestamp })
    }

    fun markAsRead(id: String): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        val index = notificationsState.value.indexOfFirst { it.id == id }
        if (index >= 0) {
            val updated = notificationsState.value.toMutableList()
            updated[index] = updated[index].copy(isRead = true)
            notificationsState.value = updated
            emit(true)
        } else {
            emit(false)
        }
    }

    fun markAllAsRead(): Flow<Boolean> = flow {
        ApiSimulator.simulateDelay()
        notificationsState.value = notificationsState.value.map { it.copy(isRead = true) }.toMutableList()
        emit(true)
    }

    fun getUnreadCount(): Flow<Int> = flow {
        ApiSimulator.simulateDelay()
        emit(notificationsState.value.count { !it.isRead })
    }
}
