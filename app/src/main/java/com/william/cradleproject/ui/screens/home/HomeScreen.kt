package com.william.cradleproject.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.william.cradleproject.R

enum class UserRole {
    GUEST,
    STAFF,
    ADMIN
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, userRole: UserRole) {
    val backgroundColor = Color(0xFFF8F4EF)
    val accentColor = Color(0xFF6D4C41)

    Scaffold(
        containerColor = backgroundColor,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.app_name),
                        color = accentColor
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = accentColor
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFFF1D0)
                )
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFFFFE6C7)) {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("about") },
                    icon = {
                        Icon(
                            painter = painterResource(id = R.drawable.info),
                            contentDescription = stringResource(id = R.string.about),
                            tint = accentColor
                        )
                    },
                    label = { Text(stringResource(id = R.string.about), color = accentColor) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("admin_dashboard") },
                    icon = {
                        Icon(
                            painter = painterResource(id = R.drawable.admin),
                            contentDescription = "Admin Dashboard",
                            tint = accentColor
                        )
                    },
                    label = { Text("Admin", color = accentColor) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("client_dashboard") },
                    icon = {
                        Icon(
                            painter = painterResource(id = R.drawable.client),
                            contentDescription = "Client Dashboard",
                            tint = accentColor
                        )
                    },
                    label = { Text("Client", color = accentColor) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("staff_dashboard") },
                    icon = {
                        Icon(
                            painter = painterResource(id = R.drawable.staff),
                            contentDescription = "Staff Dashboard",
                            tint = accentColor
                        )
                    },
                    label = { Text("Staff", color = accentColor) }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .background(backgroundColor)
        ) {
            Text(
                text = stringResource(R.string.welcome),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(R.string.catch_phrase),
                fontSize = 16.sp,
                color = Color(0xFF795548)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = stringResource(R.string.quick_services),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF5D4037)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    ServiceCard(
                        title = stringResource(R.string.room_service),
                        iconRes = R.drawable.roomservice
                    ) {
                        navController.navigate("room_service")
                    }
                }
                item {
                    ServiceCard(
                        title = stringResource(R.string.dining),
                        iconRes = R.drawable.food
                    ) {
                        navController.navigate("dining")
                    }
                }
                item {
                    ServiceCard(
                        title = stringResource(R.string.events),
                        iconRes = R.drawable.event
                    ) {
                        navController.navigate("events")
                    }
                }
            }
        }
    }
}

@Composable
fun ServiceCard(title: String, iconRes: Int, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .size(140.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = title,
                tint = Color(0xFF795548),
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(navController = rememberNavController(), userRole = UserRole.GUEST)
}
