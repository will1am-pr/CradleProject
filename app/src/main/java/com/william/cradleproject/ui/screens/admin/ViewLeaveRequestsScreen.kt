package com.william.cradleproject.ui.screens.admin

import android.widget.Toast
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import java.util.*

data class LeaveRequest(
    val id: String,
    val employeeName: String,
    val reason: String,
    val fromDate: String,
    val toDate: String,
    var status: String,
    val leaveBalance: Int = 10 // Default
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewLeaveRequestsScreen(navController: NavController) {
    val primaryColor = Color(0xFF6D4C41)
    val backgroundColor = Color(0xFFF9F9F9)
    val context = LocalContext.current

    var filterStatus by remember { mutableStateOf("All") }
    var calendarView by remember { mutableStateOf(false) }

    var leaveRequests by remember {
        mutableStateOf(
            listOf(
                LeaveRequest("1", "Alice", "Medical", "2025-07-01", "2025-07-05", "Pending", 5),
                LeaveRequest("2", "Brian", "Family Emergency", "2025-07-03", "2025-07-06", "Approved", 3),
                LeaveRequest("3", "Clara", "Vacation", "2025-07-08", "2025-07-14", "Rejected", 7),
            )
        )
    }

    val filteredRequests = leaveRequests.filter {
        filterStatus == "All" || it.status == filterStatus
    }

    Scaffold(
        containerColor = backgroundColor,
        topBar = {
            TopAppBar(
                title = { Text("Leave Requests", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFA726)),
                actions = {
                    IconButton(onClick = {
                        Toast.makeText(context, "Exporting to PDF...", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(Icons.Default.Print, contentDescription = "Export", tint = Color.White)
                    }

                    IconButton(onClick = {
                        calendarView = !calendarView
                    }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Calendar", tint = Color.White)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Manage Requests", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = primaryColor)
                LeaveStatusDropdown(current = filterStatus) { filterStatus = it }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (calendarView) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .background(Color.LightGray, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("📅 Calendar View Placeholder", color = Color.DarkGray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(filteredRequests) { request ->
                        LeaveRequestCard(
                            request = request,
                            onApprove = {
                                request.status = "Approved"
                                leaveRequests = leaveRequests.toList()
                                Toast.makeText(context, "Leave Approved", Toast.LENGTH_SHORT).show()
                            },
                            onReject = {
                                request.status = "Rejected"
                                leaveRequests = leaveRequests.toList()
                                Toast.makeText(context, "Leave Rejected", Toast.LENGTH_SHORT).show()
                            },
                            onChat = {
                                Toast.makeText(context, "Opening chat with ${request.employeeName}", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LeaveStatusDropdown(current: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val statuses = listOf("All", "Pending", "Approved", "Rejected")

    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text(current)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            statuses.forEach {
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

@Composable
fun LeaveRequestCard(
    request: LeaveRequest,
    onApprove: () -> Unit,
    onReject: () -> Unit,
    onChat: () -> Unit
) {
    val statusColor = when (request.status) {
        "Approved" -> Color(0xFF66BB6A)
        "Rejected" -> Color(0xFFEF5350)
        "Pending" -> Color(0xFFFFA726)
        else -> Color.Gray
    }

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(request.employeeName, fontWeight = FontWeight.Bold)
                Text("Leave Bal: ${request.leaveBalance} days", fontSize = 12.sp, color = Color.Gray)
            }
            Text("From: ${request.fromDate} To: ${request.toDate}", fontSize = 13.sp)
            Text("Reason: ${request.reason}", fontSize = 13.sp, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Status: ${request.status}", color = statusColor, fontWeight = FontWeight.Medium)

                Row {
                    IconButton(onClick = onChat) {
                        Icon(Icons.Default.Chat, contentDescription = "Chat", tint = Color(0xFF5C6BC0))
                    }
                    if (request.status == "Pending") {
                        IconButton(onClick = onApprove) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = "Approve", tint = Color(0xFF66BB6A))
                        }
                        IconButton(onClick = onReject) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Reject", tint = Color(0xFFEF5350))
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ViewLeaveRequestsScreenPreview() {
    ViewLeaveRequestsScreen(navController = rememberNavController())
}
