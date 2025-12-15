package com.william.cradleproject.ui.screens.client

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.william.cradleproject.R

data class Room(
    val title: String,
    val image: Int,
    val description: String,
    val priceInfo: String,
    val amenities: List<String>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoomPreviewScreen(navController: NavController) {
    val rooms = listOf(
        Room(
            "Luxury Tent",
            R.drawable.ic_room_tent,
            "Queen-size bed, A/C, minibar, Wi-Fi, ensuite bathroom, veranda.",
            "10,000 KES (B&B)\n12,500 KES (Half Board)\n14,500 KES (Full Board)",
            listOf("Free Wi-Fi", "Air Conditioning", "Room Service", "Veranda")
        ),
        Room(
            "Executive Room",
            R.drawable.ic_room_suite,
            "King-size bed, lounge area, minibar, premium bathroom, balcony.",
            "12,000 KES (B&B)\n14,000 KES (Half Board)\n16,000 KES (Full Board)",
            listOf("Lounge Area", "High-speed Wi-Fi", "Mini-bar", "Spacious Bathroom")
        ),
        Room(
            "Presidential Suite",
            R.drawable.ic_room_standard,
            "King-size bed, Jacuzzi, lounge, kitchenette, private luxury bathroom.",
            "45,000 KES (B&B)\n50,000 KES (Half Board)\n55,000 KES (Full Board)",
            listOf("Jacuzzi", "Kitchenette", "Lounge Area", "Luxury Bathroom")
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Room Preview", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(rooms) { room ->
                RoomCard(room = room) {
                    navController.navigate("room_details/${room.title}")
                }
            }
        }
    }
}

@Composable
fun RoomCard(room: Room, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = room.image),
                contentDescription = room.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(room.title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF6D4C41))
            Spacer(modifier = Modifier.height(4.dp))
            Text(room.description, maxLines = 2, fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(4.dp))
            Text(room.priceInfo, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color(0xFFFFA726))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoomPreviewScreenPreview() {
    RoomPreviewScreen(navController = rememberNavController())
}
