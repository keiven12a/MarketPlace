
package com.example.marketplace

import android.util.Patterns
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marketplace.ui.theme.*

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {},
    onForgotPasswordClick: () -> Unit = {}
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var selectedRole by remember { mutableStateOf("buyer") }

    var passwordVisible by remember { mutableStateOf(false) }
    var showErrors by remember { mutableStateOf(false) }
    var successMessage by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    // Firebase Authentication
    val authRepository = remember { FirebaseAuthRepository() }

    var isLoading by remember { mutableStateOf(false) }

    val emailError = showErrors &&
            !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()

    val passwordError = showErrors && password.length < 8

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground)
            .padding(horizontal = 24.dp, vertical = 28.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // MarketPlace Logo
        Box(
            modifier = Modifier
                .size(82.dp)
                .background(
                    NeonCyan.copy(alpha = 0.15f),
                    RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "M",
                fontSize = 48.sp,
                fontWeight = FontWeight.ExtraBold,
                color = NeonCyan
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "MarketPlace",
            style = MaterialTheme.typography.headlineLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(36.dp))

        // WelcomeHeading
        Text(
            text = "Welcome to MarketPlace",
            style = MaterialTheme.typography.headlineMedium,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Sign in to continue to your account.",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Email Field
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Email Address",
                style = MaterialTheme.typography.labelLarge,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    successMessage = ""
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        "Enter your email",
                        color = SecondaryText
                    )
                },
                singleLine = true,
                isError = emailError,
                supportingText = if (emailError) {
                    {
                        Text("Enter a valid email address.")
                    }
                } else {
                    null
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NeonCyan,
                    unfocusedBorderColor = BorderColor,
                    focusedTextColor = PrimaryText,
                    unfocusedTextColor = PrimaryText,
                    cursorColor = NeonCyan,
                    focusedContainerColor = MarketplaceSurface,
                    unfocusedContainerColor = MarketplaceSurface,
                    errorBorderColor = MaterialTheme.colorScheme.error
                )
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Password Field
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Password",
                style = MaterialTheme.typography.labelLarge,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    successMessage = ""
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        "Enter your password",
                        color = SecondaryText
                    )
                },
                singleLine = true,
                isError = passwordError,
                supportingText = if (passwordError) {
                    {
                        Text("Password must contain at least 8 characters.")
                    }
                } else {
                    null
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            passwordVisible = !passwordVisible
                        }
                    ) {
                        Text(
                            text = if (passwordVisible) "🙈" else "👁",
                            fontSize = 18.sp
                        )
                    }
                },
                visualTransformation = if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NeonCyan,
                    unfocusedBorderColor = BorderColor,
                    focusedTextColor = PrimaryText,
                    unfocusedTextColor = PrimaryText,
                    cursorColor = NeonCyan,
                    focusedContainerColor = MarketplaceSurface,
                    unfocusedContainerColor = MarketplaceSurface,
                    errorBorderColor = MaterialTheme.colorScheme.error
                )
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Account Type Selection
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Login As",
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf("buyer", "seller").forEach { role ->

                    val isSelected = selectedRole == role

                    OutlinedButton(
                        onClick = {
                            selectedRole = role
                            errorMessage = ""
                            successMessage = ""
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (isSelected) {
                                NeonCyan.copy(alpha = 0.15f)
                            } else {
                                MarketplaceSurface
                            },
                            contentColor = if (isSelected) {
                                NeonCyan
                            } else {
                                PrimaryText
                            }
                        ),
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) NeonCyan else BorderColor
                        )
                    ) {
                        Text(
                            text = role.replaceFirstChar {
                                it.uppercase()
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (selectedRole == "buyer") {
                    "Sign in to browse products and contact sellers."
                } else {
                    "Sign in to publish products and manage listings."
                },
                style = MaterialTheme.typography.bodySmall,
                color = SecondaryText
            )
        }

        // Forgot Password
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterEnd
        ) {
            TextButton(
                onClick = onForgotPasswordClick
            ) {
                Text(
                    text = "Forgot Password?",
                    color = NeonCyan
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Success Message
        if (successMessage.isNotEmpty()) {
            Text(
                text = successMessage,
                color = Color(0xFF22C55E),
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Error Message
        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Login Button
        Button(
            onClick = {
                showErrors = true
                successMessage = ""
                errorMessage = ""

                val isValid =
                    Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() &&
                            password.length >= 8

                if (isValid && !isLoading) {
                    isLoading = true

                    authRepository.login(
                        email = email.trim(),
                        password = password,
                        expectedRole = selectedRole
                    ) { result ->

                        isLoading = false

                        result.onSuccess {
                            successMessage = "Login successful!"
                            onLoginClick()
                        }

                        result.onFailure { exception ->

                            errorMessage = when (exception) {
                                is com.google.firebase.FirebaseNetworkException ->
                                    "Network error. Check your internet connection."

                                is com.google.firebase.auth.FirebaseAuthInvalidUserException ->
                                    "No account found with this email address."

                                is com.google.firebase.auth.FirebaseAuthInvalidCredentialsException ->
                                    "Incorrect email or password."

                                else ->
                                    exception.localizedMessage
                                        ?: "Login failed. Please check your details and try again."
                            }
                        }
                    }
                }
            },
            enabled = !isLoading,

            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),

            shape = RoundedCornerShape(14.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = NeonCyan,
                contentColor = MarketplaceBackground
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MarketplaceBackground,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "LOGIN",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Registration Link
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't have an account?",
                color = SecondaryText,
                style = MaterialTheme.typography.bodyMedium
            )

            TextButton(
                onClick = onRegisterClick
            ) {
                Text(
                    text = "Create Account",
                    color = NeonCyan,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
