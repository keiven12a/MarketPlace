
package com.example.marketplace

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest

class FirebaseAuthRepository {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Register a new user
    fun register(
        fullName: String,
        email: String,
        password: String,
        onResult: (Result<Unit>) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(
            email.trim(),
            password
        ).addOnCompleteListener { task ->

            if (task.isSuccessful) {

                val user = auth.currentUser

                if (user == null) {
                    onResult(
                        Result.failure(
                            Exception("Account created, but user information is unavailable.")
                        )
                    )
                    return@addOnCompleteListener
                }

                val profileUpdates =
                    UserProfileChangeRequest.Builder()
                        .setDisplayName(fullName.trim())
                        .build()

                user.updateProfile(profileUpdates)
                    .addOnCompleteListener { profileTask ->

                        if (profileTask.isSuccessful) {
                            onResult(Result.success(Unit))
                        } else {
                            onResult(
                                Result.failure(
                                    profileTask.exception
                                        ?: Exception("Could not update your profile.")
                                )
                            )
                        }
                    }

            } else {
                onResult(
                    Result.failure(
                        task.exception
                            ?: Exception("Account registration failed.")
                    )
                )
            }
        }
    }

    // Login an existing user
    fun login(
        email: String,
        password: String,
        onResult: (Result<FirebaseUser>) -> Unit
    ) {
        auth.signInWithEmailAndPassword(
            email.trim(),
            password
        ).addOnCompleteListener { task ->

            if (task.isSuccessful) {
                val user = auth.currentUser

                if (user != null) {
                    onResult(Result.success(user))
                } else {
                    onResult(
                        Result.failure(
                            Exception("User information is unavailable.")
                        )
                    )
                }

            } else {
                onResult(
                    Result.failure(
                        task.exception
                            ?: Exception("Login failed.")
                    )
                )
            }
        }
    }

    // Log out the current user
    fun logout() {
        auth.signOut()
    }
    // Send a password reset email
    fun sendPasswordResetEmail(
        email: String,
        onResult: (Result<Unit>) -> Unit
    ) {
        auth.sendPasswordResetEmail(email.trim())
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(Result.success(Unit))
                } else {
                    onResult(
                        Result.failure(
                            task.exception ?: Exception("Password reset failed.")
                        )
                    )
                }
            }
    }
}
