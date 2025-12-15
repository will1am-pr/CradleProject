package com.william.cradleproject.ui.screens.admin.delivery

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class MenuItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageMenuScreen(navController: NavController) {
    val menuItems = listOf(
        MenuItem(1, "Veggie Burger", "Delicious plant-based burger", 6.99),
        MenuItem(2, "Spicy Wings", "Hot and crispy chicken wings", 7.99),
        MenuItem(3, "Fruit Smoothie", "Refreshing mixed fruit blend", 4.50)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manage Menu") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO: Add item */ }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Item")
                    }
                }
            )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                if (menuItems.isEmpty()) {
                    Text("No menu items available.", style = MaterialTheme.typography.bodyLarge)
                } else {
                    LazyColumn {
                        items(menuItems) { item ->
                            MenuItemCard(item)
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }
    )
}

@Composable
fun MenuItemCard(item: MenuItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(item.name, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(item.description, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Price: $${item.price}", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                IconButton(onClick = { /* TODO: Edit item */ }) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                }
                IconButton(onClick = { /* TODO: Delete item */ }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ManageMenuScreenPreview() {
    ManageMenuScreen(navController = rememberNavController())
}
