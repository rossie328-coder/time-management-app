package com.example.tieniiltempo.view.views.caregiver

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.view.views.caregiver.components.activity.onCreation.ActivityCreation
import com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.OngoingActivityList
import com.example.tieniiltempo.view.views.caregiver.components.activity.terminated.TerminatedActivityList

@Composable
fun CaregiverActivity(
    navController: NavController,
    activityList: List<Map<String, String>>,
    subActivityMap: Map<String, List<Map<String, String>>>,
    comments: List<Map<String, String>>
) {
    var ongoing by remember { mutableStateOf(true)}
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Activities",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.size(30.dp))
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Create a new activity",
                style = MaterialTheme.typography.titleMedium
            )
            ActivityCreation(navController)
        }
        Spacer(modifier = Modifier.size(8.dp))
        HorizontalDivider( color = MaterialTheme.colorScheme.onSurface)
        Spacer(modifier = Modifier.size(8.dp))
        Column(
            modifier = Modifier
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = { ongoing = !ongoing },
                    enabled = !ongoing,
                ) {
                    Text("Ongoing activities")
                }
                Button(
                    onClick = { ongoing = !ongoing },
                    enabled = ongoing
                ) {
                    Text("Terminated activities")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                if(ongoing) "Ongoing activities" else "Terminated activities",
                style = MaterialTheme.typography.titleSmall
            )
            if(ongoing) {
                OngoingActivityList(activityList, subActivityMap, comments)

            } else {
                TerminatedActivityList(activityList, subActivityMap)
            }

        }
    }
}
