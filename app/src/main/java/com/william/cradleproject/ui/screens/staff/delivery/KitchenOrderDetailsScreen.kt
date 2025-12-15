package com.william.cradleproject.ui.screens.staff.delivery

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.william.cradleproject.ui.screens.shared.DeliveryItem

data class KitchenOrder(
    val orderId: String,
    val items: List<DeliveryItem>,
    var status: String = "Pending"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KitchenOrderDetailsScreen(navController: NavController) {
    val orders = remember {
        mutableStateListOf(
            KitchenOrder(
                orderId = "ORD123",
                items = listOf(
                    DeliveryItem("Steak", 1500.0, "Premium beef steak", "Medium Rare"),
                    DeliveryItem("Chips", 400.0, "Crispy fries", "Extra salt")
                )
            ),
            KitchenOrder(
                orderId = "ORD124",
                items = listOf(
                    DeliveryItem("Tilapia Fry", 900.0, "Fresh tilapia", "Less oil"),
                    DeliveryItem("Soda", 200.0, "Coca-Cola", "Chilled")
                )
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kitchen Orders", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(orders) { order ->
                KitchenOrderCard(order = order, onUpdateStatus = { newStatus ->
                    val index = orders.indexOf(order)
                    if (index >= 0) orders[index] = orders[index].copy(status = newStatus)
                })
            }
        }
    }
}

@Composable
fun KitchenOrderCard(order: KitchenOrder, onUpdateStatus: (String) -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Order ID: ${order.orderId}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))
            order.items.forEach { item ->
                Text("• ${item.name} - ${item.specifications}", fontSize = 14.sp, color = Color.DarkGray)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Status: ${order.status}", fontWeight = FontWeight.Medium, color = Color(0xFF6D4C41))
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(onClick = { onUpdateStatus("Preparing") }, colors = ButtonDefaults.buttonColors(Color(0xFFFFA726))) {
                    Text("Preparing")
                }
                Button(onClick = { onUpdateStatus("Ready") }, colors = ButtonDefaults.buttonColors(Color(0xFF4CAF50))) {
                    Text("Ready")
                }
                Button(onClick = { onUpdateStatus("Out for Delivery") }, colors = ButtonDefaults.buttonColors(Color(0xFF2196F3))) {
                    Text("Out")
                }
            }
        }
    }
}
