package com.william.cradleproject.ui.screens.admin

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
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.tooling.preview.Preview

data class Booking(
    val id: Int,
    val clientName: String,
    val roomType: String,
    val date: String,
    val status: String // e.g., "Pending", "Confirmed", "Cancelled"
)

@Composable
fun ManageBookingsScreen(navController: NavController) {
    val bookings = remember {
        mutableStateListOf(
            Booking(1, "Alice W.", "Luxury Tent", "2025-06-20", "Pending"),
            Booking(2, "Brian T.", "Block Room", "2025-06-22", "Confirmed"),
            Booking(3, "Catherine L.", "Honeymoon Suite", "2025-06-25", "Pending")
        )
    }

    var selectedStatus by remember { mutableStateOf("All") }
    var selectedBooking by remember { mutableStateOf<Booking?>(null) }

    val filteredBookings = bookings.filter {
        selectedStatus == "All" || it.status == selectedStatus
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF7ED))
            .padding(16.dp)
    ) {
        Text(
            "Manage Bookings",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6D4C41)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            StatusDropdown(selectedStatus) { selectedStatus = it }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(filteredBookings) { booking ->
                BookingCard(booking,
                    onConfirm = {
                        val index = bookings.indexOf(booking)
                        bookings[index] = booking.copy(status = "Confirmed")
                    },
                    onCancel = {
                        val index = bookings.indexOf(booking)
                        bookings[index] = booking.copy(status = "Cancelled")
                    },
                    onForward = {
                        selectedBooking = booking
                    }
                )
            }
        }
    }

    // Forward to partner hotel dialog
    if (selectedBooking != null) {
        AlertDialog(
            onDismissRequest = { selectedBooking = null },
            title = { Text("Forward Booking") },
            text = {
                Text("Would you like to forward ${selectedBooking!!.clientName}'s booking to a partner hotel due to full capacity?")
            },
            confirmButton = {
                TextButton(onClick = {
                    // Logic to forward
                    val index = bookings.indexOf(selectedBooking!!)
                    bookings[index] = selectedBooking!!.copy(status = "Forwarded")
                    selectedBooking = null
                }) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedBooking = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun StatusDropdown(selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Text(
            "Status: $selected",
            modifier = Modifier
                .clickable { expanded = true }
                .background(Color(0xFFE0C6A7), shape = RoundedCornerShape(6.dp))
                .padding(10.dp),
            color = Color(0xFF5D4037)
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            listOf("All", "Pending", "Confirmed", "Cancelled", "Forwarded").forEach {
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
fun BookingCard(
    booking: Booking,
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
    onForward: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE6C7)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Client: ${booking.clientName}", fontWeight = FontWeight.Bold)
            Text("Room: ${booking.roomType}")
            Text("Date: ${booking.date}")
            Text("Status: ${booking.status}", fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.SpaceBetween) {
                Button(onClick = onConfirm, enabled = booking.status == "Pending") {
                    Text("Confirm")
                }
                Button(onClick = onCancel, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE57373))) {
                    Text("Cancel")
                }
                Button(onClick = onForward, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9575CD))) {
                    Text("Forward")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ManageBookingsScreenPreview() {
    ManageBookingsScreen(navController = rememberNavController())
}
