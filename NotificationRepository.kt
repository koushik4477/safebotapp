package com.example.safebot

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object NotificationRepository {

    private val _notifications = MutableStateFlow<List<Notif>>(emptyList())
    val notifications: StateFlow<List<Notif>> = _notifications.asStateFlow()

    /**
     * Post a new notification.
     * @param notif Notification object
     * @param isSuicidal True if detected as suicidal
     */
    fun postNotification(notif: Notif, isSuicidal: Boolean = false) {
        val updatedNotif = notif.copy(isSuicidal = isSuicidal)
        _notifications.update { current -> listOf(updatedNotif) + current } // newest first
    }
}
