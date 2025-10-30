package com.example.tieniiltempo.model.repository

import android.content.ContentValues.TAG
import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class ActivityRepository {

    val auth = FirebaseAuth.getInstance()

    fun createActivity(activityMap: Map<String, String>, subActivityList: List<Map<String, String>>) {
        val db = FirebaseFirestore.getInstance()
        val timestamp = FieldValue.serverTimestamp()
        val otherData = mapOf(
            "caregiver"  to auth.currentUser?.email.toString(),
            "timestamp" to timestamp,
            "state" to "true" // true: ongoing activity, false: terminated
        )
        val entry = activityMap + otherData
        db.collection("activities")
            .add(entry)
            .addOnSuccessListener { documentReference ->
                subActivityList.forEach { map ->
                    val state = mapOf(
                        "state" to "true",
                        "timestamp" to timestamp
                    )
                    val completeMap = state + map
                    documentReference.collection("subActivities").add(completeMap)
                }
            }
            .addOnFailureListener { result ->
                Log.w(TAG, "Error")
            }
    }

    fun getCaregiverOngoingActivities(email: String): Flow<List<Map<String, String>>> = callbackFlow {
        val list = mutableListOf<Map<String, String>>()

        val listener: ListenerRegistration = FirebaseFirestore.getInstance()
            .collection("activities")
            .whereEqualTo("caregiver", auth.currentUser?.email.toString())
            .orderBy("timestamp")

            .addSnapshotListener { snapshot,e ->
                if(e != null) {
                    Log.w(TAG, "Error during activities retrieval")
                }
                if(snapshot != null) {
                    snapshot.documents.forEach{ doc ->
                        val activityMap = mutableMapOf(
                            "title" to doc.getString("title").toString(),
                            "description" to doc.getString("description").toString(),
                            "user" to doc.getString("user").toString(),
                            "timestamp" to doc.getTimestamp("timestamp").toString(),
                            "state" to doc.get("state").toString(),
                            "id" to doc.reference.id.toString()
                        )
                        list.add(activityMap)
                    }
                    trySend(list)
                }

            }
        awaitClose { listener.remove() }
    }

    fun getCaregiverSubActivities(email: String): Flow<Map<String, List<Map<String, String>>>> = callbackFlow {
        val map = mutableMapOf<String, List<Map<String, String>>>()

        val listener: ListenerRegistration = FirebaseFirestore.getInstance()
            .collection("activities")
            .whereEqualTo("caregiver", auth.currentUser?.email.toString())
            .whereEqualTo("state", "true")
            .orderBy("timestamp")

            .addSnapshotListener { snapshot,e ->
                if(e != null) {
                    Log.w(TAG, "Error during caregiver activities retrieval")
                }
                if(snapshot != null) {
                    snapshot.documents.forEach{ activity ->
                        activity.reference
                            .collection("subActivities")
                            .addSnapshotListener { snap, e ->
                                if( e != null ) {
                                    Log.w(TAG, "Error during sub-activities retrieval")
                                }
                                if( snap != null ) {
                                        val list = snap.documents.map { subActivity ->
                                            mapOf(
                                                "subTitle" to subActivity.getString("subTitle").toString(),
                                                "subDescription" to subActivity.getString("subDescription").toString(),
                                                "state" to subActivity.getString("state").toString(),
                                                "timestamp" to subActivity.getTimestamp("timestamp").toString()
                                            )

                                        }

                                    map.put(activity.reference.id.toString(), list)
                                    trySend(map)
                                }
                            }

                    }

                }
            }
        awaitClose { listener.remove() }
    }

    fun getUserActivities(email: String): Flow<List<Map<String, String>>> = callbackFlow {
        val list = mutableListOf<Map<String, String>>()

        val listener: ListenerRegistration = FirebaseFirestore.getInstance()
            .collection("activities")
            .whereEqualTo("user", email)
            .orderBy("timestamp")

            .addSnapshotListener { snapshot,e ->
                if(e != null) {
                    Log.w(TAG, "Error during user activities retrieval")
                }
                if(snapshot != null) {
                    snapshot.documents.forEach{ doc ->
                        val activityMap = mutableMapOf(
                            "title" to doc.getString("title").toString(),
                            "description" to doc.getString("description").toString(),
                            "caregiver" to doc.getString("caregiver").toString(),
                            "timestamp" to doc.getTimestamp("timestamp").toString(),
                            "state" to doc.get("state").toString(),
                            "id" to doc.reference.id.toString()
                        )
                        list.add(activityMap)
                    }
                    trySend(list)
                }

            }
        awaitClose { listener.remove() }
    }

    fun getUserOngoingSubActivities(email: String): Flow<Map<String, List<Map<String, String>>>> = callbackFlow {
        val map = mutableMapOf<String, List<Map<String, String>>>()

        val listener: ListenerRegistration = FirebaseFirestore.getInstance()
            .collection("activities")
            .whereEqualTo("user", email)
            .whereEqualTo("state", "true")
            .orderBy("timestamp")

            .addSnapshotListener { snapshot,e ->
                if(e != null) {
                    Log.w(TAG, "Error during user sub-activities retrieval")
                }
                if(snapshot != null) {
                    snapshot.documents.forEach{ activity ->
                        activity.reference
                            .collection("subActivities")
                            .addSnapshotListener { snap, e ->
                                if( e != null ) {
                                    Log.w(TAG, "Error during sub-activities retrieval")
                                }
                                if( snap != null ) {
                                    val list = snap.documents.map { subActivity ->
                                        mapOf(
                                            "subTitle" to subActivity.getString("subTitle").toString(),
                                            "subDescription" to subActivity.getString("subDescription").toString(),
                                            "state" to subActivity.getString("state").toString(),
                                            "timestamp" to subActivity.getTimestamp("timestamp").toString()
                                        )

                                    }

                                    map.put(activity.reference.id.toString(), list)
                                    trySend(map)
                                }
                            }

                    }

                }
            }
        awaitClose { listener.remove() }
    }

    fun setCompletedActivity(id: String) {
        Log.d("DOCUMENT ID", id)
        val timestamp = FieldValue.serverTimestamp()
        val db = FirebaseFirestore.getInstance()

        val activity = db.collection("activities").document(id)
        val subActivities = activity.collection("subActivities")

        subActivities.get()
            .addOnSuccessListener { snapshot ->
                val allFalse = snapshot.documents.all { doc ->
                    doc.getString("state") == "false"
                }

                val state = if (allFalse) "false" else "true"

                if (state == "false") {
                    activity.update("state", "false")
                        .addOnSuccessListener {
                            Log.d("Activity state", "Concluded")
                        }
                        .addOnFailureListener {
                            Log.d("Activity state", "Ongoing")
                        }

                    activity.update("endTimestamp", timestamp)
                        .addOnSuccessListener {
                            Log.d("Timestamp updated", timestamp.toString())
                        }
                        .addOnFailureListener {
                            Log.w("Error updating timestamp", it)
                        }

                } else {
                    Log.d("state", "true")
                }
            }
            .addOnFailureListener { e ->
                Log.e("Firestore", "Errore nel recupero subActivities", e)
            }
    }


    fun setSubActivityCompleted(id: String, subTitle: String) {
        val timestamp = FieldValue.serverTimestamp()

        FirebaseFirestore.getInstance()
            .collection("activities")
            .document(id)
            .collection("subActivities")
            .whereEqualTo("subTitle", subTitle)
            .get()
            .addOnSuccessListener { result ->
                if(result != null) {

                   val subRef = result.documents[0].reference
                    subRef.update("state", "false")
                    subRef.update("endTimestamp", timestamp.toString())
                }
            }
            .addOnFailureListener {
                Log.w("Error during subActivity updating: ", "state not updated")
            }
    }

    fun deleteActivity(id: String) {
        FirebaseFirestore.getInstance()
            .collection("activities")
            .document(id)
            .delete()
            .addOnSuccessListener {
                Log.d("Elimination succeeded: ", "activity with id reference ${id}")
            }
            .addOnFailureListener {
                Log.w("Elimination failed: ", "activity with id reference ${id}")
            }
    }

    fun deleteSubActivity(id: String, subTitle: String) {
        FirebaseFirestore.getInstance()
            .collection("activities")
            .document(id)
            .collection("subActivities")
            .whereEqualTo("subTitle", subTitle)
            .get()
            .result.documents[0].reference.delete()
            .addOnSuccessListener {
                Log.d("Elimination succeeded: ", "sub-activityt with title ${subTitle} activity with id reference ${id}")
            }
            .addOnFailureListener {
                Log.w("Elimination failed: ", "sub-activityt with title ${subTitle} activity with id reference ${id}")
            }
    }

    fun sendComment(id: String, subTitle: String, text: String) {
        val entry = mapOf(
            "activityId" to id,
            "subTitle" to subTitle,
            "text" to text,
            "author" to auth.currentUser?.email.toString()
        )

        FirebaseFirestore.getInstance()
            .collection("comments")
            .add(entry)
            .addOnSuccessListener {
                Log.d("Success: ", "comment added")
            }
            .addOnFailureListener {
                Log.w("Error: ", "comment insertion failed")
            }
    }

    fun getComments(): Flow<List<Map<String, String>>> = callbackFlow {
        val listener = FirebaseFirestore.getInstance()
            .collection("comments")
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.w(TAG, "Error during comments retrieval")
                }

                if (snapshot != null) {
                    val list = snapshot.documents.mapNotNull { comment ->

                        val activityId = comment.getString("activityId")
                        val author = comment.getString("author")
                        val subTitle = comment.getString("subTitle")
                        val text = comment.getString("text")

                        if (author != null && text != null) {
                            mapOf(
                                "activityId" to activityId.toString(),
                                "author" to author,
                                "subTitle" to subTitle.toString(),
                                "text" to text
                            )
                        } else null
                    }

                    trySend(list).isSuccess
                }
            }

        awaitClose { listener.remove() }
    }

    fun updateActivity(map: Map<String, String>) {
        val entry: MutableMap<String, Any> = map.toMutableMap()
        entry.remove("id")

        FirebaseFirestore.getInstance()
            .collection("activities")
            .document(map["id"].toString())
            .update(entry)
            .addOnSuccessListener { result ->
                Log.d("Update", "Activity updated")
            }
            .addOnFailureListener {
                Log.w("Error: ", "activity updating failed")
            }
    }

}


