package com.example.tieniiltempo.notifications

import android.Manifest
import android.R
import android.app.Notification
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationManagerCompat

class NotificationHelper(private val context: android.content.Context) {

    val notificationManager: NotificationManagerCompat = NotificationManagerCompat.from(context)

    fun newActivityNotification() {
        val notification = Notification.Builder(context, "activity_channel")
            .setContentTitle("Activity")
            .setContentText("New activity available!")
            .setSmallIcon(R.drawable.ic_notification_overlay)
            .setChannelId("activity_channel")
            .build()
        if(ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
            == PackageManager.PERMISSION_GRANTED) {
            notificationManager.notify("activity_channel", 1, notification)
        }
    }

    fun newMessageNotification(author: String) {
        val notification = Notification.Builder(context, "activity_channel")
            .setContentTitle("New message")
            .setContentText("New message from ${author}!")
            .setSmallIcon(R.drawable.stat_notify_chat)
            .setChannelId("activity_channel")
            .build()
        if(ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
            == PackageManager.PERMISSION_GRANTED) {
            notificationManager.notify("chat_channel", 1, notification)
        }
    }



}