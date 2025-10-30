package com.example.tieniiltempo.view.views.caregiver.components.activity.terminated

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.InnerOngoingActivity
import com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.subActivities.InnerSubActivity
import com.example.tieniiltempo.view.views.caregiver.components.activity.terminated.subActivities.InnerTerminatedSubActivity

@Composable
fun InnerTerminatedActivityNavigation(
    navController: NavController,
    activity: Map<String, String>,
    subActivities: Map<String, List<Map<String, String>>>
) {

    val navDeepController = rememberNavController()

    NavHost(navController = navDeepController, startDestination = "mainDestination") {
        composable("mainDestination") {
            InnerTerminatedActivity(navDeepController, navController, activity, subActivities)
        }

        composable("subActivity/{id}/{subTitle}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id").toString()
            val subTitle = backStackEntry.arguments?.getString("subTitle").toString()
            val subActivity = subActivities[id]?.find { it["subTitle"] == subTitle}
            InnerTerminatedSubActivity(navDeepController,subActivity)
        }
    }

}