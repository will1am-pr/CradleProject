package com.william.cradleproject.ui.screens.admin.delivery

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition.Center.position
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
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
import com.google.maps.android.compose.*
import com.patrykandpatrick.vico.compose.style.ChartStyle.Marker

// Data class for Delivery Staff
data class DeliveryStaff(
    val id: String,
    val name: String,
    val phone: String,
    val status: String,
    val latitude: Double,
    val longitude: Double
)

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageDeliveryStaffScreen(navController: NavController) {
    val staffList = remember {
        listOf(
            DeliveryStaff("ST001", "James Otieno", "0712345678", "Available", 1.2921, 36.8219),
            DeliveryStaff("ST002", "Mary Njeri", "0700112233", "On Delivery", 1.2951, 36.8235),
            DeliveryStaff("ST003", "John Kamau", "0711998877", "Offline", 1.2911, 36.8252)
        )
    }

    var searchQuery by remember { mutableStateOf("") }
    val filteredList = staffList.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }

    val accentColor = Color(0xFF8D6E63)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manage Delivery Staff", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = accentColor)
            )
        }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search Staff") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredList) { staff ->
                    DeliveryStaffCard(staff)
                }
            }
        }
    }
}

@Composable
fun DeliveryStaffCard(staff: DeliveryStaff) {
    val statusColor = when (staff.status) {
        "Available" -> Color(0xFF66BB6A)
        "On Delivery" -> Color(0xFFFFA726)
        else -> Color.LightGray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Open profile or chat */ },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(staff.name, fontWeight = FontWeight.Bold)
                Text(staff.status, color = statusColor)
            }
            Text("Phone: ${staff.phone}", fontSize = 13.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Live Location:", fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .padding(top = 4.dp)) {
                StaffMapView(lat = staff.latitude, lon = staff.longitude)
            }
        }
    }
}

@Composable
fun StaffMapView(lat: Double, lon: Double) {
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPositionState().position.copy(target = LatLng(lat, lon), zoom = 14f)
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = MarkerState(position = LatLng(lat, lon)),
            title = "Delivery Staff Location",
            icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ManageDeliveryStaffScreenPreview() {
    ManageDeliveryStaffScreen(navController = rememberNavController())
}
