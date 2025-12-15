package com.william.cradleproject.ui.screens.staff

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestLeaveScreen(navController: NavController) {
    var leaveType by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var totalDays by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Request Leave", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Fill in the leave request details below:",
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                color = Color.Gray
            )

            // Leave type dropdown
            ExposedDropdownMenuBox(
                expanded = leaveType.isNotEmpty(),
                onExpandedChange = { leaveType = if (leaveType.isNotEmpty()) "" else "Select" }
            ) {
                OutlinedTextField(
                    value = leaveType,
                    onValueChange = {},
                    label = { Text("Leave Type") },
                    readOnly = true,
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = leaveType.isNotEmpty()) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF6D4C41),
                        unfocusedBorderColor = Color.Gray
                    )
                )
                ExposedDropdownMenu(
                    expanded = leaveType.isNotEmpty(),
                    onDismissRequest = { leaveType = "" }
                ) {
                    listOf("Annual Leave", "Sick Leave", "Emergency Leave", "Unpaid Leave").forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                leaveType = option
                            }
                        )
                    }
                }
            }

            // Start date input
            OutlinedTextField(
                value = startDate,
                onValueChange = { startDate = it },
                label = { Text("Start Date (DD/MM/YYYY)") },
                modifier = Modifier.fillMaxWidth()
            )

            // End date input
            OutlinedTextField(
                value = endDate,
                onValueChange = { endDate = it },
                label = { Text("End Date (DD/MM/YYYY)") },
                modifier = Modifier.fillMaxWidth()
            )

            // Reason
            OutlinedTextField(
                value = reason,
                onValueChange = { reason = it },
                label = { Text("Reason / Notes") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                maxLines = 4
            )

            // Leave summary
            if (startDate.isNotBlank() && endDate.isNotBlank()) {
                // Fake calculation (for now, later could calculate date difference)
                totalDays = 5
                Text(
                    "Total Days Requested: $totalDays",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = Color(0xFF6D4C41)
                )
            }

            // Submit button
            Button(
                onClick = {
                    // TODO: Submit leave request to backend/DB
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Submit Leave Request", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RequestLeaveScreenPreview() {
    RequestLeaveScreen(navController = rememberNavController())
}
