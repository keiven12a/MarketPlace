
package com.example.marketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import com.example.marketplace.ui.theme.MarketPlaceTheme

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
                MarketPlaceHomeScreen()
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



    val filteredProducts = products.filter { product ->
        val matchesSearch =
            product.name.contains(searchText, ignoreCase = true)

        val matchesCategory =
            selectedCategory == "All" ||
                    product.category == selectedCategory

        matchesSearch && matchesCategory
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // Application title
            Text(
                text = "MarketPlace",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Find what you need, sell what you don't.",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Search bar
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Search products...")
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Categories section
            Text(
                text = "Categories",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.horizontalScroll(
                    rememberScrollState()
                ),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->

                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = category
                        },
                        label = {
                            Text(category)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Products section
            Text(
                text = "Available Products",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (filteredProducts.isEmpty()) {

                Text(
                    text = "No products found.",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            } else {

                filteredProducts.forEach { product ->

                    ProductCard(product = product)

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: SampleProduct) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Temporary product image placeholder
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant,
                        RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Image",
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = product.name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = product.category,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = product.description,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.price,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
