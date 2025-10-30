package com.example.tieniiltempo.view.views.common.comments

import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tieniiltempo.viewModel.common.CommonActivityViewModel

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun CommentSection(id: String, navDeepController: NavController, subTitle: String, comments: List<Map<String, String>>) {
    val viewModel = CommonActivityViewModel()
    Column() {
        Text(
            text = "Comments: ",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        CommentInput(
            onSendMessage = { message ->
                viewModel.sendComment(id, subTitle, message)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)

        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth()
                .padding(8.dp)
                .border(width = 4.dp ,color = MaterialTheme.colorScheme.secondary, shape = MaterialTheme.shapes.medium)
        ) {
            items(comments) { comment ->
                if(comment["activityId"].toString() == id && comment["subTitle"].toString() == subTitle ) {
                    Comment(comment)
                    Spacer(modifier = Modifier.height(2.dp))
                }

            }

        }
    }
}
