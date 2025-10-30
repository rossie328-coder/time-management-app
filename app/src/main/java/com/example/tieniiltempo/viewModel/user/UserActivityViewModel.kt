package com.example.tieniiltempo.viewModel.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tieniiltempo.model.repository.ActivityRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserActivityViewModel: ViewModel() {
    val repo = ActivityRepository()
    val auth = FirebaseAuth.getInstance()

    private val userActivities = MutableStateFlow<List<Map<String, String>>>(emptyList())
    private val userSubActivities = MutableStateFlow<Map<String, List<Map<String, String>>>>(emptyMap())

    init {
        viewModelScope.launch {
            repo.getUserActivities(auth.currentUser?.email.toString()).collect { list ->
                userActivities.value = list
            }

        }

        viewModelScope.launch {
            repo.getUserOngoingSubActivities(auth.currentUser?.email.toString()).collect { map ->
                userSubActivities.value = map
            }
        }
    }

    val newActivities = userActivities.asStateFlow()
    val newSubActivities = userSubActivities.asStateFlow()

    fun setActivityCompleted(id: String) {
        repo.setCompletedActivity(id)
    }

    fun setSubActivityCompleted(id: String, subTitle: String) {
        if(subTitle.isNotBlank()) {
            repo.setSubActivityCompleted(id, subTitle)
        }
    }

}