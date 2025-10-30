package com.example.tieniiltempo.view.views.caregiver

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tieniiltempo.view.views.caregiver.components.chat.CaregiverContacts
import com.example.tieniiltempo.view.views.caregiver.components.chat.CaregiverMessages
import com.example.tieniiltempo.view.views.caregiver.components.chat.CaregiverContacts

@Composable
fun CaregiverChatNavigation(contacts: List<String?>, messages: List<Map<String, String?>>) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "contacts") {

        composable("contacts") {
            CaregiverContacts(contacts, navController)
        }

        composable("chat/{user}"
        ) { blackStackEntry ->
            val user = blackStackEntry.arguments?.getString("user").toString()
            CaregiverMessages(navController, user, messages)
        }

    }
}