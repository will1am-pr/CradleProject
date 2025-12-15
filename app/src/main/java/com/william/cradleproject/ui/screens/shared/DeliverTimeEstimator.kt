package com.william.cradleproject.ui.screens.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeliveryTimeEstimatorScreen(navController: NavController) {
    var estimatedTime by remember { mutableStateOf("Calculating...") }
    var orderStatus by remember { mutableStateOf("Preparing Order") }

    // 🔹 Fake realistic estimation logic
    LaunchedEffect(Unit) {
        // Simulate backend calculation
        val randomMinutes = Random.nextInt(15, 45) // between 15–45 minutes
        estimatedTime = "$randomMinutes minutes"
        orderStatus = when {
            randomMinutes < 20 -> "On the way"
            randomMinutes < 35 -> "Being Prepared"
            else -> "Queued in Kitchen"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Delivery Time Estimator", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF5F5F5)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Estimated Delivery Time", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF6D4C41))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(estimatedTime, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFFA726))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Order Status: $orderStatus", fontSize = 16.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    // Later: refresh from backend API
                    val randomMinutes = Random.nextInt(15, 45)
                    estimatedTime = "$randomMinutes minutes"
                    orderStatus = if (randomMinutes < 20) "On the way"
                    else if (randomMinutes < 35) "Being Prepared"
                    else "Queued in Kitchen"
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text("Refresh Estimate", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DeliveryTimeEstimatorScreenPreview() {
    DeliveryTimeEstimatorScreen(navController = rememberNavController())
}
