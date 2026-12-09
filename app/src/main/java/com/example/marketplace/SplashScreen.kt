
package com.example.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marketplace.ui.theme.*
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SplashScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Marketplace logo
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                NeonCyan.copy(alpha = 0.18f),
                                ElectricPurple.copy(alpha = 0.18f)
                            )
                        ),
                        shape = RoundedCornerShape(30.dp)
                    )
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(NeonCyan, ElectricPurple)
                        ),
                        shape = RoundedCornerShape(30.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "M",
                    fontSize = 64.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = NeonCyan
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Application name
            Text(
                text = "MarketPlace",
                style = MaterialTheme.typography.displayLarge,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Application tagline
            Text(
                text = "Find what you need,",
                style = MaterialTheme.typography.bodyLarge,
                color = SecondaryText
            )

            Text(
                text = "sell what you don't.",
                style = MaterialTheme.typography.bodyLarge,
                color = NeonCyan
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Loading indicator
            CircularProgressIndicator(
                modifier = Modifier.size(30.dp),
                color = NeonCyan,
                strokeWidth = 3.dp,
                trackColor = MarketplaceCard
            )
        }

        // Bottom branding
        Text(
            text = "BUY  •  SELL  •  DISCOVER",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 38.dp),
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            color = SecondaryText
        )
    }
}
