
package com.example.marketplace

import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.Composable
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

            androidx.compose.runtime.LaunchedEffect(Unit) {
                delay(kotlin.time.Duration.parse("3s"))

                val currentUser =
                    FirebaseAuth.getInstance().currentUser

                val destination = if (currentUser != null) {
                    "home"
                } else {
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
                    navController.navigate("login") {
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
                }
            )
        }

        // 6. Product Details Screen
        composable(
            route = "product_details/{productName}/{category}/{price}/{description}",
            arguments = listOf(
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

            ProductDetailsScreen(
                productName = productName,
                category = category,
                price = price,
                description = description,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 7. Add Product Screen - Connected to Firestore
        composable("add_product") {

            val context = LocalContext.current
            val productRepository = remember {
                ProductRepository()
            }

            AddProductScreen(
                onPublishClick = {
                        name,
                        category,
                        price,
                        description ->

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

        // 8. Favorites Screen
        composable("favorites") {
            FavoritesScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 9. Profile Screen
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
