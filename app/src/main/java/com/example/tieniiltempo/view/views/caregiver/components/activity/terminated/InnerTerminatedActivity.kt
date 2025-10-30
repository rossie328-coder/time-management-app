package com.example.tieniiltempo.view.views.caregiver.components.activity.terminated

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.view.views.caregiver.components.activity.terminated.subActivities.TerminatedSubActivityList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InnerTerminatedActivity(
    navDeepController: NavController,
    navController: NavController,
    activity: Map<String, String>,
    subActivities: Map<String, List<Map<String, String>>>
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.primary)
            .verticalScroll(rememberScrollState())
            .border(width = 4.dp ,color = MaterialTheme.colorScheme.secondary, shape = MaterialTheme.shapes.medium)

    ) {
        MediumTopAppBar(
            title = { Text("Options") },
            navigationIcon = {
                IconButton( onClick = { navController.navigate("activitySurface")} ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_media_previous),
                        contentDescription = "Back button"
                    )
                }
            }
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                "Title: ",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text(
                text = activity["title"].toString()
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                "Description: ",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = activity["title"].toString()
            )
        }
        Spacer( modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Sub-activities",
                style = MaterialTheme.typography.titleMedium
            )
        }
        Spacer( modifier = Modifier.height(8.dp))
        TerminatedSubActivityList(navDeepController, activity["id"].toString(), subActivities[activity["id"].toString()])
    }
}