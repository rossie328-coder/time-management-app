package com.example.tieniiltempo.view.views.caregiver.components.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun CaregiverContacts(list: List<String?>, navController: NavController) {

    Column() {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .background(color = MaterialTheme.colorScheme.secondary)
                .fillMaxWidth()
                .padding(15.dp)
                .height(100.dp)
        ) {
            Text(
                text = "Contact list",
                style = MaterialTheme.typography.titleLarge
                )
        }
        HorizontalDivider(
            modifier = Modifier
                .height(2.dp)
                .background(color = MaterialTheme.colorScheme.onSurface
                )
            )
        LazyColumn() {
            items(list) { item ->
                Card(
                    modifier = Modifier
                        .padding(15.dp),
                    onClick =  { navController.navigate("chat/${item.toString()}")},
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 10.dp
                    )
                ) {
                    Text(
                        text = item.toString()
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(
            modifier = Modifier.height(8.dp),
            color = Color.Black
        )
    }
}
