package com.example.tieniiltempo.model.repository

import android.content.ContentValues.TAG
import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore;
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class ChatRepository(private var auth: FirebaseAuth?) {
    val db = FirebaseFirestore.getInstance()

    fun getCaregiverMessages(email: String): Flow<List<Map<String, String?>>> = callbackFlow {
        val convListener = FirebaseFirestore.getInstance()
            .collection("conversations")
            .whereEqualTo("caregiver", email)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.w(TAG, "Error during conversations retrieval", e)
                }

                snapshot?.documents?.forEach { doc ->
                    val messagesRef = doc.reference.collection("messages").orderBy("timestamp")

                    messagesRef.addSnapshotListener { snap, e ->
                        if (e != null) {
                            Log.w(TAG, "Error listening to messages", e)
                        }

                        snap?.documents?.let { msgDocs ->
                            val list = msgDocs.map { message ->
                                val date = message.getTimestamp("timestamp")?.toDate()
                                    ?.toInstant()?.atZone(ZoneId.systemDefault())
                                val formatter = DateTimeFormatter.ofPattern("d MMMM yyyy, HH:mm")
                                val timestamp = date?.format(formatter)

                                mapOf(
                                    "text" to message.getString("text"),
                                    "timestamp" to timestamp,
                                    "author" to message.getString("author"),
                                    "user" to doc.getString("user")
                                )
                            }
                            trySend(list).isSuccess
                        }
                    }
                }
            }

        awaitClose { convListener.remove() }
    }

    fun insertCaregiverMessage(message: String, user: String?) {
        val entry = mapOf(
            "text" to message,
            "author" to auth?.currentUser?.email.toString(),
            "user" to user,
            "timestamp" to FieldValue.serverTimestamp()
        )

        Log.d("MESSAGE CREATION", user.toString())
        db.collection("conversations")
            .whereEqualTo("caregiver", auth?.currentUser?.email.toString())
            .whereEqualTo("user", user.toString())
            .get()
            .addOnSuccessListener { result ->
                if(result != null) {
                    result.documents.forEach { doc ->
                        doc.reference
                            .collection("messages")
                            .add(entry)
                            .addOnSuccessListener { result ->
                                Log.d(TAG, "Messages stored!")
                            }
                            .addOnFailureListener { email ->
                                Log.w(TAG, "Error during messages storage")
                            }
                    }
                }

            }
    }

    fun createConversation(user: String) {
        val entry = mapOf(
            "user" to user,
            "caregiver" to auth?.currentUser?.email.toString()
        )

        db.collection("conversations")
            .add(entry)
            .addOnSuccessListener { documentReference ->
                Log.d("Conversation created!", documentReference.toString())
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Error during conversation set up", e)
            }
    }

    suspend fun getCaregiverContacts(): List<String?> {

        return try {
            val result = db.collection("users")
                .whereEqualTo("role", "user")
                .whereEqualTo("caregiver", auth?.currentUser?.email.toString())
                .get()
                .await()

            result.documents.map{ it.getString("email")}.toList()
        } catch(e: Exception) {
            emptyList<String>()
        }

    }

    suspend fun getUserCaregiver(): String {
        return try {
            val result = db.collection("users")
                .whereEqualTo("email", auth?.currentUser?.email.toString())
                .get()
                .await()

            result.documents
                .get(0)
                .getString("caregiver").toString()
        } catch(e: Exception) {
            ""
        }

    }

    fun getUserMessages(email: String): Flow<List<Map<String, String?>>> = callbackFlow {
        val convListener = FirebaseFirestore.getInstance()
            .collection("conversations")
            .whereEqualTo("user", email)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.w(TAG, "Error during conversations retrieval", e)
                }

                snapshot?.documents?.forEach { doc ->
                    val messagesRef = doc.reference.collection("messages").orderBy("timestamp")

                    messagesRef.addSnapshotListener { snap, e ->
                        if (e != null) {
                            Log.w(TAG, "Error listening to messages", e)
                        }

                        snap?.documents?.let { msgDocs ->
                            val list = msgDocs.map { message ->
                                val date = message.getTimestamp("timestamp")?.toDate()
                                    ?.toInstant()?.atZone(ZoneId.systemDefault())
                                val formatter = DateTimeFormatter.ofPattern("d MMMM yyyy, HH:mm")
                                val timestamp = date?.format(formatter)

                                mapOf(
                                    "text" to message.getString("text"),
                                    "timestamp" to timestamp,
                                    "author" to message.getString("author"),
                                    "user" to doc.getString("user")
                                )
                            }
                            trySend(list).isSuccess
                        }
                    }
                }
            }

        awaitClose { convListener.remove() }
    }

    fun insertUserMessage(message: String, user: String?) {
        val entry = mapOf(
            "text" to message,
            "author" to auth?.currentUser?.email.toString(),
            "user" to user.toString(),
            "timestamp" to FieldValue.serverTimestamp()
        )

        Log.d("MESSAGE CREATION", user.toString())
        db.collection("conversations")
            .whereEqualTo("caregiver", user.toString())
            .whereEqualTo("user", auth?.currentUser?.email.toString())
            .get()
            .addOnSuccessListener { result ->
                if(result != null) {
                    result.documents.forEach { doc ->
                        doc.reference
                            .collection("messages")
                            .add(entry)
                            .addOnSuccessListener { result ->
                                Log.d(TAG, "Messages stored!")
                            }
                            .addOnFailureListener { email ->
                                Log.w(TAG, "Error during messages storage")
                            }
                    }
                }

            }
    }


}