package com.william.cradleproject.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

data class MaintenanceTask(
    val room: String,
    val task: String,
    val date: String,
    val urgency: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleMaintenanceScreen(navController: NavController) {
    val background = Color(0xFFFFF3E0)
    val primaryColor = Color(0xFF6D4C41)
    val highlightColor = Color(0xFFFFB74D)

    var tasks by remember {
        mutableStateOf(
            listOf(
                MaintenanceTask("Room 12", "Aircon Fix", "2025-07-01", "High"),
                MaintenanceTask("Room 8", "Paint Touch-Up", "2025-07-03", "Low")
            )
        )
    }

    var showDialog by remember { mutableStateOf(false) }

    var newRoom by remember { mutableStateOf("") }
    var newTask by remember { mutableStateOf("") }
    var newDate by remember { mutableStateOf("") }
    var newUrgency by remember { mutableStateOf("Medium") }

    Scaffold(
        containerColor = background,
        topBar = {
            TopAppBar(
                title = { Text("Schedule Maintenance", color = primaryColor) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = highlightColor)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = highlightColor
            ) {
                Icon(Icons.Default.AddCircle, contentDescription = "Add Task", tint = Color.White)
            }
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Upcoming & Scheduled Tasks", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = primaryColor)

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(tasks) { task ->
                    MaintenanceCard(task)
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                Button(
                    onClick = {
                        if (newRoom.isNotBlank() && newTask.isNotBlank() && newDate.isNotBlank()) {
                            tasks = tasks + MaintenanceTask(newRoom, newTask, newDate, newUrgency)
                            showDialog = false
                            newRoom = ""
                            newTask = ""
                            newDate = ""
                        }
                    }
                ) {
                    Text("Schedule")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            },
            title = { Text("New Maintenance Task") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = newRoom, onValueChange = { newRoom = it }, label = { Text("Room Number") })
                    OutlinedTextField(value = newTask, onValueChange = { newTask = it }, label = { Text("Task Description") })
                    OutlinedTextField(value = newDate, onValueChange = { newDate = it }, label = { Text("Date (YYYY-MM-DD)") })
                    DropdownMenuBox(label = "Urgency", selected = newUrgency, options = listOf("Low", "Medium", "High")) {
                        newUrgency = it
                    }
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(12.dp)
        )
    }
}

@Composable
fun MaintenanceCard(task: MaintenanceTask) {
    val urgencyColor = when (task.urgency) {
        "High" -> Color.Red
        "Medium" -> Color(0xFFFF9800)
        else -> Color(0xFF81C784)
    }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Room: ${task.room}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("Task: ${task.task}")
            Text("Date: ${task.date}")
            Text("Urgency: ${task.urgency}", color = urgencyColor, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun DropdownMenuBox(label: String, selected: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Text("$label: $selected", modifier = Modifier.clickable { expanded = true }, color = Color.DarkGray)
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelect(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScheduleMaintenanceScreenPreview() {
    ScheduleMaintenanceScreen(navController = rememberNavController())
}
