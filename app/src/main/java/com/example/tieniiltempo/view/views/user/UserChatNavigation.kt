package com.example.tieniiltempo.view.views.user

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tieniiltempo.view.views.user.components.chat.UserContacts
import com.example.tieniiltempo.view.views.user.components.chat.UserMessages

@Composable
fun UserChatNavigation(caregiver: String, messages: List<Map<String, String?>>) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "contacts") {

        composable("contacts") {
            UserContacts(caregiver, navController)
        }

        composable("chat/{caregiver}"
        ) { blackStackEntry ->
            val user = blackStackEntry.arguments?.getString("caregiver").toString()
            UserMessages(navController, user, messages)
        }

    }
}