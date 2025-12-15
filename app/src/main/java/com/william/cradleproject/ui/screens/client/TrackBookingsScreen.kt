package com.william.cradleproject.ui.screens.client

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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

data class Booking(
    val id: String,
    val serviceType: String,
    val details: String,
    val date: String,
    val status: String,
    val isResident: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackBookingsScreen(navController: NavController) {
    val bookings = listOf(
        Booking("B001", "Accommodation", "Luxury Tent (2 nights)", "2025-08-23", "Confirmed", true),
        Booking("B002", "Conference", "Business Meeting (20 pax)", "2025-08-25", "Pending", false),
        Booking("B003", "Dining", "Dinner Reservation (2 pax)", "2025-08-22", "Completed", true),
        Booking("B004", "Excursion", "Lake Turkana Tour with Transport", "2025-08-30", "Confirmed", false),
        Booking("B005", "Delivery", "Room Service – Beef Stew & Soda", "2025-08-21", "Cancelled", true)
    )

    var selectedService by remember { mutableStateOf("All") }
    var selectedStatus by remember { mutableStateOf("All") }
    var sortByNewest by remember { mutableStateOf(true) }

    val filteredBookings = bookings
        .filter { selectedService == "All" || it.serviceType == selectedService }
        .filter { selectedStatus == "All" || it.status == selectedStatus }
        .sortedBy { it.date }

    val displayedBookings =
        if (sortByNewest) filteredBookings.reversed() else filteredBookings

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Track My Bookings", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            // Filter Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DropdownFilter(
                    label = "Service",
                    options = listOf("All", "Accommodation", "Conference", "Dining", "Excursion", "Delivery"),
                    selected = selectedService,
                    onSelect = { selectedService = it }
                )
                DropdownFilter(
                    label = "Status",
                    options = listOf("All", "Pending", "Confirmed", "Completed", "Cancelled"),
                    selected = selectedStatus,
                    onSelect = { selectedStatus = it }
                )
                IconButton(onClick = { sortByNewest = !sortByNewest }) {
                    Icon(
                        imageVector = if (sortByNewest) Icons.Default.ArrowDownward else Icons.Default.ArrowUpward,
                        contentDescription = "Sort",
                        tint = Color(0xFF6D4C41)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Booking List
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(displayedBookings) { booking ->
                    BookingCard(booking = booking)
                }
            }
        }
    }
}

@Composable
fun DropdownFilter(label: String, options: List<String>, selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text("$label: $selected")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelect(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun BookingCard(booking: Booking) {
    var expanded by remember { mutableStateOf(false) }

    val statusColor = when (booking.status) {
        "Pending" -> Color(0xFFFFA726)
        "Confirmed" -> Color(0xFF29B6F6)
        "Completed" -> Color(0xFF66BB6A)
        "Cancelled" -> Color(0xFFE53935)
        else -> Color.Gray
    }

    val statusIcon = when (booking.status) {
        "Pending" -> Icons.Default.Pending
        "Confirmed" -> Icons.Default.Schedule
        "Completed" -> Icons.Default.CheckCircle
        "Cancelled" -> Icons.Default.Cancel
        else -> Icons.Default.Pending
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        booking.serviceType,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF6D4C41)
                    )
                    Text(
                        if (booking.isResident) "Resident Guest" else "Non-Resident Guest",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(statusIcon, contentDescription = null, tint = statusColor)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(booking.status, color = statusColor, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text("Date: ${booking.date}", fontSize = 13.sp, color = Color.DarkGray)

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    booking.details,
                    fontSize = 14.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Normal
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrackBookingsScreenPreview() {
    TrackBookingsScreen(navController = rememberNavController())
}
