package com.example.tieniiltempo.view.views.caregiver.components.activity.onCreation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.tieniiltempo.view.views.caregiver.components.activity.DurationField

@Composable
fun SubActivity(onDataChanged: (Map<String, String>) -> Unit) {
    var visible by remember { mutableStateOf(false) }
    val subTitleState = remember {
        mutableStateOf(TextFieldValue())
    }
    val subDescriptionState = remember {
        mutableStateOf(TextFieldValue())
    }
    var duration by remember {mutableStateOf("")}
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        onClick = { visible = !visible}
    ) {
        Text(text = "Create a sub-activity")
        AnimatedVisibility(
            visible = visible,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row {
                    Text(text = "Add a title: ")
                    OutlinedTextField(
                        value = subTitleState.value,
                        onValueChange = {
                            subTitleState.value = it
                            onDataChanged(mapOf("subTitle" to subTitleState.value.text,
                                "subDescription" to subDescriptionState.value.text,
                                "expectedTime" to duration)
                            )
                        }
                    )

                }
                Spacer(modifier = Modifier.height(8.dp))
                Column() {
                    Text(text = "ADD A DESCRIPTION: ")
                    OutlinedTextField(
                        value = subDescriptionState.value,
                        onValueChange = {
                            subDescriptionState.value = it
                            onDataChanged(mapOf("subTitle" to subTitleState.value.text,
                                "subDescription" to subDescriptionState.value.text,
                                "expectedTime" to duration)
                            )
                        }
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Column() {
                    Text(text="Expected completion time:")
                    DurationField(
                        value = duration,
                        onValueChange = {
                            duration = it
                            onDataChanged(
                                mapOf(
                                    "subTitle" to subTitleState.value.text,
                                    "subDescription" to subDescriptionState.value.text,
                                    "expectedTime" to duration
                                )
                            )
                        }
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}