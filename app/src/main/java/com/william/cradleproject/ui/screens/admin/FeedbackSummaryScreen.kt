package com.william.cradleproject.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.william.cradleproject.model.Feedback
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@Composable
fun FeedbackSummaryScreen(navController: NavController) {
    val allFeedback = remember {
        listOf(
            Feedback("Jane Doe", "Guest", "Service", "The staff were very helpful!", "Reviewed"),
            Feedback("John Smith", "Staff", "Maintenance", "Air conditioning not working in Room 8.", "Pending"),
            Feedback("Anonymous", "Guest", "Cleanliness", "Room was clean and tidy.", "Reviewed")
        )
    }

    var selectedRole by remember { mutableStateOf("All") }
    var selectedStatus by remember { mutableStateOf("All") }
    var sortBy by remember { mutableStateOf("Name") }

    val filteredFeedback = allFeedback
        .filter { (selectedRole == "All" || it.role == selectedRole) && (selectedStatus == "All" || it.status == selectedStatus) }
        .sortedBy {
            when (sortBy) {
                "Name" -> it.name
                "Category" -> it.category
                else -> it.name
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF00C6FF), Color(0xFF0072FF))))
            .padding(16.dp)
    ) {
        Text("Feedback Summary", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)

        Spacer(modifier = Modifier.height(16.dp))

        // Filter & Sort Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DropdownMenuBox("Role", listOf("All", "Guest", "Admin", "Staff"), selectedRole) {
                selectedRole = it
            }

            DropdownMenuBox("Status", listOf("All", "Pending", "Reviewed"), selectedStatus) {
                selectedStatus = it
            }

            DropdownMenuBox("Sort By", listOf("Name", "Category"), sortBy) {
                sortBy = it
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("Showing ${filteredFeedback.size} results", color = Color.White)

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(filteredFeedback) { feedback ->
                FeedbackCard(feedback)
            }
        }
    }
}

@Composable
fun DropdownMenuBox(label: String, options: List<String>, selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text("$label: $selected", color = Color.White, modifier = Modifier.clickable { expanded = true })
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun FeedbackCard(feedback: Feedback) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(feedback.name, fontWeight = FontWeight.Bold)
                Text(feedback.role, color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("Category: ${feedback.category}", fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(feedback.message, maxLines = 3)
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = when (feedback.status) {
                        "Reviewed" -> Icons.Default.CheckCircle
                        "Pending" -> Icons.Default.Schedule
                        else -> Icons.Default.Info
                    },
                    contentDescription = null,
                    tint = when (feedback.status) {
                        "Reviewed" -> Color(0xFF4CAF50)
                        "Pending" -> Color(0xFFFF9800)
                        else -> Color.Gray
                    }
                )
                Spacer(Modifier.width(6.dp))
                Text(feedback.status, color = Color.DarkGray, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FeedbackSummaryScreenPreview() {
    FeedbackSummaryScreen(navController = rememberNavController())
}
