package com.william.cradleproject.ui.screens.staff

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

data class Shift(
    val staffName: String,
    val role: String,
    val shiftTime: String,
    val location: String,
    val isCurrent: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShiftScheduleScreen(navController: NavController) {
    val shifts = listOf(
        Shift("John Doe", "Receptionist", "08:00 AM - 04:00 PM", "Front Desk", isCurrent = true),
        Shift("Jane Smith", "Chef", "10:00 AM - 06:00 PM", "Kitchen"),
        Shift("David Kim", "Housekeeping", "09:00 AM - 05:00 PM", "Rooms"),
        Shift("Emily Brown", "Waitress", "02:00 PM - 10:00 PM", "Restaurant")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Shift Schedule", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                "Today's Shifts",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color(0xFF6D4C41)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(shifts) { shift ->
                    ShiftCard(shift)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 🔮 Future UI Upgrade Ideas Section
            Text(
                "Future Upgrade Ideas",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF6D4C41)
            )
            FutureUpgradeItem("📅 Calendar-style weekly/monthly shift view")
            FutureUpgradeItem("🔔 Push notifications for shift reminders/updates")
            FutureUpgradeItem("📍 Real-time check-in/out with GPS tracking")
            FutureUpgradeItem("🔄 Shift swaps & replacement requests")
            FutureUpgradeItem("💬 Chat with manager/team about shifts")
            FutureUpgradeItem("📊 Analytics for shift hours & overtime tracking")
            FutureUpgradeItem("🌙 Dark mode support for night shift staff")
        }
    }
}

@Composable
fun ShiftCard(shift: Shift) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (shift.isCurrent) Color(0xFFFFF3E0) else Color.White
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (shift.isCurrent) Icons.Default.AccessTime else Icons.Default.Schedule,
                    contentDescription = null,
                    tint = if (shift.isCurrent) Color(0xFFFF9800) else Color(0xFF6D4C41),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    shift.staffName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF6D4C41)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("Role: ${shift.role}", fontSize = 14.sp, color = Color.Gray)
            Text("Time: ${shift.shiftTime}", fontSize = 14.sp, color = Color.Gray)
            Text("Location: ${shift.location}", fontSize = 14.sp, color = Color.Gray)
        }
    }
}

@Composable
fun FutureUpgradeItem(text: String) {
    Text(
        text = text,
        fontSize = 14.sp,
        color = Color.Gray,
        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ShiftScheduleScreenPreview() {
    ShiftScheduleScreen(navController = rememberNavController())
}
