package com.william.cradleproject.ui.screens.staff

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.william.cradleproject.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffProfileScreen(navController: NavController) {
    var phoneNumber by remember { mutableStateOf("0712 345 678") }
    var email by remember { mutableStateOf("john.doe@cradlehotel.com") }
    var address by remember { mutableStateOf("Lodwar, Turkana") }
    var profileImage by remember { mutableStateOf(R.drawable.ic_profile_placeholder) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Profile", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Picture (clickable)
            Image(
                painter = painterResource(id = profileImage),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .clickable {
                        // TODO: Replace with image picker logic
                        profileImage = R.drawable.ic_profile_placeholder // Placeholder for now
                    }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Staff Basic Info
            Text("John Doe", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D4C41))
            Text("Front Desk Officer", fontSize = 16.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))

            // Contact Info
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                label = { Text("Phone Number") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Home Address") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Work Details Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Work Details", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF6D4C41))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Employee ID: CRD12345")
                    Text("Department: Front Office")
                    Text("Branch: Lodwar Main")
                    Text("Shift: Morning (8:00 AM - 4:00 PM)")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Performance Overview
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Performance Overview", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1976D2))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Attendance: 95%")
                    Text("Shifts Completed: 120")
                    Text("Performance Rating: ★★★★☆")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Payroll & Salary Overview
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Payroll & Salary Overview", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF388E3C))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Basic Salary: KES 45,000")
                    Text("Next Payday: 30th August 2025")
                    Text("Deductions: KES 3,500")
                    Text("Advances Taken: KES 5,000")
                    Text("Net Salary: KES 36,500")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { /* TODO: Save changes */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
                ) {
                    Text("Save Changes", color = Color.White)
                }
                OutlinedButton(
                    onClick = { /* TODO: Change Password */ },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF6D4C41))
                ) {
                    Text("Change Password")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StaffProfilePreview() {
    StaffProfileScreen(navController = rememberNavController())
}
