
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.marketplace.ui.theme.*
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

@Composable
fun RegistrationScreen(
    onRegisterClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    // Selected account role
    var selectedRole by remember { mutableStateOf("buyer") }

    var showErrors by remember { mutableStateOf(false) }
    var successMessage by remember { mutableStateOf("") }

    val authRepository = remember { FirebaseAuthRepository() }

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val nameError = showErrors && fullName.isBlank()

    val emailError = showErrors &&
            !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()

    val passwordError = showErrors && password.length < 8

    val confirmPasswordError = showErrors &&
            (confirmPassword.isBlank() || confirmPassword != password)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Logo
        Box(
            modifier = Modifier
                .size(76.dp)
                .background(
                    NeonCyan.copy(alpha = 0.15f),
                    RoundedCornerShape(22.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "M",
                fontSize = 44.sp,
                fontWeight = FontWeight.ExtraBold,
                color = NeonCyan
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Join MarketPlace and start discovering.",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Full Name
        RegistrationField(
            label = "Full Name",
            value = fullName,
            placeholder = "Enter your full name",
            onValueChange = {
                fullName = it
                successMessage = ""
                errorMessage = ""
            },
            isError = nameError,
            errorMessage = if (nameError) "Full name is required." else null
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Email
        RegistrationField(
            label = "Email Address",
            value = email,
            placeholder = "Enter your email",
            onValueChange = {
                email = it
                successMessage = ""
                errorMessage = ""
            },
            keyboardType = KeyboardType.Email,
            isError = emailError,
            errorMessage = if (emailError) {
                "Enter a valid email address."
            } else null
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Password
        RegistrationField(
            label = "Password",
            value = password,
            placeholder = "Create a password",
            onValueChange = {
                password = it
                successMessage = ""
                errorMessage = ""
            },
            keyboardType = KeyboardType.Password,
            isPassword = true,
            isError = passwordError,
            errorMessage = if (passwordError) {
                "Password must contain at least 8 characters."
            } else null
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Confirm Password
        RegistrationField(
            label = "Confirm Password",
            value = confirmPassword,
            placeholder = "Enter your password again",
            onValueChange = {
                confirmPassword = it
                successMessage = ""
                errorMessage = ""
            },
            keyboardType = KeyboardType.Password,
            isPassword = true,
            isError = confirmPasswordError,
            errorMessage = if (confirmPasswordError) {
                "Passwords do not match."
            } else null
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Account Type Selection
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Choose Account Type",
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
                    "Browse products and contact sellers."
                } else {
                    "Publish products and manage your listings."
                },
                style = MaterialTheme.typography.bodySmall,
                color = SecondaryText
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Account Information
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = MarketplaceSurface
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Your MarketPlace Account",
                    style = MaterialTheme.typography.titleMedium,
                    color = NeonCyan
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (selectedRole == "buyer") {
                        "Your Buyer account lets you discover products and contact sellers."
                    } else {
                        "Your Seller account lets you publish products and manage your listings."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = SecondaryText
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Success message
        if (successMessage.isNotEmpty()) {
            Text(
                text = successMessage,
                color = Color(0xFF22C55E),
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Firebase error message
        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Create Account Button
        Button(
            onClick = {
                showErrors = true
                successMessage = ""
                errorMessage = ""

                val isValid =
                    fullName.isNotBlank() &&
                            Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() &&
                            password.length >= 8 &&
                            confirmPassword == password &&
                            confirmPassword.isNotBlank()

                if (isValid && !isLoading) {
                    isLoading = true

                    authRepository.register(
                        fullName = fullName,
                        email = email,
                        password = password,
                        role = selectedRole
                    ) { result ->

                        isLoading = false

                        result.onSuccess {
                            successMessage = "Account created successfully!"
                            onRegisterClick()
                        }

                        result.onFailure { exception ->

                            errorMessage = when (exception) {
                                is FirebaseAuthUserCollisionException ->
                                    "This email address is already registered."

                                is FirebaseAuthWeakPasswordException ->
                                    "Please choose a stronger password."

                                is FirebaseAuthInvalidCredentialsException ->
                                    "Please check your email address and try again."

                                is FirebaseNetworkException ->
                                    "Network error. Check your internet connection."

                                else ->
                                    exception.localizedMessage
                                        ?: "Registration failed. Please try again."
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
                    text = "CREATE ACCOUNT",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Login Link
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account?",
                color = SecondaryText,
                style = MaterialTheme.typography.bodyMedium
            )

            TextButton(onClick = onLoginClick) {
                Text(
                    text = "Login",
                    color = NeonCyan,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun RegistrationField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    isError: Boolean = false,
    errorMessage: String? = null
) {

    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = PrimaryText
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = placeholder,
                    color = SecondaryText
                )
            },
            singleLine = true,
            isError = isError,
            supportingText = if (errorMessage != null) {
                {
                    Text(text = errorMessage)
                }
            } else {
                null
            },
            trailingIcon = if (isPassword) {
                {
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
                }
            } else {
                null
            },
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType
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
                errorBorderColor = MaterialTheme.colorScheme.error,
                errorLabelColor = MaterialTheme.colorScheme.error
            )
        )
    }
}
