package com.william.cradleproject.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.patrykandpatrick.vico.compose.chart.bar.BarChart
import com.patrykandpatrick.vico.compose.chart.bar.rememberBarChartData
import com.patrykandpatrick.vico.core.entry.ChartEntryModelProducer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceAnalyticsScreen(navController: NavController) {
    val services = listOf("Room Service", "Spa", "Laundry", "Dining")
    val requests = listOf(120f, 75f, 50f, 90f)
    val satisfactionRatings = listOf(4.5f, 4.2f, 3.8f, 4.6f)

    val requestModel = remember {
        ChartEntryModelProducer(requests.mapIndexed { i, v -> i.toFloat() to v })
    }

    val satisfactionModel = remember {
        ChartEntryModelProducer(satisfactionRatings.mapIndexed { i, v -> i.toFloat() to v })
    }

    val backgroundColor = Color(0xFFF5F5F5)
    val primary = Color(0xFF6D4C41)
    val accent = Color(0xFFFFA726)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Service Analytics", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = accent)
            )
        },
        containerColor = backgroundColor
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Most Requested Services", fontSize = 18.sp, color = primary)

            Spacer(Modifier.height(12.dp))

            BarChart(
                chart = rememberBarChartData(
                    entries = requests.mapIndexed { i, value -> i to value },
                    labels = services
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )

            Spacer(Modifier.height(24.dp))

            Text("Service Satisfaction Ratings", fontSize = 18.sp, color = primary)

            Spacer(Modifier.height(12.dp))

            BarChart(
                chart = rememberBarChartData(
                    entries = satisfactionRatings.mapIndexed { i, value -> i to value },
                    labels = services
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ServiceAnalyticsScreenPreview() {
    ServiceAnalyticsScreen(navController = rememberNavController())
}
