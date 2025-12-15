package com.william.cradleproject.ui.screens.splash

import android.os.Handler
import android.os.Looper
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.william.cradleproject.R

@Composable
fun SplashScreen(navController: NavController) {
    val backgroundColor = Color(0xFFF8F4EF) // Cradle-themed background
    val accentColor = Color(0xFF6D4C41) // Rich earthy accent

    var visible by remember { mutableStateOf(false) }

    // Show splash for 2.5 seconds before navigating
    LaunchedEffect(Unit) {
        visible = true
        Handler(Looper.getMainLooper()).postDelayed({
            navController.navigate("login") {
                popUpTo("splash") { inclusive = true }
            }
        }, 2500)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.cradlelogo), // Replace with actual logo
                contentDescription = "Cradle Hotels Logo",
                modifier = Modifier
                    .size(160.dp)
                    .padding(12.dp)
                    .height(400.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            AnimatedVisibility(visible = visible, enter = fadeIn()) {
                Text(
                    text = "Welcome to Cradle Hotels",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(navController = rememberNavController())
}
