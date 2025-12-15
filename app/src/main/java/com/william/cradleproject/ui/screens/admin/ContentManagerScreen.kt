package com.william.cradleproject.ui.screens.admin

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.william.cradleproject.model.User
import com.william.cradleproject.viewmodel.AuthViewModel

@Composable
fun ContentManagerScreen(
    navController: NavController,
    currentUser: User,
    authViewModel: AuthViewModel // for role verification or backend actions
) {
    val allowedRoles = listOf("Front Office Supervisor", "IT Supervisor", "Hotel Marketer", "General Manager")
    val context = LocalContext.current

    if (currentUser.role !in allowedRoles) {
        Toast.makeText(context, "Access Denied: Unauthorized", Toast.LENGTH_LONG).show()
        // You can optionally navigate them away
        return
    }

    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Rooms", "Menu", "Events", "Gallery", "Guides")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Content Manager", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when (selectedTab) {
            0 -> RoomManagementUI()
            1 -> MenuManagementUI()
            2 -> EventsManagementUI()
            3 -> GalleryManagementUI()
            4 -> LocalGuidesManagementUI()
        }
    }
}

@Composable
fun RoomManagementUI() {
    var roomName by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Manage Rooms", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = roomName, onValueChange = { roomName = it }, label = { Text("Room Name") })
        OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Price") })
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") })
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* Save to backend */ }) {
            Text("Save Room")
        }
    }
}

@Composable
fun MenuManagementUI() {
    var dishName by remember { mutableStateOf("") }
    var dishPrice by remember { mutableStateOf("") }
    var dishDescription by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Manage Menu", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = dishName, onValueChange = { dishName = it }, label = { Text("Dish Name") })
        OutlinedTextField(value = dishPrice, onValueChange = { dishPrice = it }, label = { Text("Price") })
        OutlinedTextField(value = dishDescription, onValueChange = { dishDescription = it }, label = { Text("Description") })
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* Save dish */ }) {
            Text("Save Dish")
        }
    }
}

@Composable
fun EventsManagementUI() {
    var eventName by remember { mutableStateOf("") }
    var eventDetails by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Manage Events", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = eventName, onValueChange = { eventName = it }, label = { Text("Event Name") })
        OutlinedTextField(value = eventDetails, onValueChange = { eventDetails = it }, label = { Text("Details") })
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* Save event */ }) {
            Text("Save Event")
        }
    }
}

@Composable
fun GalleryManagementUI() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Manage Gallery", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* Launch image picker */ }) {
            Text("Upload Photo")
        }
        // Show uploaded images here
    }
}

@Composable
fun LocalGuidesManagementUI() {
    var title by remember { mutableStateOf("") }
    var info by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Local Guides", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Attraction Title") })
        OutlinedTextField(value = info, onValueChange = { info = it }, label = { Text("Information") })
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { /* Save guide */ }) {
            Text("Save Guide")
        }
    }
}
