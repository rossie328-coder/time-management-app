package com.example.tieniiltempo.viewModel.caregiver

import android.nfc.Tag
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tieniiltempo.model.repository.ChatRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel: ViewModel() {

    val chatRepo = ChatRepository(FirebaseAuth.getInstance())
    val auth = FirebaseAuth.getInstance()

    private val messages = MutableStateFlow<List<Map<String, String?>>>(emptyList())

    init {
        viewModelScope.launch {
            chatRepo.getCaregiverMessages(auth.currentUser?.email.toString()).collect { list ->
                messages.value = list
            }

        }

    }

    val newMessages = messages.asStateFlow()

    fun sendMessage(message: String, user: String?) {
        if(message.isNotBlank()) {
            chatRepo.insertCaregiverMessage(message, user)
        }
    }


        suspend fun getCaregiverContacts(): List<String?> {
            Log.w("----------CONTACTS-------------", chatRepo.getCaregiverContacts().toString())
            return chatRepo.getCaregiverContacts()
        }



}
