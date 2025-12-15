package com.william.cradleproject.ui.screens.staff

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.william.cradleproject.navigation.ROUT_REPORTMAINTENANCE
import com.william.cradleproject.navigation.ROUT_REQUESTADVANCE
import com.william.cradleproject.navigation.ROUT_REQUESTLEAVE
import com.william.cradleproject.navigation.ROUT_SHIFTSCHEDULE
import com.william.cradleproject.navigation.ROUT_STAFFPROFILE

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffDashboardScreen(navController: NavController) {
    val dashboardItems = listOf(
        DashboardItem("Report Maintenance", Icons.Default.Build, ROUT_REPORTMAINTENANCE),
        DashboardItem("Request Advance", Icons.Default.AttachMoney, ROUT_REQUESTADVANCE),
        DashboardItem("Request Leave", Icons.Default.CalendarMonth, ROUT_REQUESTLEAVE),
        DashboardItem("Shift Schedule", Icons.Default.Schedule, ROUT_SHIFTSCHEDULE),
        DashboardItem("My Profile", Icons.Default.Person, ROUT_STAFFPROFILE)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Staff Dashboard", color = Color.White) },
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
            // Main staff functions
            dashboardItems.forEach { item ->
                DashboardCard(item = item) {
                    navController.navigate(item.route)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Future UI Upgrades Section
            Text(
                "Future UI Upgrades",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF6D4C41)
            )
            FutureUpgradeItem("🔔 Push notifications for shift reminders and HR announcements")
            FutureUpgradeItem("💬 Real-time chat with HR/Admin")
            FutureUpgradeItem("📊 Performance tracking & analytics (attendance, tasks, etc.)")
            FutureUpgradeItem("📅 Calendar sync for shifts and leave requests")
            FutureUpgradeItem("📍 GPS check-in for on-premise attendance tracking")
        }
    }
}

data class DashboardItem(val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector, val route: String)

@Composable
fun DashboardCard(item: DashboardItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                tint = Color(0xFF6D4C41),
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(item.title, fontSize = 18.sp, fontWeight = FontWeight.Medium, color = Color(0xFF6D4C41))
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
fun StaffDashboardScreenPreview() {
    StaffDashboardScreen(navController = rememberNavController())
}
