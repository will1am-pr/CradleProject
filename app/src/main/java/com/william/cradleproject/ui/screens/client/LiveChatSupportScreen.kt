package com.william.cradleproject.ui.screens.client

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import java.text.SimpleDateFormat
import java.util.*

data class ChatMessage(val message: String, val isUser: Boolean, val timestamp: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LiveChatSupportScreen(navController: NavController) {
    val backgroundColor = Color(0xFFF5F5F5)
    val userBubbleColor = Color(0xFFFFA726)
    val supportBubbleColor = Color(0xFFD7CCC8)

    var messageText by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<ChatMessage>() }

    fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    fun sendMessage() {
        if (messageText.isNotBlank()) {
            messages.add(ChatMessage(messageText, true, getCurrentTime()))
            messageText = ""

            // Simulate support response
            messages.add(ChatMessage("Thank you for reaching out. We'll assist you shortly.", false, getCurrentTime()))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Chat Support") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = userBubbleColor)
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp),
                reverseLayout = true
            ) {
                items(messages.reversed()) { msg ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Column(
                            modifier = Modifier
                                .background(
                                    if (msg.isUser) userBubbleColor else supportBubbleColor,
                                    shape = MaterialTheme.shapes.medium
                                )
                                .padding(10.dp)
                                .widthIn(100.dp, 280.dp)
                        ) {
                            Text(text = msg.message, color = Color.Black)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = msg.timestamp,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Light,
                                color = Color.DarkGray,
                                modifier = Modifier.align(Alignment.End)
                            )
                        }
                    }
                }
            }

            Divider()

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = messageText,
                    onValueChange = { messageText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Type a message...") }
                )
                IconButton(onClick = { sendMessage() }) {
                    Icon(Icons.Filled.Send, contentDescription = "Send")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LiveChatSupportScreenPreview() {
    LiveChatSupportScreen(navController = rememberNavController())
}
