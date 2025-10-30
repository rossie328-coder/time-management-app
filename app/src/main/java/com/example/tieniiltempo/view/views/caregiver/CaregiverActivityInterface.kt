package com.example.tieniiltempo.view.views.caregiver

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tieniiltempo.view.views.caregiver.components.activity.onCreation.ActivityCreationInside
import kotlin.String

@Composable
fun ActivityNavigation(userList: List<String?>, activityList: List<Map<String, String>>, subActivityMap: Map<String, List<Map<String, String>>>, comments: List<Map<String, String>>) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "main") {
        composable("main") { CaregiverActivity(navController, activityList, subActivityMap, comments) }
        composable("activityCreationInside") { ActivityCreationInside(navController,userList) }

    }
}
