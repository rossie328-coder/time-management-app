package com.example.tieniiltempo.viewModel.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tieniiltempo.model.repository.ChatRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserChatViewModel: ViewModel() {

    val repo = ChatRepository(FirebaseAuth.getInstance())
    val auth = FirebaseAuth.getInstance()

    private val messages = MutableStateFlow<List<Map<String, String?>>>(emptyList())

    init {
        viewModelScope.launch {
            repo.getUserMessages(auth.currentUser?.email.toString()).collect { list ->
                messages.value = list
            }

        }

    }

    val newMessages = messages.asStateFlow()

    suspend fun getCaregiver(): String {
        return repo.getUserCaregiver()
    }

    fun sendMessage(message: String, user: String?) {
        if(message.isNotBlank()) {
            repo.insertUserMessage(message, user)
        }
    }


}