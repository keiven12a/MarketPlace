
package com.example.marketplace

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import com.example.marketplace.data.model.Product
import com.example.marketplace.data.repository.ProductRepository
import com.example.marketplace.ui.theme.*
import com.google.firebase.auth.FirebaseAuth

data class SampleProduct(
    val name: String,
    val category: String,
    val price: String,
    val description: String,
    val id: String = "",
    val sellerId: String = ""
)

@Composable
fun MarketPlaceHomeScreen(
    onProductClick: (SampleProduct) -> Unit = {},
    onAddProductClick: () -> Unit = {},
    onFavoritesClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onMessagesClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {}
) {

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    // Firestore product states
    var firestoreProducts by remember {
        mutableStateOf<List<Product>>(emptyList())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var loadError by remember {
        mutableStateOf<String?>(null)
    }

    // Current user's saved account role
    val currentUserId = FirebaseAuth.getInstance().currentUser?.uid
    // Unread notification count
    val notificationRepository = remember {
        NotificationRepository()
    }

    var unreadNotificationCount by remember {
        mutableIntStateOf(0)
    }

// Listen for real-time notification updates
    DisposableEffect(notificationRepository, currentUserId) {

        val registration = notificationRepository.listenToNotifications(

            onNotificationsChanged = { notifications ->
                unreadNotificationCount =
                    notifications.count { !it.isRead }
            },

            onError = {
                // Keep the Home screen working if loading fails.
            }
        )

        onDispose {
            registration.remove()
        }
    }

    var userRole by remember {
        mutableStateOf<String?>(null)
    }

    val authRepository = remember {
        FirebaseAuthRepository()
    }

    // Retrieve the saved Buyer/Seller role from Firestore
    LaunchedEffect(currentUserId) {

        userRole = null

        if (currentUserId != null) {

            authRepository.getUserRole(currentUserId) { result ->

                userRole = result.getOrNull()?.lowercase()
            }
        }
    }

    // Firestore product repository
    val productRepository = remember {
        ProductRepository()
    }

    // Listen for real-time Firestore updates
    DisposableEffect(productRepository) {

        val registration = productRepository.listenToProducts(

            onProductsUpdated = { products ->

                firestoreProducts = products
                isLoading = false
                loadError = null
            },

            onError = { errorMessage ->

                loadError = errorMessage
                isLoading = false
            }
        )

        onDispose {
            registration.remove()
        }
    }

    val categories = listOf(
        "All",
        "Electronics",
        "Fashion",
        "Vehicles",
        "Furniture",
        "Books"
    )

    // Convert Firestore products to the existing screen model
    val products = firestoreProducts.map { product ->

        SampleProduct(
            name = product.name,
            category = product.category,
            price = "${product.price} ETB",
            description = product.description,
            id = product.id,
            sellerId = product.sellerId
        )
    }

    // Search and category filtering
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

            // App Heading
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

            Spacer(modifier = Modifier.height(18.dp))

            // Add Product Button - Sellers only
            if (userRole == "seller") {

                Button(
                    onClick = onAddProductClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan
                    )
                ) {
                    Text(
                        text = "+ Add Product",
                        color = MarketplaceBackground,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            // Favorites Button
            OutlinedButton(
                onClick = onFavoritesClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, NeonCyan),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = NeonCyan
                )
            ) {
                Text(
                    text = "♡ Favorites",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Messages Button
            OutlinedButton(
                onClick = onMessagesClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, NeonCyan),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = NeonCyan
                )
            ) {
                Text(
                    text = "✉ Messages",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Notifications Button
            OutlinedButton(
                onClick = onNotificationsClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, NeonCyan),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = NeonCyan
                )
            ) {
                Text(
                    text = if (unreadNotificationCount > 0) {
                        "🔔 Notifications ($unreadNotificationCount)"
                    } else {
                        "🔔 Notifications"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Profile Button
            OutlinedButton(
                onClick = onProfileClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, NeonCyan),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = NeonCyan
                )
            ) {
                Text(
                    text = "👤 My Profile",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            // Search Section
            Text(
                text = "Discover products",
                style = MaterialTheme.typography.titleLarge,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                },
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

            // Categories Section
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

            // Products Section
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

            // Loading State
            if (isLoading) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = NeonCyan
                    )
                }

                // Error State
            } else if (loadError != null) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MarketplaceSurface
                    )
                ) {
                    Text(
                        text = "Unable to load products: $loadError",
                        modifier = Modifier.padding(24.dp),
                        color = ErrorColor
                    )
                }

                // Empty State
            } else if (filteredProducts.isEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MarketplaceSurface
                    )
                ) {
                    Text(
                        text = if (products.isEmpty()) {
                            "No products available yet. Be the first to publish!"
                        } else {
                            "No products found."
                        },
                        modifier = Modifier.padding(24.dp),
                        color = SecondaryText
                    )
                }

                // Display Firestore Products
            } else {

                filteredProducts.forEach { product ->

                    ProductCard(
                        product = product,
                        onClick = {
                            onProductClick(product)
                        }
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

// Product Card
@Composable
fun ProductCard(
    product: SampleProduct,
    onClick: () -> Unit = {}
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },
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

            // Temporary Product Image Placeholder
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
