package com.william.cradleproject.ui.screens.client

import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.util.*

@Composable
fun MakeBookingsScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabTitles = listOf("Accommodation", "Conference")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        colorScheme.primaryContainer,
                        colorScheme.surface
                    )
                )
            )
            .padding(16.dp)
    ) {
        Text(
            "Book a Service",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onPrimaryContainer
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

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedTab == 0) {
            AccommodationBookingForm()
        } else {
            ConferenceBookingForm()
        }
    }
}

@Composable
fun AccommodationBookingForm() {
    val context = LocalContext.current
    var checkInDate by remember { mutableStateOf("Select Check-In Date") }
    var checkOutDate by remember { mutableStateOf("Select Check-Out Date") }
    var roomType by remember { mutableStateOf("Single") }
    var guestCount by remember { mutableStateOf(1) }
    var confirmed by remember { mutableStateOf(false) }

    val calendar = Calendar.getInstance()

    val openDatePicker: (Boolean) -> Unit = { isCheckIn ->
        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _: DatePicker, year, month, day ->
                val dateStr = "$day/${month + 1}/$year"
                if (isCheckIn) checkInDate = dateStr else checkOutDate = dateStr
            }

        DatePickerDialog(
            context,
            dateSetListener,
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = { openDatePicker(true) }) {
            Text(checkInDate)
        }

        Button(onClick = { openDatePicker(false) }) {
            Text(checkOutDate)
        }

        DropdownMenuBox(
            label = "Room Type",
            options = listOf("Single", "Double", "Suite"),
            selected = roomType,
            onSelected = { roomType = it }
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Guests: $guestCount", modifier = Modifier.weight(1f))
            IconButton(onClick = { if (guestCount > 1) guestCount-- }) {
                Text("-")
            }
            IconButton(onClick = { guestCount++ }) {
                Text("+")
            }
        }

        Button(
            onClick = { confirmed = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Confirm Booking")
        }

        if (confirmed) {
            Text("Accommodation booked!", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ConferenceBookingForm() {
    val context = LocalContext.current
    var selectedDate by remember { mutableStateOf("Select Conference Date") }
    var timeSlot by remember { mutableStateOf("Morning") }
    var attendees by remember { mutableStateOf(10) }
    var confirmed by remember { mutableStateOf(false) }

    val calendar = Calendar.getInstance()

    val openDatePicker = {
        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _: DatePicker, year, month, day ->
                selectedDate = "$day/${month + 1}/$year"
            }

        DatePickerDialog(
            context,
            dateSetListener,
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = { openDatePicker() }) {
            Text(selectedDate)
        }

        DropdownMenuBox(
            label = "Time Slot",
            options = listOf("Morning", "Afternoon", "Evening"),
            selected = timeSlot,
            onSelected = { timeSlot = it }
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Attendees: $attendees", modifier = Modifier.weight(1f))
            IconButton(onClick = { if (attendees > 1) attendees-- }) {
                Text("-")
            }
            IconButton(onClick = { attendees++ }) {
                Text("+")
            }
        }

        Button(
            onClick = { confirmed = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Confirm Booking")
        }

        if (confirmed) {
            Text("Conference booked!", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun DropdownMenuBox(label: String, options: List<String>, selected: String, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(label, fontWeight = FontWeight.Medium)
        Box {
            Button(onClick = { expanded = true }) {
                Text(selected)
            }

            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onSelected(option)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MakeBookingsScreenPreview() {
    MakeBookingsScreen(navController = rememberNavController())
}
