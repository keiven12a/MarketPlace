
package com.example.marketplace

import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.marketplace.data.model.Product
import com.example.marketplace.data.repository.ProductRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@Composable
fun MarketPlaceNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // 1. Splash Screen
        composable("splash") {

            SplashScreen()

            LaunchedEffect(Unit) {

                delay(3.seconds)

                val auth = FirebaseAuth.getInstance()
                val currentUser = auth.currentUser

                if (currentUser == null) {

                    navController.navigate("login") {
                        popUpTo("splash") {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }

                } else {

                    val authRepository = FirebaseAuthRepository()

                    authRepository.getUserRole(currentUser.uid) { result ->

                        val role = result.getOrNull()

                        val destination =
                            if (role == "buyer" || role == "seller") {
                                "home"
                            } else {
                                auth.signOut()
                                "login"
                            }

                        navController.navigate(destination) {
                            popUpTo("splash") {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                }
            }
        }

        // 2. Login Screen
        composable("login") {

            LoginScreen(
                onLoginClick = {
                    navController.navigate("home") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate("register")
                },
                onForgotPasswordClick = {
                    navController.navigate("forgot_password")
                }
            )
        }

        // 3. Registration Screen
        composable("register") {

            RegistrationScreen(
                onRegisterClick = {
                    navController.navigate("home") {
                        popUpTo("register") {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        // 4. Forgot Password Screen
        composable("forgot_password") {

            ForgotPasswordScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 5. Home Screen
        composable("home") {

            MarketPlaceHomeScreen(

                onProductClick = { product ->

                    val route = "product_details/" +
                            "${Uri.encode(product.id)}/" +
                            "${Uri.encode(product.sellerId)}/" +
                            "${Uri.encode(product.name)}/" +
                            "${Uri.encode(product.category)}/" +
                            "${Uri.encode(product.price)}/" +
                            "${Uri.encode(product.description)}"

                    navController.navigate(route)
                },

                onAddProductClick = {
                    navController.navigate("add_product")
                },

                onFavoritesClick = {
                    navController.navigate("favorites")
                },

                onProfileClick = {
                    navController.navigate("profile")
                },

                onMessagesClick = {
                    navController.navigate("messages")
                },

                onNotificationsClick = {
                    navController.navigate("notifications")
                }
            )
        }

        // 6. Product Details Screen
        composable(
            route = "product_details/{productId}/{sellerId}/{productName}/{category}/{price}/{description}",

            arguments = listOf(
                navArgument("productId") {
                    type = NavType.StringType
                },
                navArgument("sellerId") {
                    type = NavType.StringType
                },
                navArgument("productName") {
                    type = NavType.StringType
                },
                navArgument("category") {
                    type = NavType.StringType
                },
                navArgument("price") {
                    type = NavType.StringType
                },
                navArgument("description") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val productId =
                backStackEntry.arguments?.getString("productId") ?: ""

            val sellerId =
                backStackEntry.arguments?.getString("sellerId") ?: ""

            val productName =
                backStackEntry.arguments?.getString("productName")
                    ?: "Unknown Product"

            val category =
                backStackEntry.arguments?.getString("category")
                    ?: "Other"

            val price =
                backStackEntry.arguments?.getString("price")
                    ?: "Price unavailable"

            val description =
                backStackEntry.arguments?.getString("description")
                    ?: "No description available."

            val context = LocalContext.current

            val chatRepository = remember {
                ChatRepository()
            }

            ProductDetailsScreen(
                productName = productName,
                category = category,
                price = price,
                description = description,
                onBuyNowClick = {
                    navController.navigate(
                        "checkout/" +
                                "${Uri.encode(productId)}/" +
                                "${Uri.encode(sellerId)}/" +
                                "${Uri.encode(productName)}/" +
                                "${Uri.encode(price)}"
                    )
                },

                onBackClick = {
                    navController.popBackStack()
                },

                onContactSellerClick = {

                    chatRepository.getOrCreateConversation(
                        productId = productId,
                        sellerId = sellerId,
                        productName = productName,

                        onSuccess = { conversationId ->

                            navController.navigate(
                                "chat/" +
                                        "${Uri.encode(conversationId)}/" +
                                        "${Uri.encode(productName)}"
                            )
                        },

                        onError = { exception ->

                            Toast.makeText(
                                context,
                                exception.localizedMessage
                                    ?: "Unable to open conversation.",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    )
                }
            )
        }



// Checkout Screen
        composable(
            route = "checkout/{productId}/{sellerId}/{productName}/{price}",
            arguments = listOf(
                navArgument("productId") {
                    type = NavType.StringType
                },
                navArgument("sellerId") {
                    type = NavType.StringType
                },
                navArgument("productName") {
                    type = NavType.StringType
                },
                navArgument("price") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val productId =
                backStackEntry.arguments?.getString("productId") ?: ""

            val sellerId =
                backStackEntry.arguments?.getString("sellerId") ?: ""

            val productName =
                backStackEntry.arguments?.getString("productName") ?: "Product"

            val price =
                backStackEntry.arguments?.getString("price") ?: "Price unavailable"

            val productRepository = remember {
                ProductRepository()
            }

            CheckoutScreen(
                productId = productId,
                sellerId = sellerId,
                productName = productName,
                price = price,

                onBackClick = {
                    navController.popBackStack()
                },

                onPaymentConfirm = { paymentMethod ->

                    productRepository.purchaseProduct(
                        productId = productId,
                        sellerId = sellerId,
                        paymentMethod = paymentMethod,

                        onSuccess = { orderId ->

                            Toast.makeText(
                                navController.context,
                                "Demo purchase successful! Order ID: $orderId",
                                Toast.LENGTH_LONG
                            ).show()

                            navController.navigate("home") {
                                popUpTo("home") {
                                    inclusive = false
                                }
                                launchSingleTop = true
                            }
                        },

                        onError = { errorMessage ->

                            Toast.makeText(
                                navController.context,
                                "Purchase failed: $errorMessage",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    )
                }
            )
        }



        // 7. Chat Screen
        composable(
            route = "chat/{conversationId}/{productName}",

            arguments = listOf(
                navArgument("conversationId") {
                    type = NavType.StringType
                },
                navArgument("productName") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val conversationId =
                backStackEntry.arguments
                    ?.getString("conversationId") ?: ""

            val productName =
                backStackEntry.arguments
                    ?.getString("productName")
                    ?: "Product"

            ChatScreen(
                conversationId = conversationId,
                productName = productName,

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 8. Messages Screen
        composable("messages") {

            MessagesScreen(
                onBackClick = {
                    navController.popBackStack()
                },

                onConversationClick = { conversationId, productName ->

                    navController.navigate(
                        "chat/${Uri.encode(conversationId)}/${Uri.encode(productName)}"
                    )
                }
            )
        }

        // 9. Notifications Screen
        composable("notifications") {
            NotificationsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onNotificationClick = { conversationId, productName ->
                    navController.navigate(
                        "chat/${Uri.encode(conversationId)}/${Uri.encode(productName)}"
                    )
                }
            )
        }
        // 9. Add Product Screen
        composable("add_product") {

            val context = LocalContext.current

            val productRepository = remember {
                ProductRepository()
            }

            AddProductScreen(

                onPublishClick = { name, category, price, description ->

                    val numericPrice = price.toDoubleOrNull()

                    if (numericPrice == null) {

                        Toast.makeText(
                            context,
                            "Please enter a valid price.",
                            Toast.LENGTH_LONG
                        ).show()

                    } else {

                        val product = Product(
                            name = name,
                            category = category,
                            price = numericPrice,
                            description = description
                        )

                        productRepository.publishProduct(
                            product = product,

                            onSuccess = { _ ->

                                Toast.makeText(
                                    context,
                                    "Product published successfully!",
                                    Toast.LENGTH_LONG
                                ).show()

                                navController.popBackStack()
                            },

                            onError = { errorMessage ->

                                Toast.makeText(
                                    context,
                                    errorMessage,
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        )
                    }
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 10. Favorites Screen
        composable("favorites") {

            FavoritesScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 11. Profile Screen
        composable("profile") {

            val authRepository = FirebaseAuthRepository()

            ProfileScreen(
                onBackClick = {
                    navController.popBackStack()
                },

                onLogoutClick = {

                    authRepository.logout()

                    navController.navigate("login") {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
