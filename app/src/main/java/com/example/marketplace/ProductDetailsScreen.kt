
package com.example.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
fun ProductDetailsScreen(
    productName: String = "Samsung Galaxy Phone",
    category: String = "Electronics",
    price: String = "15,000 ETB",
    description: String = "A quality smartphone with modern features.",
    sellerName: String = "Sample Seller",
    onContactSellerClick: () -> Unit = {},
    onBuyNowClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // Back button
        Button(
            onClick = onBackClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = MarketplaceCard,
                contentColor = NeonCyan
            )
        ) {
            Text(
                text = "< Back",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Product image placeholder
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .background(
                    MarketplaceCard,
                    RoundedCornerShape(20.dp)
                )
                .border(
                    1.dp,
                    BorderColor,
                    RoundedCornerShape(20.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "PRODUCT IMAGE",
                color = NeonCyan,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Product category
        Text(
            text = category.uppercase(),
            color = NeonCyan,
            style = MaterialTheme.typography.labelLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Product name
        Text(
            text = productName,
            color = PrimaryText,
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Product price
        Text(
            text = price,
            color = NeonCyan,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(28.dp))

        HorizontalDivider(color = BorderColor)

        Spacer(modifier = Modifier.height(20.dp))

        // Product description
        Text(
            text = "Product Description",
            color = PrimaryText,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = description,
            color = SecondaryText,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Seller information
        Text(
            text = "Seller Information",
            color = PrimaryText,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MarketplaceSurface
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                BorderColor
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = sellerName,
                    color = PrimaryText,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "MarketPlace Seller",
                    color = SecondaryText,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))


// Buy Now button
        Button(
            onClick = onBuyNowClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = NeonCyan,
                contentColor = MarketplaceBackground
            )
        ) {
            Text(
                text = "Buy Now",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        // Contact seller button
        Button(
            onClick = onContactSellerClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MarketplaceCard,
                contentColor = NeonCyan
            )
        ) {
            Text(
                text = "Contact Seller",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}
