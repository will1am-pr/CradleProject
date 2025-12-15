package com.william.cradleproject.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.william.cradleproject.navigation.ROUT_ABOUT
import com.william.cradleproject.navigation.ROUT_HOME
import com.william.cradleproject.navigation.ROUT_MAKEBOOKING
import com.william.cradleproject.navigation.ROUT_MANAGEBOOKINGS
import com.william.cradleproject.navigation.ROUT_TRACKBOOKINGS

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoomsScreen(navController: NavController) {
    val backgroundColor = Color(0xFFF8F4EF)
    val cardColor = Color(0xFFFFE6C7)
    val accentColor = Color(0xFF6D4C41)

    Scaffold(
        containerColor = backgroundColor,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Available Rooms",
                        color = accentColor,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("home") }) {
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
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home", tint = accentColor) },
                    label = { Text("Home", color = accentColor) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(ROUT_ABOUT) },
                    icon = { Icon(Icons.Default.Info, contentDescription = "About", tint = accentColor) },
                    label = { Text("About", color = accentColor) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(ROUT_TRACKBOOKINGS) },
                    icon = { Icon(Icons.Default.Search, contentDescription = "Bookings", tint = accentColor) },
                    label = { Text("Bookings", color = accentColor) }
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                RoomCard(
                    title = "Luxury Tents (15)",
                    description = "Queen-size bed, A/C, Minibar, 32\" TV, Wi-Fi, En-suite bathroom, Veranda",
                    subcategories = listOf(
                        "Superior Suite",
                        "Executive Suite",
                        "Presidential Suite: Includes lounge, kitchenette, Jacuzzi"
                    ),
                    onBookClick = { navController.navigate(ROUT_MAKEBOOKING) }
                )
            }
            item {
                RoomCard(
                    title = "Block Rooms (44)",
                    description = "A/C, Minibar, Flat-screen TV, Wi-Fi, En-suite bathroom, Spacious interiors",
                    subcategories = listOf(
                        "Standard Room: 19m², Queen bed, 2 guests",
                        "Executive Room: Lounge + spacious bathroom"
                    ),
                    onBookClick = { navController.navigate(ROUT_MAKEBOOKING) }
                )
            }
            item {
                RoomCard(
                    title = "Honeymoon Suite (1)",
                    description = "Full board for two, private dinner, transfer, wine, fruit basket, late checkout",
                    subcategories = listOf("Tailored for couples seeking romance"),
                    onBookClick = { navController.navigate(ROUT_MAKEBOOKING) }
                )
            }
        }
    }
}

@Composable
fun RoomCard(
    title: String,
    description: String,
    subcategories: List<String>,
    onBookClick: () -> Unit
) {
    val cardColor = Color(0xFFFFE6C7)
    val textColor = Color(0xFF6D4C41)

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = textColor)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = description, fontSize = 14.sp, color = textColor)
            Spacer(modifier = Modifier.height(8.dp))
            subcategories.forEach { sub ->
                Text(text = "• $sub", fontSize = 13.sp, color = textColor)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onBookClick,
                colors = ButtonDefaults.buttonColors(containerColor = textColor)
            ) {
                Text("Book Now", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoomsScreenPreview() {
    RoomsScreen(navController = rememberNavController())
}
