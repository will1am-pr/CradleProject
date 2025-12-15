package com.william.cradleproject.ui.screens.client

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun ClientDashboardScreen(navController: NavController){


}

@Preview(showBackground = true)
@Composable
fun ClientDashboardScreenPreview() {
    ClientDashboardScreen(navController = rememberNavController())
}