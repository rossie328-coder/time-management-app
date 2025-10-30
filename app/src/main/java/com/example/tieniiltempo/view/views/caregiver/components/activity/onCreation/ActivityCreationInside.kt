package com.example.tieniiltempo.view.views.caregiver.components.activity.onCreation

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.tieniiltempo.view.views.caregiver.components.activity.DurationField
import com.example.tieniiltempo.viewModel.caregiver.ActivityViewModel

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun ActivityCreationInside(
    navController: NavController,
    receivedUsersList: List<String?>
) {
    val context = LocalContext.current
    var expectedTime by remember {mutableStateOf("")}
    val viewModel = ActivityViewModel()
    val itemDataList = remember { mutableStateListOf<Map<String, String>>() }
    var selectedOption by remember { mutableStateOf("")}
    val valueMap = remember { mutableMapOf<String, String>() }
    var title by remember { mutableStateOf("" ) }
    val description = remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(MaterialTheme.colorScheme.secondary
            )
    ) {
        Row(
            modifier = Modifier.background(color = Color.White)
        ) {
            Text(
                text = "Confirm the choices: ",
                modifier = Modifier.alignByBaseline()
            )
            Spacer(modifier = Modifier.size(32.dp))
            FilledTonalButton(
                onClick = {
                    viewModel.createActivity(activityMap = valueMap, subActivityList = itemDataList)
                    navController.navigate("main")
                    Toast.makeText(context, "Activity created!", Toast.LENGTH_SHORT).show()
                          },
                modifier = Modifier.alignByBaseline()) {
                Text("Confirm")
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(
            modifier = Modifier.height(8.dp),
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                "•", fontSize = 20.sp,
                modifier = Modifier.alignByBaseline()
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text(
                text="Add a title: ",
                modifier = Modifier.alignByBaseline(),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.size(8.dp))
            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    valueMap.put("title", title)
                },
                modifier = Modifier.alignByBaseline(),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column() {
            Row() {
                Text(
                    "•", fontSize = 20.sp,
                    modifier = Modifier.alignByBaseline()
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Add a description: ",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            OutlinedTextField(
                value = description.value,
                onValueChange = {description.value = it
                    valueMap.put("description", description.value)
                }
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column() {
            Text(
                text="Expected completion time:",
                style = MaterialTheme.typography.titleMedium
            )
            DurationField(
                value = expectedTime,
                onValueChange = { expectedTime = it
                    valueMap.put("expectedTime", expectedTime)
                }
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column() {
            Row() {
                Text("•", fontSize = 20.sp)
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Choose a user",
                    style = MaterialTheme.typography.titleSmall
                )
            }
            Spacer(modifier = Modifier.size(8.dp))
            DropDownMenu(
                selectedValue = selectedOption,
                users = receivedUsersList,
                onValueSelected = { selectedOption = it
                    valueMap.put("user", selectedOption)}
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column() {
            val itemList = remember { mutableStateListOf<Int>() }
            var count by remember { mutableIntStateOf(0) }
            Row() {
                Text(
                    "•", fontSize = 20.sp,
                    modifier = Modifier.alignByBaseline()
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Press to add sub-activities",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.size(8.dp))
            Button( onClick = {
                itemList.add(count)
                itemDataList.add(emptyMap())
                count ++ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = Color.Black
                )) {
                Text("Add")
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(itemList) { id ->
                    SubActivity(
                        onDataChanged = { data ->
                            itemDataList[id] = data
                        })
                }
            }
        }
    }
}