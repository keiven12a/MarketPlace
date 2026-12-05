
package com.example.marketplace

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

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
                delay(3000L)

                navController.navigate("login") {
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
                    // Password recovery will be implemented later.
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

        // 4. Home Screen
        composable("home") {
            MarketPlaceHomeScreen()
        }

        // 5. Product Details Screen
        composable(
            route = "product_details/{productName}",
            arguments = listOf(
                navArgument("productName") {
                    type = NavType.StringType
                }
            )
        ) {
            ProductDetailsScreen()
        }

        // 6. Add Product Screen
        composable("add_product") {
            AddProductScreen()
        }

        // 7. Favorites Screen
        composable("favorites") {
            FavoritesScreen()
        }

        // 8. Profile Screen
        composable("profile") {
            ProfileScreen()
        }
    }
}
