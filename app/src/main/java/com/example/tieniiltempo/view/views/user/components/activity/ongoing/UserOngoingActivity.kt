package com.example.tieniiltempo.view.views.user.components.activity.ongoing

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.view.views.common.StoppedTimeBox
import com.example.tieniiltempo.view.views.common.TimeBox

@Composable
fun UserOngoingActivity(
    navController: NavController,
    activityMap: Map<String, String>,
    count: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = { navController.navigate("details/${count}") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .background(color = MaterialTheme.colorScheme.primary, shape = MaterialTheme.shapes.medium),
        ) {
            Row(
                horizontalArrangement = Arrangement.Center
            ) {
                Text(activityMap["title"].toString())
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

                val timestamp = "\\d+".toRegex().findAll(activityMap["timestamp"].toString()).map { it.value.toLong() }.toList()
                val seconds = timestamp[0]
                val nanos = timestamp[1]

                val startTimestamp = seconds * 1000 + nanos / 1_000_000

                if (activityMap["state"] == "true") TimeBox(startTimestamp) else StoppedTimeBox()
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.Start
            ) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Person"
                )
                Text(activityMap["caregiver"].toString())
            }
        }
    }
}