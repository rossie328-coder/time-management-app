package com.example.tieniiltempo.model.repository

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.util.Log
import androidx.core.app.ActivityCompat
import com.example.tieniiltempo.notifications.NotificationHelper
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.FirebaseFirestore

class NotificationRepository(private val context: Context) {

    val notificationHelper = NotificationHelper(context)
    val db = FirebaseFirestore.getInstance()
    val auth = FirebaseAuth.getInstance()

    fun checkActivities() {
        db.collection("activities")
            .addSnapshotListener { snapshots, e ->
                if(e != null) {
                    Log.w("Firestore", "Error during activities retrieval")
                }

                snapshots?.documentChanges?.forEach { change ->
                    if(change.type == DocumentChange.Type.ADDED) {
                        if(change.document.getString("user").toString() == auth.currentUser?.email.toString()) {
                            if(ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                                == PackageManager.PERMISSION_GRANTED) {
                                notificationHelper.newActivityNotification()
                            }
                        }
                    }
                }
            }
    }

    fun checkCaregiverMessages() {
        db.collection("conversations")
            .whereEqualTo("caregiver", auth.currentUser?.email.toString())
            .addSnapshotListener { snapshots, e ->
                if(e != null) {
                    Log.w("Firestore", "Error during message retrieval")
                }

                if(snapshots != null) {
                    snapshots.documents.forEach { doc ->
                        doc.reference
                            .collection("messages")
                            .addSnapshotListener { snap, err ->
                                if(e != null) {
                                    Log.w("Firestore",  "Error during message retrieval")
                                }
                                snap?.documentChanges?.forEach { change ->
                                    if(change.type == DocumentChange.Type.ADDED) {
                                        if(change.document.getString("author") != auth.currentUser?.email.toString()) {
                                            if(ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                                                == PackageManager.PERMISSION_GRANTED) {
                                                notificationHelper.newMessageNotification(change.document.getString("author").toString())
                                            }

                                        }
                                    }
                                }
                            }
                    }
                }
            }
    }

    fun checkUserMessages() {
        db.collection("conversations")
            .whereEqualTo("user", auth.currentUser?.email.toString())
            .addSnapshotListener { snapshots, e ->
                if(e != null) {
                    Log.w("Firestore", "Error during message retrieval")
                }

                if(snapshots != null) {
                    snapshots.documents.forEach { doc ->
                        doc.reference
                            .collection("messages")
                            .addSnapshotListener { snap, err ->
                                if(e != null) {
                                    Log.w("Firestore",  "Error during message retrieval")
                                }
                                snap?.documentChanges?.forEach { change ->
                                    if(change.type == DocumentChange.Type.ADDED) {
                                        if(change.document.getString("author") != auth.currentUser?.email.toString()) {
                                            if(ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                                                == PackageManager.PERMISSION_GRANTED) {
                                                notificationHelper.newMessageNotification(change.document.getString("author").toString())
                                            }
                                        }
                                    }
                                }
                            }
                    }
                }
            }
    }
}