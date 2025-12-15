package com.william.cradleproject.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class ClientComplaint(
    val id: String,
    val name: String,
    val type: String,
    val description: String,
    val timestamp: String,
    var resolved: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewClientComplaintsScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }
    var selectedType by remember { mutableStateOf("All") }
    var sortBy by remember { mutableStateOf("Newest") }

    val types = listOf("All", "Hotel", "Bar", "Restaurant", "Pool")
    val sortOptions = listOf("Newest", "Oldest")

    var complaints by remember {
        mutableStateOf(
            listOf(
                ClientComplaint("1", "John Doe", "Hotel", "AC not working properly.", "2025-07-02 10:30 AM"),
                ClientComplaint("2", "Jane Smith", "Bar", "Bartender was rude.", "2025-07-01 8:15 PM"),
                ClientComplaint("3", "Ali Mwangi", "Pool", "Water not clean.", "2025-06-30 4:20 PM"),
                ClientComplaint("4", "Cynthia M.", "Restaurant", "Food was cold and delayed.", "2025-06-29 7:00 PM")
            )
        )
    }

    val filteredComplaints = complaints
        .filter {
            (selectedType == "All" || it.type == selectedType) &&
                    (it.name.contains(searchQuery.text, ignoreCase = true) ||
                            it.description.contains(searchQuery.text, ignoreCase = true))
        }
        .sortedByDescending { if (sortBy == "Newest") it.timestamp else "" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Client Complaints", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41)),
                actions = {
                    SortDropdown(sortOptions, sortBy) { sortBy = it }
                    ComplaintTypeFilter(types, selectedType) { selectedType = it }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .background(Color(0xFFF9F9F9))
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search by name or issue") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(filteredComplaints) { complaint ->
                    ComplaintCard(complaint) {
                        // Mark as resolved logic
                        complaints = complaints.map {
                            if (it.id == complaint.id) it.copy(resolved = true) else it
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ComplaintCard(complaint: ClientComplaint, onResolve: () -> Unit) {
    val backgroundColor = if (complaint.resolved) Color(0xFFE8F5E9) else Color.White

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(complaint.name, fontWeight = FontWeight.Bold)
                Text(complaint.type, fontSize = 12.sp, color = Color.Gray)
            }

            Text("Time: ${complaint.timestamp}", fontSize = 12.sp, color = Color.Gray)
            Spacer(Modifier.height(6.dp))
            Text(complaint.description, fontSize = 14.sp)

            if (!complaint.resolved) {
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = onResolve,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF66BB6A))
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Mark as Resolved")
                }
            } else {
                Spacer(Modifier.height(8.dp))
                Text(
                    "✅ Resolved to highest service standard",
                    fontSize = 13.sp,
                    color = Color(0xFF2E7D32),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun ComplaintTypeFilter(types: List<String>, selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Default.FilterList, contentDescription = "Filter", tint = Color.White)
        }

        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            types.forEach {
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
fun SortDropdown(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Default.Sort, contentDescription = "Sort", tint = Color.White)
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
fun ViewClientComplaintsScreenPreview() {
    ViewClientComplaintsScreen(navController = rememberNavController())
}
