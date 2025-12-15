package com.william.cradleproject.ui.screens.staff

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestAdvanceScreen(navController: NavController) {
    var advanceType by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var repaymentMethod by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Request Advance", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6D4C41))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Fill in the advance request details below:",
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                color = Color.Gray
            )

            // Advance type dropdown
            ExposedDropdownMenuBox(
                expanded = advanceType.isNotEmpty(),
                onExpandedChange = {
                    advanceType = if (advanceType.isNotEmpty()) "" else "Select"
                }
            ) {
                OutlinedTextField(
                    value = advanceType,
                    onValueChange = {},
                    label = { Text("Advance Type") },
                    readOnly = true,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = advanceType.isNotEmpty())
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF6D4C41),
                        unfocusedBorderColor = Color.Gray
                    )
                )
                ExposedDropdownMenu(
                    expanded = advanceType.isNotEmpty(),
                    onDismissRequest = { advanceType = "" }
                ) {
                    listOf("Salary Advance", "Emergency Advance").forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = { advanceType = option }
                        )
                    }
                }
            }

            // Amount field
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount Requested (KES)") },
                modifier = Modifier.fillMaxWidth()
            )

            // Reason field
            OutlinedTextField(
                value = reason,
                onValueChange = { reason = it },
                label = { Text("Reason for Advance") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                maxLines = 4
            )

            // Repayment method dropdown
            ExposedDropdownMenuBox(
                expanded = repaymentMethod.isNotEmpty(),
                onExpandedChange = {
                    repaymentMethod = if (repaymentMethod.isNotEmpty()) "" else "Select"
                }
            ) {
                OutlinedTextField(
                    value = repaymentMethod,
                    onValueChange = {},
                    label = { Text("Repayment Method") },
                    readOnly = true,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = repaymentMethod.isNotEmpty())
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF6D4C41),
                        unfocusedBorderColor = Color.Gray
                    )
                )
                ExposedDropdownMenu(
                    expanded = repaymentMethod.isNotEmpty(),
                    onDismissRequest = { repaymentMethod = "" }
                ) {
                    listOf("Deduct from next salary", "Spread over 2 months", "Spread over 3 months").forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = { repaymentMethod = option }
                        )
                    }
                }
            }

            // Preview summary
            if (amount.isNotBlank() && advanceType.isNotBlank() && repaymentMethod.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Request Summary", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text("Advance Type: $advanceType")
                        Text("Amount: KES $amount")
                        Text("Repayment: $repaymentMethod")
                        if (reason.isNotBlank()) {
                            Text("Reason: $reason")
                        }
                    }
                }
            }

            // Submit button
            Button(
                onClick = {
                    // TODO: Submit advance request to backend/DB
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Submit Advance Request", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RequestAdvanceScreenPreview() {
    RequestAdvanceScreen(navController = rememberNavController())
}
