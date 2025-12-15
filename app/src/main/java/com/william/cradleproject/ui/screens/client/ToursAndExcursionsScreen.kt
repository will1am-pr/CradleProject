package com.william.cradleproject.ui.screens.client

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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

data class Excursion(
    val title: String,
    val image: Int,
    val description: String,
    val priceWithoutTransport: String,
    val priceWithTransport: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToursAndExcursionsScreen(navController: NavController) {
    val excursions = listOf(
        Excursion(
            "Lake Turkana Tour",
            R.drawable.ic_tour_lake, // Replace with real drawable
            "A full-day guided tour to Lake Turkana, exploring the Jade Sea and surrounding landscapes.",
            "KES 6,500 (Without Transport)",
            "KES 9,500 (With Transport)"
        ),
        Excursion(
            "Central Island Excursion",
            R.drawable.ic_tour_island,
            "Boat ride to Central Island National Park, explore volcanic craters and birdlife.",
            "KES 8,000 (Without Transport)",
            "KES 11,500 (With Transport)"
        ),
        Excursion(
            "Turkana Cultural Village Visit",
            R.drawable.ic_tour_cultural,
            "Half-day visit to an authentic Turkana cultural village, with dances, traditions, and crafts.",
            "KES 3,000 (Without Transport)",
            "KES 5,500 (With Transport)"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tours & Excursions", color = Color.White) },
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
            items(excursions) { excursion ->
                ExcursionCard(excursion = excursion) {
                    // Navigate to booking screen with excursion details
                    navController.navigate("excursion_booking/${excursion.title}")
                }
            }
        }
    }
}

@Composable
fun ExcursionCard(excursion: Excursion, onBookClick: () -> Unit) {
    var selectedOption by remember { mutableStateOf("Without Transport") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = excursion.image),
                contentDescription = excursion.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(excursion.title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF6D4C41))
            Spacer(modifier = Modifier.height(4.dp))
            Text(excursion.description, fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))

            // Transport Option Toggle
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FilterChip(
                    selected = selectedOption == "Without Transport",
                    onClick = { selectedOption = "Without Transport" },
                    label = { Text("Without Transport") }
                )
                FilterChip(
                    selected = selectedOption == "With Transport",
                    onClick = { selectedOption = "With Transport" },
                    label = { Text("With Transport") }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Show selected price
            Text(
                text = if (selectedOption == "With Transport") excursion.priceWithTransport else excursion.priceWithoutTransport,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                color = Color(0xFFFFA726)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { onBookClick() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text("Book Now", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ToursAndExcursionsScreenPreview() {
    ToursAndExcursionsScreen(navController = rememberNavController())
}
