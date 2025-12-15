package com.william.cradleproject.ui.screens.client

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.google.zxing.BarcodeFormat
import com.google.zxing.WriterException
import com.google.zxing.qrcode.QRCodeWriter

data class ServiceItem(val name: String, val price: Double)

@Composable
fun OrderServiceScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabTitles = listOf("Room Service", "Outing Service")

    val roomServices = listOf(
        ServiceItem("Breakfast", 1200.0),
        ServiceItem("Laundry", 800.0),
        ServiceItem("Extra Towels", 300.0),
        ServiceItem("Drinks (Room Delivery)", 600.0)
    )

    val outingServices = listOf(
        ServiceItem("Restaurant Meal", 1500.0),
        ServiceItem("Poolside Snack", 700.0),
        ServiceItem("Bar Cocktail", 1000.0),
        ServiceItem("Outdoor Drinks", 900.0)
    )

    var cart by remember { mutableStateOf<List<ServiceItem>>(emptyList()) }
    var showConfirmation by remember { mutableStateOf(false) }
    var showTracking by remember { mutableStateOf(false) }
    var progress by remember { mutableStateOf(0.33f) }
    var specialRequests by remember { mutableStateOf("") }
    var selectedPayment by remember { mutableStateOf("M-Pesa") }
    var qrBitmap by remember { mutableStateOf<Bitmap?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.surface)
                )
            )
            .padding(16.dp)
    ) {
        Text(
            "Order Services",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )

        Spacer(modifier = Modifier.height(12.dp))

        TabRow(selectedTabIndex = selectedTab) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        val services = if (selectedTab == 0) roomServices else outingServices

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
            items(services) { service ->
                ServiceCard(service = service) {
                    cart = cart + service
                }
            }
        }

        if (cart.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text("Cart:", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(0.5f, false)) {
                items(cart) { item ->
                    Text("- ${item.name}: KES ${item.price}", fontSize = 14.sp)
                }
            }

            val total = cart.sumOf { it.price }
            Spacer(modifier = Modifier.height(4.dp))
            Text("Total: KES $total", fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = specialRequests,
                onValueChange = { specialRequests = it },
                label = { Text("Special Requests (allergies, preferences)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text("Select Payment Method:", fontWeight = FontWeight.Medium)
            listOf("M-Pesa", "Card", "Hotel Billing").forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedPayment == option,
                        onClick = { selectedPayment = option }
                    )
                    Text(option)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    showConfirmation = true
                    showTracking = true
                    val qrContent = "ORDER-${System.currentTimeMillis()}-TOTAL:$total"
                    qrBitmap = generateQrCode(qrContent)
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Place Order")
            }
        }

        if (showConfirmation) {
            AlertDialog(
                onDismissRequest = { showConfirmation = false },
                title = { Text("Order Placed") },
                text = { Text("Thank you! You will receive a notification when your order is ready.") },
                confirmButton = {
                    Button(onClick = {
                        showConfirmation = false
                        cart = emptyList()
                    }) {
                        Text("OK")
                    }
                }
            )
        }

        if (showTracking) {
            Spacer(modifier = Modifier.height(12.dp))
            Text("Order Tracking", fontWeight = FontWeight.Bold)
            LinearProgressIndicator(progress = progress, modifier = Modifier.fillMaxWidth())

            val status = when (progress) {
                in 0f..0.4f -> "Preparing"
                in 0.4f..0.8f -> "On the way"
                else -> "Delivered"
            }
            Text("Status: $status", fontWeight = FontWeight.Medium)

            Spacer(modifier = Modifier.height(12.dp))
            Card(
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("QR Code for Pickup", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    qrBitmap?.let {
                        Image(bitmap = it.asImageBitmap(), contentDescription = "QR Code")
                    } ?: Text("QR Code unavailable")
                }
            }
        }
    }
}

@Composable
fun ServiceCard(service: ServiceItem, onAdd: () -> Unit) {
    Card(
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(service.name, fontWeight = FontWeight.Medium)
                Text("KES ${service.price}", fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
            }
            Button(
                onClick = onAdd,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("Add")
            }
        }
    }
}

/** ✅ QR Code Generator */
fun generateQrCode(content: String): Bitmap? {
    return try {
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, 400, 400)
        val bitmap = Bitmap.createBitmap(400, 400, Bitmap.Config.RGB_565)
        for (x in 0 until 400) {
            for (y in 0 until 400) {
                bitmap.setPixel(x, y, if (bitMatrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
            }
        }
        bitmap
    } catch (e: WriterException) {
        e.printStackTrace()
        null
    }
}

@Preview(showBackground = true)
@Composable
fun OrderServiceScreenPreview() {
    OrderServiceScreen(navController = rememberNavController())
}
