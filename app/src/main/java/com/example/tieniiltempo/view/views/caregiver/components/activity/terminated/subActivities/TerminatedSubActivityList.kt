package com.example.tieniiltempo.view.views.caregiver.components.activity.terminated.subActivities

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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun TerminatedSubActivityList(navDeepController: NavController, id: String, subActivities: List<Map<String, String>>?) {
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
                                painter = painterResource(id = R.drawable.ic_menu_my_calendar),
                                contentDescription = "Calendar"
                            )
                            Spacer(modifier = Modifier.size(5.dp))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.Start
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_menu_my_calendar),
                                contentDescription = "Calendar"
                            )
                            Text(map["state"].toString())
                        }
                    }
                }
            }
        }
    }
}