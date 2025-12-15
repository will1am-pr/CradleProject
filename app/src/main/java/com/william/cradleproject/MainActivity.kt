package com.william.cradleproject

import AppNavHost
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.william.cradleproject.ui.screens.home.UserRole
import com.william.cradleproject.ui.theme.CradleProjectTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CradleProjectTheme {
                var selectedRole by remember { mutableStateOf(UserRole.GUEST) }

                Column(modifier = Modifier.fillMaxSize()) {
                    RoleSelector(selectedRole) { selectedRole = it }
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AppNavHost(userRole = selectedRole)
                    }
                }
            }
        }
    }
}

@Composable
fun RoleSelector(selectedRole: UserRole, onRoleChange: (UserRole) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        UserRole.values().forEach { role ->
            Button(
                onClick = { onRoleChange(role) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (role == selectedRole) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                )
            ) {
                Text(role.name)
            }
        }
    }
}
