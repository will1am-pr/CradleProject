package com.william.cradleproject.ui.screens.admin.delivery

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class DeliveryFeedback(
    val id: Int,
    val user: String,
    val message: String,
    val date: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeliverFeedbackScreen(navController: NavController) {
    val feedbackList = listOf(
        DeliveryFeedback(1, "Jane Doe", "Package arrived late", "2025-06-16"),
        DeliveryFeedback(2, "John Smith", "Great delivery service!", "2025-06-15"),
        DeliveryFeedback(3, "Amara Lee", "Box was slightly damaged", "2025-06-14")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Delivery Feedback") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        content = { padding ->
            Column(modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)) {

                if (feedbackList.isEmpty()) {
                    Text("No feedback available.", style = MaterialTheme.typography.bodyLarge)
                } else {
                    LazyColumn {
                        items(feedbackList) { feedback ->
                            FeedbackCard(feedback)
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }
    )
}

@Composable
fun FeedbackCard(feedback: DeliveryFeedback) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("From: ${feedback.user}", style = MaterialTheme.typography.titleMedium)
            Text("Date: ${feedback.date}", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text(feedback.message, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DeliverFeedbackScreenPreview() {
    DeliverFeedbackScreen(navController = rememberNavController())
}
