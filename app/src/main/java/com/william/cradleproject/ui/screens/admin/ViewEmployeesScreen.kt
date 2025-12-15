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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

data class Employee(
    val id: String,
    val name: String,
    val position: String,
    val department: String,
    val contact: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewEmployeesScreen(navController: NavController) {
    val employees = remember {
        mutableStateListOf(
            Employee("1", "Alice Kimani", "Chef", "Kitchen", "0722123456"),
            Employee("2", "Brian Odhiambo", "Receptionist", "Front Desk", "0711987654"),
            Employee("3", "Caroline Njeri", "Housekeeper", "Cleaning", "0733123456")
        )
    }

    var selectedEmployee by remember { mutableStateOf<Employee?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredEmployees = employees.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.department.contains(searchQuery, ignoreCase = true)
    }

    val primaryColor = Color(0xFF6D4C41)
    val accentColor = Color(0xFFFFA726)

    Scaffold(
        floatingActionButton = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                FloatingActionButton(
                    onClick = { /* Open Chat */ },
                    containerColor = Color(0xFF42A5F5)
                ) {
                    Icon(Icons.Default.Chat, contentDescription = "Chat HR")
                }
                FloatingActionButton(
                    onClick = { /* Link Payroll System */ },
                    containerColor = Color(0xFFAB47BC)
                ) {
                    Icon(Icons.Default.Link, contentDescription = "HR Link")
                }
                FloatingActionButton(
                    onClick = { /* Navigate to add employee */ },
                    containerColor = accentColor
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add")
                }
            }
        },
        topBar = {
            TopAppBar(
                title = { Text("Employees", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = accentColor)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search by name or department") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredEmployees) { employee ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedEmployee = employee },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(employee.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(employee.position, color = Color.Gray)
                            Text(employee.department, fontSize = 13.sp)
                        }
                    }
                }
            }

            selectedEmployee?.let { emp ->
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Profile", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = primaryColor)
                        Text("Name: ${emp.name}")
                        Text("Position: ${emp.position}")
                        Text("Department: ${emp.department}")
                        Text("Contact: ${emp.contact}")
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.padding(top = 12.dp)
                        ) {
                            OutlinedButton(onClick = {
                                // Navigate to edit screen
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit")
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Edit")
                            }
                            OutlinedButton(
                                onClick = {
                                    employees.remove(emp)
                                    selectedEmployee = null
                                },
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete")
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Remove")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ViewEmployeesScreenPreview() {
    ViewEmployeesScreen(navController = rememberNavController())
}
