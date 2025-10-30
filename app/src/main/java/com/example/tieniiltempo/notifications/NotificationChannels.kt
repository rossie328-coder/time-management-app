package com.example.tieniiltempo.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.content.ContextCompat.getSystemService

class NotificationChannels {

    fun createNotificationChannels(context: Context) {
        val notificationManager = context.getSystemService(NotificationManager::class.java) as NotificationManager

        val chatChannel = NotificationChannel(
            "chat_channel",
            "chat advise",
            NotificationManager.IMPORTANCE_HIGH
        )

        chatChannel.description = "Chat notifications"

        val activityChannel = NotificationChannel(
            "activity_channel",
            "start activity advise",
            NotificationManager.IMPORTANCE_HIGH
        )

        activityChannel.description = "Activity notifications"

        notificationManager.createNotificationChannel(activityChannel)
        notificationManager.createNotificationChannel(chatChannel)
    }

}