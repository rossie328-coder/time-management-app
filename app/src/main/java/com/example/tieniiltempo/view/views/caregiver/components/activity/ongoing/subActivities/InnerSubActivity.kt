package com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.subActivities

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
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.viewModel.caregiver.ActivityViewModel
import com.example.tieniiltempo.viewModel.common.CommonActivityViewModel

@SuppressLint("ViewModelConstructorInComposable")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InnerSubActivity(id: String, navDeepController: NavController, subActivity: Map<String, String>?, comments: List<Map<String, String>>) {

    val viewModel = ActivityViewModel()
    val commonViewModel = CommonActivityViewModel()
    var editable by remember { mutableStateOf(false) }

    var subTitle by remember { mutableStateOf(subActivity?.get("subTitle").toString()) }
    var subDescription by remember { mutableStateOf(subActivity?.get("subDescription").toString()) }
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
                },
                actions = {
                    IconButton(
                        onClick = { editable = !editable},
                        enabled = (subActivity["state"] == "true")
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_menu_edit),
                            contentDescription = "Edit button"
                        )
                    }
                    IconButton(
                        onClick = { viewModel.deleteSubActivity(id, subActivity["subTitle"].toString()) },
                        enabled = (subActivity["state"] == "true")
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
                    text = "Title",
                    style = MaterialTheme.typography.titleMedium
                )
                OutlinedTextField(
                    value = subTitle,
                    onValueChange = {
                        subTitle = it
                        // TODO: put the data into the map for db updating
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
                    value = subDescription,
                    onValueChange = {
                        subDescription = it
                        // TODO: put the data into the map for db updating
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = editable,
                    label = { Text("Description")},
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
                    onClick = { navDeepController.navigate("commentSection/${id}/${subActivity["subTitle"].toString()}")},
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