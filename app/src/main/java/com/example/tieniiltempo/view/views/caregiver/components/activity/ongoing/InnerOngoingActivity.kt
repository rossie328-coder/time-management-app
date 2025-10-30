package com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing

import android.R
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.subActivities.SubActivityList
import com.example.tieniiltempo.viewModel.caregiver.ActivityViewModel

@SuppressLint("ViewModelConstructorInComposable")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InnerOngoingActivity(
    navDeepController: NavController,
    navController: NavController,
    activity: Map<String, String>,
    subActivities: Map<String, List<Map<String, String>>>
) {
    val viewModel = ActivityViewModel()
    var editable by remember { mutableStateOf(false) }
    val map =  remember {mutableMapOf<String, String>()}
    map.put("id", activity["id"].toString())

    var title by remember { mutableStateOf(activity["title"].toString()) }
    var description by remember { mutableStateOf(activity["description"].toString()) }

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
            },
            actions = {
                IconButton(
                    onClick = {
                        if (editable) viewModel.updateActivity(map)
                        editable = !editable
                              },
                    enabled = (activity["state"] == "true")
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_menu_edit),
                        contentDescription = "Edit button"
                    )
                }
                IconButton(
                    onClick = {
                        viewModel.deleteActivity(activity["id"].toString())
                        navController.navigate("activitySurface")
                              },
                    enabled = (activity["state"] == "true")
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_delete),
                        contentDescription = "Delete button"
                    )
                }
            }
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Title: ",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    map.put("title", title)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = editable,
                label = { Text("Title")},
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Description: ",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                    map.put("description", description)
                    },
                modifier = Modifier.fillMaxWidth(),
                enabled = editable,
                label = { Text("Description")},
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
        SubActivityList(navDeepController, activity["id"].toString(), subActivities[activity["id"].toString()])
    }
}