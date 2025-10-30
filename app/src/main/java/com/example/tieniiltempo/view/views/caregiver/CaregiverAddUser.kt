package com.example.tieniiltempo.view.views.caregiver

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.tieniiltempo.view.views.caregiver.components.addUser.DropDownMenu
import com.example.tieniiltempo.view.views.caregiver.components.addUser.UserTable
import com.example.tieniiltempo.viewModel.caregiver.AddUserViewModel

@Composable
fun CaregiverAddUser(options: List<String?>) {
    val viewModel = AddUserViewModel()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    )  {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .background(color = MaterialTheme.colorScheme.secondary)
                .height(100.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "User selection",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium
            )
        }
        HorizontalDivider(
            modifier = Modifier.height(8.dp),
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(

        ) {
            Text(text = "Choose a user to follow")
            DropDownMenu(options, onOptionSelected = {selected -> viewModel.addFollowedUser(selected)})

        }
    }
}
