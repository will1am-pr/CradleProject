package com.william.cradleproject.ui.screens.about

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.william.cradleproject.R
import com.william.cradleproject.navigation.ROUT_HOME

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    val desertBackground = Color(0xFFFBEEDC)
    val accentColor = Color(0xFFB05B3B)

    Scaffold(
        containerColor = desertBackground,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.about_us), color = accentColor) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = stringResource(id = R.string.back),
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
                    onClick = { navController.navigate(ROUT_HOME) },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = stringResource(id = R.string.home),
                            tint = accentColor
                        )
                    },
                    label = { Text(stringResource(id = R.string.home), color = accentColor) }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { /* Already here */ },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = stringResource(id = R.string.about),
                            tint = accentColor
                        )
                    },
                    label = { Text(stringResource(id = R.string.about), color = accentColor) }
                )
            }
        }
    ) { innerPadding ->
        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(24.dp)
                .fillMaxSize()
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.Start
        ) {
            AnimatedVisibility(visible = true, enter = fadeIn()) {
                Column {
                    Text(
                        text = stringResource(id = R.string.overview_title),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    InfoItem(
                        title = stringResource(id = R.string.main_property),
                        content = stringResource(id = R.string.main_property_content),
                        accentColor = accentColor
                    )

                    InfoItem(
                        title = stringResource(id = R.string.other_property),
                        content = stringResource(id = R.string.other_property_content),
                        accentColor = accentColor
                    )

                    InfoItem(
                        title = stringResource(id = R.string.upcoming_project),
                        content = stringResource(id = R.string.upcoming_project_content),
                        accentColor = accentColor
                    )

                    InfoItem(
                        title = stringResource(id = R.string.leadership),
                        content = stringResource(id = R.string.leadership_content),
                        accentColor = accentColor
                    )

                    InfoItem(
                        title = stringResource(id = R.string.establishment),
                        content = stringResource(id = R.string.establishment_content),
                        accentColor = accentColor
                    )

                    InfoItem(
                        title = stringResource(id = R.string.sustainability),
                        content = stringResource(id = R.string.sustainability_content),
                        accentColor = accentColor
                    )

                    InfoItem(
                        title = stringResource(id = R.string.activities),
                        content = stringResource(id = R.string.activities_content),
                        accentColor = accentColor
                    )
                }
            }
        }
    }
}

@Composable
fun InfoItem(title: String, content: String, accentColor: Color) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            color = accentColor
        )
        Text(
            text = content,
            fontSize = 16.sp,
            color = Color(0xFF3B2F2F)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AboutScreenPreview() {
    AboutScreen(navController = rememberNavController())
}
