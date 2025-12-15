package com.william.cradleproject.ui.screens.client

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class RewardTier(
    val name: String,
    val pointsRequired: Int,
    val benefits: String,
    val color: Color
)

data class RedeemableReward(
    val name: String,
    val cost: Int
)

val tiers = listOf(
    RewardTier("Bronze", 1500, "5% discount on restaurant & bar services", Color(0xFFCD7F32)),
    RewardTier("Silver", 2300, "10% discount + 1 free dessert/month", Color(0xFFC0C0C0)),
    RewardTier("Gold", 3400, "15% discount + room upgrade eligibility", Color(0xFFFFD700)),
    RewardTier("Platinum", 5000, "25% discount + VIP concierge service", Color(0xFFE5E4E2))
)

val redeemableRewards = listOf(
    RedeemableReward("Free Mocktail", 300),
    RedeemableReward("Late Checkout", 800),
    RedeemableReward("Room Upgrade Voucher", 1200),
    RedeemableReward("Dinner for Two", 2200)
)

@Composable
fun LoyaltyRewardsScreen(navController: NavController) {
    var userPoints by remember { mutableStateOf(2780) }
    var snackbarMessage by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    val currentTier = tiers.lastOrNull { userPoints >= it.pointsRequired } ?: tiers.first()

    val progress by animateFloatAsState(
        targetValue = userPoints.toFloat() / currentTier.pointsRequired.toFloat().coerceAtLeast(1f),
        label = "progress"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFFFAF3E0), Color(0xFFE0C097))
                )
            )
            .padding(16.dp)
    ) {
        Text("Loyalty Rewards Program", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color(0xFF6D4C41))
        Spacer(modifier = Modifier.height(12.dp))

        Text("Current Tier: ${currentTier.name}", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
        Text("Points: $userPoints", fontSize = 14.sp, color = Color.DarkGray)

        Spacer(modifier = Modifier.height(10.dp))
        LinearProgressIndicator(
            progress = progress.coerceIn(0f, 1f),
            color = currentTier.color,
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp))
        )

        Spacer(modifier = Modifier.height(24.dp))
        Text("Redeem Your Points", fontWeight = FontWeight.Medium, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))

        redeemableRewards.forEach { reward ->
            RedeemCard(
                reward = reward,
                userPoints = userPoints,
                onRedeem = {
                    if (userPoints >= reward.cost) {
                        userPoints -= reward.cost
                        snackbarMessage = "You successfully redeemed: ${reward.name}"
                    } else {
                        snackbarMessage = "Not enough points to redeem: ${reward.name}"
                    }

                    scope.launch {
                        delay(2000)
                        snackbarMessage = ""
                    }
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("🎯 Future UI Upgrade Ideas", fontWeight = FontWeight.SemiBold, fontSize = 18.sp, color = Color(0xFF6D4C41))
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "• Animated reward reveal\n" +
                    "• Redeem history and e-receipts\n" +
                    "• QR-based scanning for reward claim\n" +
                    "• Geo-fenced reward suggestions\n" +
                    "• AR-enhanced tier badges\n" +
                    "• Real-time redemption leaderboard\n" +
                    "• Limited-time reward challenges",
            fontSize = 14.sp
        )

        if (snackbarMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(snackbarMessage, color = Color(0xFF388E3C), fontSize = 14.sp)
        }
    }
}

@Composable
fun RedeemCard(reward: RedeemableReward, userPoints: Int, onRedeem: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(reward.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("${reward.cost} points", fontSize = 14.sp, color = Color.Gray)
            }

            Button(
                onClick = { onRedeem() },
                enabled = userPoints >= reward.cost
            ) {
                Text("Redeem")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoyaltyRewardsScreenPreview() {
    LoyaltyRewardsScreen(navController = rememberNavController())
}
