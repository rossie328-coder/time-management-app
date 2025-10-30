package com.example.tieniiltempo.view.views.caregiver.components.activity.terminated.subActivities

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InnerTerminatedSubActivity(navDeepController: NavController, subActivity: Map<String, String>?) {

    if(subActivity != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .background(MaterialTheme.colorScheme.primary)
                .verticalScroll(rememberScrollState())
                .border(width = 4.dp ,color = MaterialTheme.colorScheme.secondary, shape = MaterialTheme.shapes.medium),

            ) {
            MediumTopAppBar(
                title = { Text("Options") },
                navigationIcon = {
                    IconButton(
                        onClick = { navDeepController.navigate("mainDestination")},
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_media_previous),
                            contentDescription = "Back button"
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row() {
                Text(
                    "TITLE: ",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = subActivity["title"].toString()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Column() {
                Text(
                    "DESCRIPTION: ",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = subActivity["title"].toString()
                )
            }

        }
    }
}