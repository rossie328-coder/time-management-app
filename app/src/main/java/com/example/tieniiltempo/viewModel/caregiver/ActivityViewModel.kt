package com.example.tieniiltempo.viewModel.caregiver

import android.util.Log
import android.webkit.ConsoleMessage
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tieniiltempo.model.repository.ActivityRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ActivityViewModel: ViewModel() {
    val repo = ActivityRepository()
    val auth = FirebaseAuth.getInstance()

    private val activities = MutableStateFlow<List<Map<String, String>>>(emptyList())
    private val subActivities = MutableStateFlow<Map<String, List<Map<String, String>>>>(emptyMap())

    init {
        viewModelScope.launch {
            repo.getCaregiverOngoingActivities(auth.currentUser?.email.toString()).collect { list ->
                activities.value = list
            }

        }

        viewModelScope.launch {
            repo.getCaregiverSubActivities(auth.currentUser?.email.toString()).collect { map ->
                subActivities.value = map
            }
        }
    }

    val newActivities = activities.asStateFlow()
    val newSubActivities = subActivities.asStateFlow()



    fun createActivity(activityMap: Map<String, String>, subActivityList: List<Map<String, String>>) {
        if(activityMap.isNotEmpty() && subActivityList.isNotEmpty())  {
            repo.createActivity(activityMap, subActivityList)
        }
    }

    fun deleteActivity(id: String) {
        repo.deleteActivity(id)
    }

    fun deleteSubActivity(id: String, subTitle: String) {
        repo.deleteSubActivity(id, subTitle)
    }

    fun updateActivity(map: Map<String, String>) {
        Log.d("---------MAP----------", map.toString())
        repo.updateActivity(map)
    }

}