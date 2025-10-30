package com.example.tieniiltempo.viewModel.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tieniiltempo.model.repository.ActivityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CommonActivityViewModel: ViewModel() {

    val repo = ActivityRepository()
    private val comments = MutableStateFlow<List<Map<String, String>>>(emptyList())

    init {
        viewModelScope.launch {
            repo.getComments().collect { list ->
                comments.value = list
            }

        }
    }

    val newComments = comments.asStateFlow()

    fun sendComment(id: String, subTitle: String, text: String) {
        if(subTitle.isNotBlank() && text.isNotBlank()) {
            repo.sendComment(id, subTitle, text)
        }
    }
}