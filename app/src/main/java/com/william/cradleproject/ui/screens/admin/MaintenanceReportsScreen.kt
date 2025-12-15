package com.william.cradleproject.ui.screens.admin

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.time.LocalDate

data class MaintenanceReport(
    val roomName: String,
    val status: String, // "Completed", "Scheduled"
    val quality: String, // "Excellent", "Good", "Poor"
    val details: String,
    val date: LocalDate
)

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaintenanceReportsScreen(navController: NavController) {
    val backgroundColor = Color(0xFFF8F4EF)
    val cardColor = Color(0xFFFFE6C7)
    val accentColor = Color(0xFF6D4C41)

    val allReports = listOf(
        MaintenanceReport("Room 8 - Block", "Completed", "Excellent", "Air conditioning fixed.", LocalDate.now().minusDays(1)),
        MaintenanceReport("Tent 3 - Luxury", "Scheduled", "N/A", "Roof repair scheduled.", LocalDate.now().plusDays(1)),
        MaintenanceReport("Room 2 - Block", "Completed", "Good", "Tiles replaced.", LocalDate.now().minusDays(3)),
        MaintenanceReport("Honeymoon Suite", "Scheduled", "N/A", "Jacuzzi booked.", LocalDate.now().plusWeeks(1))
    )

    var selectedDateFilter by remember { mutableStateOf("All") }

    val filteredReports = allReports.filter { report ->
        when (selectedDateFilter) {
            "Today" -> report.date == LocalDate.now()
            "This Week" -> report.date >= LocalDate.now().minusDays(7)
            "This Month" -> report.date.month == LocalDate.now().month
            else -> true
        }
    }

    Scaffold(
        containerColor = backgroundColor,
        topBar = {
            TopAppBar(
                title = { Text("Maintenance Reports", color = accentColor) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFF1D0))
            )
        }
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Filter Dropdown
            FilterDropdown(selectedDateFilter) { selectedDateFilter = it }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredReports) { report ->
                    MaintenanceCard(report, cardColor, accentColor)
                }
            }
        }
    }
}

@Composable
fun FilterDropdown(selected: String, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val options = listOf("All", "Today", "This Week", "This Month")

    Column {
        Text("Filter by Date: $selected", fontWeight = FontWeight.SemiBold, color = Color(0xFF6D4C41))
        Box {
            TextButton(onClick = { expanded = true }) {
                Text(selected)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            onSelected(it)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MaintenanceCard(report: MaintenanceReport, cardColor: Color, accentColor: Color) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(report.roomName, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = accentColor)
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (report.status == "Completed") Icons.Default.Check else Icons.Default.Schedule,
                    contentDescription = null,
                    tint = if (report.status == "Completed") Color(0xFF4CAF50) else Color(0xFFFF9800)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(report.status, color = Color.DarkGray, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("Quality: ${report.quality}", fontWeight = FontWeight.SemiBold, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Date: ${report.date}", fontSize = 13.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(6.dp))
            Text(report.details, fontSize = 14.sp, color = Color.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MaintenanceReportsScreenPreview() {
    MaintenanceReportsScreen(navController = rememberNavController())
}
