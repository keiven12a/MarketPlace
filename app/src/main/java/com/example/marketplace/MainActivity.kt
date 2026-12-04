
package com.example.marketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.ui.unit.sp
import com.example.marketplace.ui.theme.*

data class SampleProduct(
    val name: String,
    val category: String,
    val price: String,
    val description: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MarketPlaceTheme {
                MarketPlaceNavigation()
            }
        }
    }
}

@Composable
fun MarketPlaceHomeScreen() {

    var searchText by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = listOf(
        "All",
        "Electronics",
        "Fashion",
        "Vehicles",
        "Furniture",
        "Books"
    )

    val products = listOf(
        SampleProduct(
            "Samsung Galaxy Phone",
            "Electronics",
            "15,000 ETB",
            "A quality smartphone"
        ),
        SampleProduct(
            "Men's Casual Shirt",
            "Fashion",
            "850 ETB",
            "Comfortable casual shirt"
        ),
        SampleProduct(
            "Office Chair",
            "Furniture",
            "3,500 ETB",
            "Comfortable office chair"
        ),
        SampleProduct(
            "Programming Book",
            "Books",
            "650 ETB",
            "Learn programming"
        ),
        SampleProduct(
            "Mountain Bicycle",
            "Vehicles",
            "12,000 ETB",
            "A bicycle for everyday use"
        ),
        SampleProduct(
            "Wireless Headphones",
            "Electronics",
            "2,500 ETB",
            "High quality wireless headphones"
        ),
        SampleProduct(
            "School Backpack",
            "Fashion",
            "1,200 ETB",
            "Durable everyday backpack"
        ),
        SampleProduct(
            "Wooden Table",
            "Furniture",
            "4,500 ETB",
            "Strong wooden table"
        ),
        SampleProduct(
            "Java Programming",
            "Books",
            "900 ETB",
            "Learn Java programming"
        ),
        SampleProduct(
            "Smart Watch",
            "Electronics",
            "3,800 ETB",
            "Modern smart watch"
        )
    )

    // Keep the original search and category filtering.
    val filteredProducts = products.filter { product ->
        val matchesSearch =
            product.name.contains(searchText, ignoreCase = true)

        val matchesCategory =
            selectedCategory == "All" ||
                    product.category == selectedCategory

        matchesSearch && matchesCategory
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MarketplaceBackground
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 20.dp)
        ) {

            // App heading
            Text(
                text = "MARKETPLACE",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp,
                color = NeonCyan
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "MarketPlace",
                style = MaterialTheme.typography.displayLarge,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Find what you need, sell what you don't.",
                style = MaterialTheme.typography.bodyMedium,
                color = SecondaryText
            )

            Spacer(modifier = Modifier.height(26.dp))

            // Search section
            Text(
                text = "Discover products",
                style = MaterialTheme.typography.titleLarge,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        text = "Search products...",
                        color = SecondaryText
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NeonCyan,
                    unfocusedBorderColor = BorderColor,
                    focusedTextColor = PrimaryText,
                    unfocusedTextColor = PrimaryText,
                    cursorColor = NeonCyan,
                    focusedContainerColor = MarketplaceSurface,
                    unfocusedContainerColor = MarketplaceSurface
                )
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Categories section
            Text(
                text = "Categories",
                style = MaterialTheme.typography.titleLarge,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.horizontalScroll(
                    rememberScrollState()
                ),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                categories.forEach { category ->

                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = category
                        },
                        label = {
                            Text(
                                text = category,
                                fontWeight = FontWeight.SemiBold
                            )
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor =
                                NeonCyan.copy(alpha = 0.15f),
                            selectedLabelColor = NeonCyan,
                            containerColor = MarketplaceCard,
                            labelColor = SecondaryText
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Products section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Available Products",
                    style = MaterialTheme.typography.titleLarge,
                    color = PrimaryText
                )

                Text(
                    text = "${filteredProducts.size} items",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NeonCyan
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (filteredProducts.isEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MarketplaceSurface
                    )
                ) {
                    Text(
                        text = "No products found.",
                        modifier = Modifier.padding(24.dp),
                        color = SecondaryText
                    )
                }

            } else {

                filteredProducts.forEach { product ->

                    ProductCard(product = product)

                    Spacer(modifier = Modifier.height(14.dp))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ProductCard(product: SampleProduct) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MarketplaceSurface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = BorderColor
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Temporary product image placeholder
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .background(
                        color = MarketplaceCard,
                        shape = RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "IMAGE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = NeonCyan
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryText
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.category,
                    style = MaterialTheme.typography.labelMedium,
                    color = NeonCyan
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = SecondaryText
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = product.price,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan
                )
            }
        }
    }
}
