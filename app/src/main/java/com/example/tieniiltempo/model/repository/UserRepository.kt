package com.example.tieniiltempo.model.repository

import android.content.ContentValues.TAG
import android.util.Log
import androidx.core.os.registerForAllProfilingResults
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore;
import kotlinx.coroutines.tasks.await

class UserRepository(private var auth: FirebaseAuth?){

    // getting the DB instance
    val db = FirebaseFirestore.getInstance()

    // store user email in a collection named 'users'
    fun insertUser(email: String, role: String) {
        if(!email.isEmpty()) {
            val entry: HashMap<String, String>

            if(role == "user") {
                entry = hashMapOf(
                    "email" to email,
                    "role" to role,
                    "caregiver" to ""
                )
            } else {
                entry = hashMapOf(
                    "email" to email,
                    "role" to role
                )
            }


            db.collection("users")
                .add(entry)
                .addOnSuccessListener { result ->
                    Log.d(TAG, "Operazione completata")
                }
                .addOnFailureListener { email ->
                    Log.w(TAG, "Errore durante l'operazione")
                }
        }
    }

    suspend fun checkRole(email: String) : String {
        var role = ""

        if(!email.isEmpty()) {
            try {
                val documents = db.collection("users").whereEqualTo("email", email).get().await()
                role = documents.documents[0].getString("role").toString()

            } catch(e: Exception) {
                Log.e(TAG, "Exception")
            }
        }
        return role
    }

    fun getAvailableUsers(): List<String?> {
        var list = mutableListOf<String?>()

        db.collection("users")
            .whereEqualTo("role", "user")
            .whereEqualTo("caregiver", "")
            .get()
            .addOnSuccessListener { result ->
                if(result != null) {
                    for(row in result) {
                        list.add(row.getString("email"))
                    }
                }
            }

        return list
    }

    fun addFollowedUser(user: String) {
        db.collection("users")
            .whereEqualTo("email", user)
            .limit(1)
            .get()
            .addOnSuccessListener { result ->
                if(result != null) {
                    db.collection("users").document(result.documents.first().id)
                        .update("caregiver", auth?.currentUser?.email.toString())
                }
            }
    }


    // List of users followed by a specified caregiver
    fun getFollowedUsers(): List<String?> {
        var list = mutableListOf<String?>()

        db.collection("users")
            .whereEqualTo("caregiver", auth?.currentUser?.email.toString())
            .get()
            .addOnSuccessListener { result ->
                if(result != null) {
                    result.forEach { row ->
                        /*
                        val usersString = row.getString("users") ?: ""
                        usersString.split(" ")
                            .filter { it.isNotBlank() }
                            .forEach { list.add(it) }

                         */
                        list.add(row.getString("email"))
                    }
                }
            }

        return list
    }

}

