package com.example.tieniiltempo.viewModel.caregiver

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.tieniiltempo.model.repository.ChatRepository
import com.example.tieniiltempo.model.repository.UserRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class AddUserViewModel {

    val userRepo = UserRepository(FirebaseAuth.getInstance())
    val chatRepo = ChatRepository(FirebaseAuth.getInstance())

    fun getAvailableUsers(): List<String?> {
        return userRepo.getAvailableUsers()
    }

    fun addFollowedUser(user: String) {
        userRepo.addFollowedUser(user)
        chatRepo.createConversation(user)
    }

    // List of all users followed by the caregiver
    fun getFollowedUsers(): List<String?> {
        Log.d("-----------USERS----------", userRepo.getFollowedUsers().toString())
        return userRepo.getFollowedUsers()
    }
}