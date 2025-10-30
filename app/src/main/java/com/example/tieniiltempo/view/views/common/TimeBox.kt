package com.example.tieniiltempo.view.views.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import kotlinx.coroutines.delay

@Composable
fun TimeBox(startTimestamp: Long) {
    var elapsed by remember { mutableStateOf(System.currentTimeMillis() - startTimestamp) }

    LaunchedEffect(startTimestamp) {
        while (true) {
            delay(1000L)
            elapsed = System.currentTimeMillis() - startTimestamp
        }
    }

    val seconds = (elapsed / 1000) % 60
    val minutes = (elapsed / 1000 / 60) % 60
    val hours = (elapsed / 1000 / 60 / 60)

    Box(
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.secondary, shape = MaterialTheme.shapes.small),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = String.format("%02d:%02d:%02d", hours, minutes, seconds),
            fontWeight = FontWeight.Bold
        )
    }
}
