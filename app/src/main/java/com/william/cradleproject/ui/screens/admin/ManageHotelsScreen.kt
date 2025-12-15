package com.william.cradleproject.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Search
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

data class HotelBranch(val name: String, val location: String, val roomsAvailable: Int)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageHotelsScreen(navController: NavController) {
    val primaryColor = Color(0xFF6D4C41)
    val bgColor = Color(0xFFFFF3E0)

    var searchQuery by remember { mutableStateOf("") }

    val allBranches = listOf(
        HotelBranch("Cradle Lodwar", "Lodwar Town", 12),
        HotelBranch("Cradle Kakuma", "Kakuma Camp", 8),
        HotelBranch("Cradle Kalokol", "Lake Turkana Shore", 5)
    )

    val filteredBranches = allBranches.filter {
        it.name.contains(searchQuery, ignoreCase = true) || it.location.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        containerColor = bgColor,
        topBar = {
            TopAppBar(
                title = { Text("Manage Hotel Branches", color = primaryColor) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFE0B2))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search Branch") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredBranches) { branch ->
                    BranchCard(branch) {
                        // Navigate to branch-specific dashboard
                        // navController.navigate("branch_dashboard/${branch.name}")
                    }
                }
            }
        }
    }
}

@Composable
fun BranchCard(branch: HotelBranch, onClick: () -> Unit) {
    val cardColor = Color(0xFFFFE6C7)
    val textColor = Color(0xFF4E342E)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Business, contentDescription = null, tint = textColor, modifier = Modifier.size(36.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(branch.name, fontWeight = FontWeight.Bold, color = textColor, fontSize = 18.sp)
                Text(branch.location, color = textColor.copy(alpha = 0.8f))
                Text("Available Rooms: ${branch.roomsAvailable}", color = textColor.copy(alpha = 0.8f))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ManageHotelsScreenPreview() {
    ManageHotelsScreen(navController = rememberNavController())
}
