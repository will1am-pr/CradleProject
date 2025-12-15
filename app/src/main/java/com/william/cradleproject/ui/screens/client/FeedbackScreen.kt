package com.william.cradleproject.ui.screens.client

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackScreen(navController: NavController) {
   val backgroundColor = Color(0xFFFFF8F5)
   val accentColor = Color(0xFF6D4C41)
   val buttonColor = Color(0xFFFFA726)

   var feedbackText by remember { mutableStateOf("") }
   var selectedRating by remember { mutableStateOf(0) }
   var imageUri by remember { mutableStateOf<Uri?>(null) }
   var isSubmitted by remember { mutableStateOf(false) }

   val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
      imageUri = uri
   }

   Scaffold(
      containerColor = backgroundColor,
      topBar = {
         TopAppBar(
            title = { Text("Feedback", color = Color.White) },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = buttonColor)
         )
      }
   ) { paddingValues ->
      Column(
         modifier = Modifier
            .padding(paddingValues)
            .padding(16.dp)
            .fillMaxSize()
      ) {
         Text("How was your experience?", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = accentColor)

         Spacer(modifier = Modifier.height(12.dp))

         OutlinedTextField(
            value = feedbackText,
            onValueChange = { feedbackText = it },
            label = { Text("Share your thoughts...") },
            modifier = Modifier
               .fillMaxWidth()
               .height(140.dp),
            maxLines = 5
         )

         Spacer(modifier = Modifier.height(16.dp))

         Text("Rate the service:", fontWeight = FontWeight.Medium)

         Row(verticalAlignment = Alignment.CenterVertically) {
            for (i in 1..5) {
               Icon(
                  imageVector = if (i <= selectedRating) Icons.Default.Star else Icons.Default.StarBorder,
                  contentDescription = "Star $i",
                  tint = Color(0xFFFFC107),
                  modifier = Modifier
                     .size(32.dp)
                     .clickable { selectedRating = i }
               )
            }
         }

         Spacer(modifier = Modifier.height(16.dp))

         Button(
            onClick = { imagePicker.launch("image/*") },
            colors = ButtonDefaults.buttonColors(containerColor = accentColor)
         ) {
            Text("Attach Photo (optional)")
         }

         imageUri?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Image(
               painter = rememberAsyncImagePainter(it),
               contentDescription = null,
               modifier = Modifier
                  .fillMaxWidth()
                  .height(180.dp),
               contentScale = ContentScale.Crop
            )
         }

         Spacer(modifier = Modifier.height(24.dp))

         Button(
            onClick = {
               isSubmitted = true
               feedbackText = ""
               selectedRating = 0
               imageUri = null
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
         ) {
            Text("Submit Feedback")
         }

         if (isSubmitted) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
               "Thank you for your feedback!",
               color = Color(0xFF388E3C),
               fontWeight = FontWeight.SemiBold
            )
         }
      }
   }
}

@Preview(showBackground = true)
@Composable
fun FeedbackScreenPreview() {
   FeedbackScreen(navController = rememberNavController())
}
