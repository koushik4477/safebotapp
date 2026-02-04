package com.example.safebot

data class Notif(
    val id: Int,
    val packageName: String,
    val title: String?,
    val text: String?,
    val time: Long,
    val isSuicidal: Boolean = false // NEW: indicates if this notification is flagged
)
