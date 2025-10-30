package com.example.tieniiltempo.view.views.caregiver.components.activity.ongoing.subActivities

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.view.views.common.StoppedTimeBox
import com.example.tieniiltempo.view.views.common.TimeBox

@Composable
fun SubActivityList(navDeepController: NavController, id: String, subActivities: List<Map<String, String>>?) {
    Column() {
        if (subActivities != null) {
            for (map in subActivities) {
                Card(
                    onClick = { navDeepController.navigate("subActivity/${id}/${map["subTitle"].toString()}")},
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .background(color = MaterialTheme.colorScheme.secondary, shape = MaterialTheme.shapes.small),
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(map["subTitle"].toString())
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.Start
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AccessTime,
                                contentDescription = "Clock"
                            )
                            Spacer(modifier = Modifier.size(5.dp))

                            val timestamp = "\\d+".toRegex().findAll(map["timestamp"].toString()).map { it.value.toLong() }.toList()
                            val seconds = timestamp[0]
                            val nanos = timestamp[1]

                            val startTimestamp = seconds * 1000 + nanos / 1_000_000

                            if (map["state"] == "true") TimeBox(startTimestamp) else StoppedTimeBox()
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.Start
                        ) {
                            Text(
                                text = "State: ",
                                style = MaterialTheme.typography.titleMedium
                            )
                            if (map["state"].toString() == "true") {
                                Icon(
                                    imageVector = Icons.Filled.HourglassTop,
                                    contentDescription = "HourglassTop"
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = "Check"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}