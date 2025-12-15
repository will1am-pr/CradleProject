package com.william.cradleproject.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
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

// Future upgrade idea: Add reward tier system - Bronze, Silver, Gold based on points
// Future upgrade idea: Store reward expiry dates (e.g., points valid for 12 months)
// Future upgrade idea: Enable push notifications for reward milestones
// Future upgrade idea: Attach tangible rewards (e.g., free room, meals)
// Future upgrade idea: Admin notes/logs on reward actions
// Future upgrade idea: Export guest reward report as PDF or CSV

data class GuestReward(
    val guestName: String,
    var points: Int,
    var status: String // "Claimed" or "Unclaimed"
    // val rewardTier: String = "Bronze", // for future tiered rewards
    // val expiryDate: LocalDate = LocalDate.now().plusMonths(12) // future expiry tracking
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageRewardsScreen(navController: NavController) {
    val primaryColor = Color(0xFF6D4C41)
    val bgColor = Color(0xFFFFF3E0)

    var searchQuery by remember { mutableStateOf("") }

    var guestRewards by remember {
        mutableStateOf(
            listOf(
                GuestReward("Jane Doe", 120, "Claimed"),
                GuestReward("John Smith", 80, "Unclaimed"),
                GuestReward("Alice M.", 200, "Unclaimed")
            )
        )
    }

    val filtered = guestRewards.filter {
        it.guestName.contains(searchQuery, ignoreCase = true) || it.status.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        containerColor = bgColor,
        topBar = {
            TopAppBar(
                title = { Text("Manage Guest Rewards", color = primaryColor) },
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
                label = { Text("Search Guest or Status") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filtered) { reward ->
                    RewardCard(reward, onUpdate = { updated ->
                        guestRewards = guestRewards.map {
                            if (it.guestName == updated.guestName) updated else it
                        }
                    })
                }
            }

            // Future upgrade: Add button to export rewards summary
            // Button(onClick = { /* Export to PDF or CSV */ }) { Text("Export Report") }
        }
    }
}

@Composable
fun RewardCard(reward: GuestReward, onUpdate: (GuestReward) -> Unit) {
    val cardColor = Color(0xFFFFE6C7)
    val textColor = Color(0xFF4E342E)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, contentDescription = null, tint = textColor, modifier = Modifier.size(30.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(reward.guestName, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = textColor)
                    Text("Points: ${reward.points}", color = textColor)
                    // Future upgrade: Display reward tier (e.g., Gold, Silver)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = if (reward.status == "Claimed") Color(0xFF4CAF50) else Color.Gray
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Status: ${reward.status}", color = textColor)
                }

                Button(
                    onClick = {
                        val newStatus = if (reward.status == "Claimed") "Unclaimed" else "Claimed"
                        onUpdate(reward.copy(status = newStatus))
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = textColor)
                ) {
                    Text(if (reward.status == "Claimed") "Mark Unclaimed" else "Mark Claimed", color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ManageRewardsScreenPreview() {
    ManageRewardsScreen(navController = rememberNavController())
}
