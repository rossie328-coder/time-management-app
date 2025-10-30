package com.example.tieniiltempo.view.views.caregiver.components.chat

import android.R
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

@Composable
fun ChatInput(
    onSendMessage: (String) -> Unit,
    modifier: Modifier) {
    var chatTextValue by remember {mutableStateOf("")}
    Row {
        TextField(
            value = chatTextValue,
            onValueChange = { newText ->
                chatTextValue = newText
            },
            placeholder = {
                Text(text = "Type a message")
            },
            modifier = Modifier

        )
        IconButton(
            onClick = {
                if(chatTextValue.isNotBlank()) {
                    onSendMessage(chatTextValue)
                    chatTextValue = ""
                }
            }
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_menu_send),
                contentDescription = "Sending icon"
            )
        }
    }
}
