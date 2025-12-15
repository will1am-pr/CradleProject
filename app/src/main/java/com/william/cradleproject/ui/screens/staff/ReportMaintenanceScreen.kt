package com.william.cradleproject.ui.screens.staff

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

data class MaintenanceReport(
    val room: String,
    val status: String,
    val quality: String,
    val notes: String,
    val date: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportMaintenanceScreen(navController: NavController) {
    var selectedRoom by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var quality by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    val rooms = listOf("Room 101", "Room 102", "Room 201", "Room 305")
    val statuses = listOf("Completed", "In Progress", "Pending")
    val qualityLevels = listOf("Excellent", "Good", "Fair", "Poor")

    val reports = remember {
        mutableStateListOf(
            MaintenanceReport("Room 101", "Completed", "Excellent", "AC fixed successfully", "20 Aug 2025"),
            MaintenanceReport("Room 201", "Pending", "N/A", "Waiting for spare parts", "21 Aug 2025")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Report Maintenance", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // Select Room
            ExposedDropdownMenuBox(
                expanded = selectedRoom.isNotEmpty(),
                onExpandedChange = { selectedRoom = if (it) selectedRoom else "" }
            ) {
                OutlinedTextField(
                    value = selectedRoom,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Room") },
                    modifier = Modifier.fillMaxWidth()
                )
                DropdownMenu(
                    expanded = selectedRoom.isNotEmpty(),
                    onDismissRequest = { selectedRoom = "" }
                ) {
                    rooms.forEach { room ->
                        DropdownMenuItem(
                            text = { Text(room) },
                            onClick = { selectedRoom = room }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))

            // Select Status
            DropdownSelector("Select Status", statuses, status) { status = it }
            Spacer(modifier = Modifier.height(12.dp))

            // Select Quality
            DropdownSelector("Quality of Work", qualityLevels, quality) { quality = it }
            Spacer(modifier = Modifier.height(12.dp))

            // Notes
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Additional Notes") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Attach Photo (placeholder)
            OutlinedButton(
                onClick = { /* TODO: Image picker */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Attach Photo (Optional)")
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Submit Button
            Button(
                onClick = {
                    if (selectedRoom.isNotBlank() && status.isNotBlank()) {
                        reports.add(
                            MaintenanceReport(
                                selectedRoom,
                                status,
                                if (status == "Completed") quality else "N/A",
                                notes,
                                "22 Aug 2025"
                            )
                        )
                        selectedRoom = ""
                        status = ""
                        quality = ""
                        notes = ""
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text("Submit Report", color = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Reports History
            Text("Previous Reports", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF6D4C41))
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(reports) { report ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Room: ${report.room}", fontWeight = FontWeight.Bold)
                            Text("Status: ${report.status}")
                            Text("Quality: ${report.quality}")
                            Text("Notes: ${report.notes}")
                            Text("Date: ${report.date}", fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DropdownSelector(label: String, options: List<String>, selected: String, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReportMaintenanceScreenPreview() {
    ReportMaintenanceScreen(navController = rememberNavController())
}
