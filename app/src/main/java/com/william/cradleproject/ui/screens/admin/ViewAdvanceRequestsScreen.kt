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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.util.*

data class StaffAdvanceRequest(
    val id: UUID = UUID.randomUUID(),
    val staffName: String,
    val department: String,
    val requestType: String, // "Salary", "Leave", "Supplies"
    val reason: String,
    var status: String // "Pending", "Approved", "Declined"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewAdvanceRequestsScreen(navController: NavController) {
    val allRequests = remember {
        mutableStateListOf(
            StaffAdvanceRequest(staffName = "Mary Atieno", department = "Housekeeping", requestType = "Salary", reason = "Unexpected family emergency", status = "Pending"),
            StaffAdvanceRequest(staffName = "Daniel Kiptoo", department = "Kitchen", requestType = "Leave", reason = "Attending a wedding", status = "Approved"),
            StaffAdvanceRequest(staffName = "Grace Mwikali", department = "Maintenance", requestType = "Supplies", reason = "Needs additional tools", status = "Pending")
        )
    }

    var selectedStatus by remember { mutableStateOf("All") }
    var selectedType by remember { mutableStateOf("All") }
    var sortBy by remember { mutableStateOf("None") }

    val filtered = allRequests
        .filter {
            (selectedStatus == "All" || it.status == selectedStatus) &&
                    (selectedType == "All" || it.requestType == selectedType)
        }
        .sortedWith(compareBy(
            when (sortBy) {
                "Department" -> { it: StaffAdvanceRequest -> it.department }
                "Request Type" -> { it: StaffAdvanceRequest -> it.requestType }
                else -> { it: StaffAdvanceRequest -> it.staffName }
            }
        ))

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Staff Advance Requests", color = Color.White) },
                actions = {
                    IconButton(onClick = { /* future: export to PDF */ }) {
                        Icon(Icons.Default.FileDownload, contentDescription = "Export", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF3E2723))
            )
        },
        containerColor = Color(0xFFFFF8F0)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                DropdownFilter("Status", listOf("All", "Pending", "Approved", "Declined"), selectedStatus) {
                    selectedStatus = it
                }
                DropdownFilter("Type", listOf("All", "Salary", "Leave", "Supplies"), selectedType) {
                    selectedType = it
                }
                DropdownFilter("Sort By", listOf("None", "Department", "Request Type"), sortBy) {
                    sortBy = it
                }
            }

            Spacer(Modifier.height(12.dp))
            Text("Showing ${filtered.size} request(s)", fontSize = 14.sp)

            Spacer(Modifier.height(8.dp))
            LazyColumn {
                items(filtered) { request ->
                    StaffAdvanceRequestCard(request = request, onUpdate = {
                        val index = allRequests.indexOfFirst { it.id == request.id }
                        if (index != -1) allRequests[index] = request
                    })
                }
            }
        }
    }
}

@Composable
fun StaffAdvanceRequestCard(request: StaffAdvanceRequest, onUpdate: (StaffAdvanceRequest) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(request.staffName, fontWeight = FontWeight.Bold)
                    Text(request.department, color = Color.Gray)
                }
                IconButton(onClick = { /* placeholder for attach document */ }) {
                    Icon(Icons.Default.AttachFile, contentDescription = "Attach Document")
                }
            }

            Spacer(Modifier.height(4.dp))
            Text("Request: ${request.requestType}", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text("Reason: ${request.reason}")

            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = when (request.status) {
                        "Approved" -> Icons.Default.CheckCircle
                        "Pending" -> Icons.Default.Schedule
                        "Declined" -> Icons.Default.Cancel
                        else -> Icons.Default.Info
                    },
                    contentDescription = null,
                    tint = when (request.status) {
                        "Approved" -> Color(0xFF4CAF50)
                        "Pending" -> Color(0xFFFF9800)
                        "Declined" -> Color(0xFFD32F2F)
                        else -> Color.Gray
                    }
                )
                Spacer(Modifier.width(6.dp))
                Text(request.status, fontWeight = FontWeight.Medium)
            }

            if (request.status == "Pending") {
                Spacer(Modifier.height(10.dp))
                Row {
                    Button(
                        onClick = {
                            onUpdate(request.copy(status = "Approved"))
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Approve")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            onUpdate(request.copy(status = "Declined"))
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Decline")
                    }
                }
            }
        }
    }
}

@Composable
fun DropdownFilter(label: String, options: List<String>, selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        TextButton(onClick = { expanded = true }) {
            Text("$label: $selected")
            Icon(Icons.Default.ArrowDropDown, contentDescription = null)
        }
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
fun ViewAdvanceRequestsScreenPreview() {
    ViewAdvanceRequestsScreen(navController = rememberNavController())
}
