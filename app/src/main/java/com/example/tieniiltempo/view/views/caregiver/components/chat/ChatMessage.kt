package com.example.tieniiltempo.view.views.caregiver.components.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ChatMessage(message: Map<String, String?>) {
    Box(
        modifier = Modifier
            .fillMaxWidth(),
        contentAlignment = if (message["author"] == FirebaseAuth.getInstance().currentUser?.email.toString()) Alignment.CenterEnd else Alignment.CenterStart

    ) {
        Column(
            modifier = Modifier
                .widthIn(230.dp)
                .background(
                color = MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(
                    topStart = 20.dp,
                    topEnd = 20.dp,
                    bottomStart = 20.dp,
                    bottomEnd = 20.dp
                )

            )
                .padding(12.dp)
        ) {
            Row() {
                Text(
                    text = message.get("author").toString(),
                    fontSize = 12.sp
                )
            }
            Spacer(modifier = Modifier.size(20.dp))
            Text(
                text = message.get("text").toString(),
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.size(12.dp))
            Row() {
                Text(
                    text = message.get("timestamp").toString()
                )
            }
        }
    }
}

@Preview
@Composable
fun ChatMessagePreview() {
    ChatMessage(mutableMapOf(
        "author" to "user",
        "text" to "Hello",
        "timestamp" to "20:15"
    ))
}