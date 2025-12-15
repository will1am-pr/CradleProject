package com.william.cradleproject.ui.screens.shared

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

data class DeliveryItem(
    val name: String,
    val price: Double,
    val description: String,
    val specifications: String = "" // extra field for client instructions
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeDeliveryScreen(navController: NavController) {
    val primaryColor = Color(0xFF6D4C41)
    val accentColor = Color(0xFFFFA726)

    val menuItems = remember {
        listOf(
            DeliveryItem("Nyama Choma", 1200.0, "Grilled goat served with kachumbari & ugali."),
            DeliveryItem("Tilapia Fry", 900.0, "Fresh tilapia served with greens."),
            DeliveryItem("Beef Stew", 750.0, "Classic beef stew with chapati."),
            DeliveryItem("Steak", 1500.0, "Premium beef steak cooked to your preference.")
        )
    }

    val cart = remember { mutableStateListOf<DeliveryItem>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home Delivery", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = primaryColor)
            )
        },
        bottomBar = {
            if (cart.isNotEmpty()) {
                BottomAppBar(containerColor = accentColor, modifier = Modifier.height(65.dp)) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Items: ${cart.size} | Total: KES ${cart.sumOf { it.price }}",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Button(
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                            onClick = {
                                navController.navigate("location_picker/${cart.sumOf { it.price }}")
                            }
                        ) {
                            Text("Proceed", color = primaryColor)
                        }
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(menuItems) { item ->
                DeliveryItemCard(item, onAdd = { selected ->
                    // Show dialog for specifications
                    var spec by remember { mutableStateOf("") }
                    AlertDialog(
                        onDismissRequest = {},
                        title = { Text("Add Specifications for ${selected.name}") },
                        text = {
                            OutlinedTextField(
                                value = spec,
                                onValueChange = { spec = it },
                                label = { Text("E.g. Medium rare, no onions, extra chili") },
                                modifier = Modifier.fillMaxWidth()
                            )
                        },
                        confirmButton = {
                            Button(onClick = {
                                cart.add(selected.copy(specifications = spec))
                                navController.popBackStack()
                            }) {
                                Text("Add to Cart")
                            }
                        },
                        dismissButton = {
                            OutlinedButton(onClick = { navController.popBackStack() }) {
                                Text("Cancel")
                            }
                        }
                    )
                })
            }
        }
    }
}

@Composable
fun DeliveryItemCard(item: DeliveryItem, onAdd: (DeliveryItem) -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(item.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF6D4C41))
            Spacer(modifier = Modifier.height(4.dp))
            Text(item.description, fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("KES ${item.price}", fontWeight = FontWeight.Medium, fontSize = 15.sp, color = Color(0xFFFFA726))
                OutlinedButton(onClick = { onAdd(item) }) {
                    Text("Add")
                }
            }
        }
    }
}
