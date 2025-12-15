package com.william.cradleproject.ui.screens.admin

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.google.maps.android.compose.*
import java.time.LocalDate

data class StaffShift(
    val name: String,
    val department: String,
    val date: LocalDate,
    val onShift: Boolean,
    val location: LatLng
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewStaffScheduleScreen(navController: NavController) {
    val today = LocalDate.now()
    val shifts = remember {
        listOf(
            StaffShift("Alice", "Housekeeping", today, true, LatLng(2.2785, 35.7884)),
            StaffShift("Brian", "Kitchen", today, false, LatLng(2.2851, 35.7903)),
            StaffShift("Caroline", "Reception", today, true, LatLng(2.2799, 35.7832)),
        )
    }

    var selectedDept by remember { mutableStateOf("All") }

    val departments = listOf("All", "Housekeeping", "Kitchen", "Reception")
    val filteredShifts = shifts.filter {
        selectedDept == "All" || it.department == selectedDept
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Staff Schedule", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Today's Shifts", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                FilterDropdown(selectedDept, departments) {
                    selectedDept = it
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn {
                items(filteredShifts) { shift ->
                    StaffShiftCard(shift)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Live Shift Map", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            LiveShiftTrackingMap(staffShifts = filteredShifts)
        }
    }
}

@Composable
fun FilterDropdown(selected: String, options: List<String>, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Icon(Icons.Default.FilterList, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(selected)
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelected(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun StaffShiftCard(shift: StaffShift) {
    val bgColor = if (shift.onShift) Color(0xFFD7FFD9) else Color(0xFFFFE0E0)
    val statusColor = if (shift.onShift) Color(0xFF2E7D32) else Color(0xFFD32F2F)
    val status = if (shift.onShift) "On Shift" else "Off Shift"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(shift.name, fontWeight = FontWeight.Bold)
            Text("Department: ${shift.department}")
            Text("Date: ${shift.date}")
            Text(status, color = statusColor, fontWeight = FontWeight.Medium)
        }
    }
}

@SuppressLint("MissingPermission")
@Composable
fun LiveShiftTrackingMap(staffShifts: List<StaffShift>) {
    val cameraPosition = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(staffShifts.firstOrNull()?.location ?: LatLng(2.28, 35.79), 13f)
    }

    GoogleMap(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .padding(top = 8.dp),
        cameraPositionState = cameraPosition
    ) {
        staffShifts.filter { it.onShift }.forEach {
            Marker(
                state = MarkerState(position = it.location),
                title = it.name,
                snippet = "Dept: ${it.department}"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ViewStaffScheduleScreenPreview() {
    ViewStaffScheduleScreen(navController = rememberNavController())
}
