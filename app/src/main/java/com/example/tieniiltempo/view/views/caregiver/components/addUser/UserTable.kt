package com.example.tieniiltempo.view.views.caregiver.components.addUser

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun UserTable(users: List<String?>) {
    Column(
        modifier = Modifier
            .padding(20.dp)
            .border(2.dp, Color.Gray)
    ) {
        Row(modifier = Modifier.background(Color.LightGray)) {
            Text(text = "User email")
        }
        users.forEach{ user ->
            Text(text = user.toString())
        }
    }
}

@Preview
@Composable
fun UserTablePreview() {
    UserTable(listOf("Utente1", "utente2", "utente3"))
}