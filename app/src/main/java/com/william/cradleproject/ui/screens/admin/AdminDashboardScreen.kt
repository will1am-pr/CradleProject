package com.william.cradleproject.ui.screens.admin

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.william.cradleproject.R
import com.william.cradleproject.navigation.ROUT_ABOUT
import com.william.cradleproject.navigation.ROUT_HOME

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(navController: NavController) {
    val backgroundColor = Color(0xFFF8F4EF)
    val accentColor = Color(0xFF6D4C41)

    val adminOptions = listOf(
        "Content Manager" to "content_manager",
        "Feedback Summary" to "feedback_summary",
        "Maintenance Reports" to "maintenance_reports",
        "Manage Bookings" to "manage_bookings",
        "Manage Hotels" to "manage_hotels",
        "Manage Rewards" to "manage_rewards",
        "Rooms" to "rooms",
        "Service Analytics" to "service_analytics",
        "Advance Requests" to "admin_advance",
        "Leave Requests" to "admin_leave",
        "Client Complaints" to "client_complaints",
        "Employees" to "employees",
        "Staff Schedule" to "staff_schedule"
    )

    Scaffold(
        containerColor = backgroundColor,
        topBar = {
            TopAppBar(
                title = { Text("Admin Dashboard", color = accentColor) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = accentColor)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFF1D0))
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFFFFE6C7)) {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(ROUT_HOME) },
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "Home", tint = accentColor)
                    },
                    label = { Text("Home", color = accentColor) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(ROUT_ABOUT) },
                    icon = {
                        Icon(Icons.Default.Info, contentDescription = "About", tint = accentColor)
                    },
                    label = { Text("About", color = accentColor) }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .background(backgroundColor)
        ) {
            Text(
                text = "Admin Controls",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = accentColor,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(adminOptions) { (title, route) ->
                    AdminOptionCard(title = title) {
                        try {
                            navController.navigate(route)
                        } catch (e: Exception) {
                            Log.e("NAVIGATION_ERROR", "Route '$route' not found: ${e.localizedMessage}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminOptionCard(title: String, onClick: () -> Unit) {
    val cardColor = Color(0xFFFFE6C7)
    val textColor = Color(0xFF6D4C41)

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .background(cardColor, shape = RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = textColor,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AdminDashboardScreenPreview() {
    AdminDashboardScreen(navController = rememberNavController())
}
