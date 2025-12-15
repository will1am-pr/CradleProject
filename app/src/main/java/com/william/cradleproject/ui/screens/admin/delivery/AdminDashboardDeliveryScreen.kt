package com.william.cradleproject.ui.screens.admin.delivery

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pending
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
import com.william.cradleproject.ui.screens.admin.StatusDropdown

data class DeliveryOrder(
    val id: String,
    val customerName: String,
    val item: String,
    val address: String,
    val date: String,
    val status: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardDeliveryScreen(navController: NavController) {
    val background = Color(0xFFF5F5F5)
    val primaryColor = Color(0xFF6D4C41)
    val accentColor = Color(0xFFFFA726)

    var filterStatus by remember { mutableStateOf("All") }

    val allDeliveries = remember {
        listOf(
            DeliveryOrder("DLV001", "Alice", "Chicken Wrap", "Block 5, Lodwar", "2025-06-29", "Pending"),
            DeliveryOrder("DLV002", "Brian", "Soda & Chips", "Nakwamekwi", "2025-06-28", "Ongoing"),
            DeliveryOrder("DLV003", "Caroline", "Beef Stew", "Kalama Area", "2025-06-27", "Completed")
        )
    }

    val filteredDeliveries = allDeliveries.filter {
        filterStatus == "All" || it.status == filterStatus
    }

    Scaffold(
        containerColor = background,
        topBar = {
            TopAppBar(
                title = { Text("Delivery Admin Dashboard", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = accentColor)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // 🔹 Scan QR Button
            Button(
                onClick = { navController.navigate("qr_scanner") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("📷 Scan Order QR Code")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Manage Orders", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = primaryColor)
                StatusDropdown(filterStatus) { filterStatus = it }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredDeliveries) { order ->
                    DeliveryOrderCard(order)
                }
            }
        }
    }
}

@Composable
fun DeliveryOrderCard(order: DeliveryOrder) {
    val statusColor = when (order.status) {
        "Pending" -> Color(0xFFFFA726)
        "Ongoing" -> Color(0xFF29B6F6)
        "Completed" -> Color(0xFF66BB6A)
        else -> Color.Gray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Navigate to delivery details */ },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(order.customerName, fontWeight = FontWeight.Bold)
                Text(order.date, fontSize = 12.sp)
            }
            Text("Item: ${order.item}")
            Text("Address: ${order.address}", fontSize = 13.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = when (order.status) {
                        "Completed" -> Icons.Default.CheckCircle
                        "Pending" -> Icons.Default.Pending
                        else -> Icons.Default.Pending
                    },
                    contentDescription = null,
                    tint = statusColor
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(order.status, color = statusColor, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AdminDashboardDeliveryScreenPreview() {
    AdminDashboardDeliveryScreen(navController = rememberNavController())
}
