
package com.example.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.marketplace.ui.theme.*

@Composable
fun FavoritesScreen(
    onBackClick: () -> Unit = {}
) {

    // Temporary sample favorites
    var favoriteProducts by remember {
        mutableStateOf(
            listOf(
                SampleProduct(
                    "Samsung Galaxy Phone",
                    "Electronics",
                    "15,000 ETB",
                    "A quality smartphone"
                ),
                SampleProduct(
                    "Wireless Headphones",
                    "Electronics",
                    "2,500 ETB",
                    "High quality wireless headphones"
                ),
                SampleProduct(
                    "Mountain Bicycle",
                    "Vehicles",
                    "12,000 ETB",
                    "A bicycle for everyday use"
                )
            )
        )
    }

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
            text = "My Favorites",
            style = MaterialTheme.typography.headlineLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Your saved products in one place.",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Favorites count
        Text(
            text = "${favoriteProducts.size} Saved Products",
            style = MaterialTheme.typography.titleMedium,
            color = NeonCyan
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Empty state
        if (favoriteProducts.isEmpty()) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MarketplaceSurface
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "No Favorites Yet",
                        style = MaterialTheme.typography.titleLarge,
                        color = PrimaryText
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Products you save will appear here.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SecondaryText
                    )
                }
            }

        } else {

            // Display favorite products
            favoriteProducts.forEach { product ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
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
                            .padding(16.dp)
                    ) {

                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = PrimaryText
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = product.category,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SecondaryText
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = product.price,
                            style = MaterialTheme.typography.titleMedium,
                            color = NeonCyan,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedButton(
                            onClick = {
                                favoriteProducts =
                                    favoriteProducts.filterNot {
                                        it == product
                                    }
                            },
                            modifier = Modifier.align(Alignment.End),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = ErrorColor
                            )
                        ) {
                            Text("Remove from Favorites")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}
