package com.example.safebot

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import androidx.core.app.NotificationCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MyNotificationListener : NotificationListenerService() {

    private val TAG = "NotificationListener"

    private val ignoredPackages = setOf(
        "com.example.safebot",
        "com.android.systemui",
        "com.google.android.apps.wellbeing"
    )

    private lateinit var suicideModel: SuicideDetectionModel
    private val alertThreshold = 0.5f  // Raw tensor > 0.5 → suicidal

    override fun onCreate() {
        super.onCreate()
        suicideModel = SuicideDetectionModel(this)
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val packageName = sbn.packageName
        if (packageName in ignoredPackages) return

        val rawText = sbn.notification.extras.get(Notification.EXTRA_TEXT)
        val text = when (rawText) {
            is CharSequence -> rawText.toString()
            is String -> rawText
            else -> null
        } ?: return

        Log.d(TAG, "Processing message from $packageName - Text: $text")

        CoroutineScope(Dispatchers.Default).launch {
            val (rawValue, classification) = try {
                suicideModel.predict(text)
            } catch (e: Exception) {
                Log.e(TAG, "Error predicting text", e)
                Pair(0f, "Error")
            }

            Log.d(TAG, "Prediction result: Raw value: $rawValue | Classification: $classification")

            if (classification == "Suicidal" && rawValue >= alertThreshold) {
                withContext(Dispatchers.Main) {
                    sendSuicideAlertNotification()
                }
            }
        }
    }

    private fun sendSuicideAlertNotification() {
        val channelId = "suicide_alert_channel"
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Suicide Alert",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for potentially suicidal messages"
            }
            manager.createNotificationChannel(channel)
        }

        // ✅ Intent to open the web link
        val url = "https://safebot-chat.onrender.com/chat?user=test"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Hey, are you okay?")
            .setContentText("It seems you might be feeling down. Tap to chat with Supportly ❤️")
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        manager.notify(System.currentTimeMillis().toInt(), notification)
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        Log.d(TAG, "Notification removed - ${sbn.packageName}")
    }
}
