package com.example.tieniiltempo.view.views.user.components.activity.ongoing

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.CaregiverOngoingActivity
import com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.InnerActivityNavigation

@Composable
fun OngoingUserActivityList(
    activityList: List<Map<String, String>>,
    subActivityMap: Map<String, List<Map<String, String>>>,
    comments: List<Map<String, String>>
) {

    val navInnerController = rememberNavController()
    NavHost(navController = navInnerController, startDestination = "mainActivity") {
        composable("mainActivity") {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .border(width = 4.dp ,color = MaterialTheme.colorScheme.primary, shape = MaterialTheme.shapes.medium),
            ) {
                itemsIndexed(activityList) { index, activity ->
                    UserOngoingActivity(navInnerController, activity, index)
                }
            }
        }
        composable("details/{activityId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("activityId")?.toInt()
            if(id != null) {
                UserInnerActivityNavigation(navInnerController, activityList[id], subActivityMap, comments)
            }
        }

    }
}