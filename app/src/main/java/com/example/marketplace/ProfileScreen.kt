
package com.example.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marketplace.ui.theme.*

@Composable
fun ProfileScreen(
    userName: String = "MarketPlace User",
    userEmail: String = "user@example.com",
    onEditProfileClick: () -> Unit = {},
    onMyListingsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // Back button
        OutlinedButton(
            onClick = onBackClick,
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = NeonCyan
            )
        ) {
            Text("← Back")
        }

        Spacer(modifier = Modifier.height(16.dp))

// Screen heading
        Text(
            text = "My Profile",
            style = MaterialTheme.typography.headlineLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Profile header
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MarketplaceSurface
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                BorderColor
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // Avatar placeholder
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(
                            NeonCyan.copy(alpha = 0.15f),
                            CircleShape
                        )
                        .border(
                            2.dp,
                            NeonCyan,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userName
                            .firstOrNull()
                            ?.uppercase() ?: "U",
                        fontSize = 40.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonCyan
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = userName,
                    style = MaterialTheme.typography.titleLarge,
                    color = PrimaryText
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = userEmail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SecondaryText
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Buyer & Seller",
                    color = NeonCyan,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Account section
        Text(
            text = "Account",
            style = MaterialTheme.typography.titleLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileMenuItem(
            title = "Edit Profile",
            description = "Update your personal information",
            onClick = onEditProfileClick
        )

        ProfileMenuItem(
            title = "My Listings",
            description = "Manage your published products",
            onClick = onMyListingsClick
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Preferences section
        Text(
            text = "Preferences",
            style = MaterialTheme.typography.titleLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileMenuItem(
            title = "Settings",
            description = "Manage your app preferences",
            onClick = onSettingsClick
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Logout button
        OutlinedButton(
            onClick = onLogoutClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = ErrorColor
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                ErrorColor
            )
        ) {
            Text(
                text = "Log Out",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Footer
        Text(
            text = "MarketPlace",
            modifier = Modifier.fillMaxWidth(),
            color = SecondaryText,
            fontSize = 12.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

@Composable
private fun ProfileMenuItem(
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MarketplaceSurface
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            BorderColor
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    color = PrimaryText,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = description,
                    color = SecondaryText,
                    fontSize = 12.sp
                )
            }

            Text(
                text = ">",
                color = NeonCyan,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
