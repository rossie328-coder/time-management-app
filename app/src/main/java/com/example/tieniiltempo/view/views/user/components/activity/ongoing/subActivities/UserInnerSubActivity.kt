package com.example.tieniiltempo.view.views.user.components.activity.ongoing.subActivities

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.viewModel.user.UserActivityViewModel

@SuppressLint("ViewModelConstructorInComposable")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserInnerSubActivity(
    activityId: String,
    navDeepController: NavController,
    subActivity: Map<String, String>?,
    ) {
    val viewModel = UserActivityViewModel()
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
                    IconButton( onClick = { navDeepController.navigate("mainDestination")} ) {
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
                    text = "TITLE:",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = subActivity["subTitle"].toString()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Description:",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = subActivity["subDescription"].toString()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = Color.Black
                ),
                modifier = Modifier.background(color = MaterialTheme.colorScheme.tertiary),
                enabled = (subActivity["state"].toString() == "true"),
                onClick = { viewModel.setSubActivityCompleted(activityId, subActivity["subTitle"].toString()) }) {
                Text(
                    "Complete",
                    color = MaterialTheme.colorScheme.onSurface
                )

            }
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Comment section",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                IconButton(
                    onClick = { navDeepController.navigate("commentSection/${activityId}/${subActivity["subTitle"].toString()}")},
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_media_next),
                        contentDescription = "Comment button"
                    )
                }
            }
        }
    }
}