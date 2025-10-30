package com.example.tieniiltempo.view.views.caregiver.components.chat

import android.R
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.tieniiltempo.viewModel.caregiver.ChatViewModel
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun CaregiverMessages(navController: NavController, user: String?, messages: List<Map<String, String?>>) {
    val viewModel = ChatViewModel()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    )
        {
            TopAppBar(
                title = { Text("Go back") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("contacts") }) {
                        Icon(painter = painterResource(R.drawable.ic_media_previous), contentDescription = "Back")
                    }
                }
            )
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(8.dp)
                    .border(width = 4.dp ,color = MaterialTheme.colorScheme.secondary, shape = MaterialTheme.shapes.medium)
            ) {
                items(messages) { message ->
                    if(message["user"] == user.toString()) {
                        ChatMessage(message)
                        Spacer(modifier = Modifier.height(2.dp))
                    }

                }

            }
            ChatInput(
                onSendMessage = { message ->
                viewModel.sendMessage(message, user)
            },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)

            )
    }

}

