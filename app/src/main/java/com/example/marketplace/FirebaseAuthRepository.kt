
package com.example.marketplace

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseAuthRepository {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()

    // Register a new user and save their Buyer/Seller role.
    fun register(
        fullName: String,
        email: String,
        password: String,
        role: String,
        onResult: (Result<Unit>) -> Unit
    ) {
        val selectedRole = role.trim().lowercase()

        if (selectedRole !in listOf("buyer", "seller")) {
            onResult(Result.failure(Exception("Please select Buyer or Seller.")))
            return
        }

        auth.createUserWithEmailAndPassword(
            email.trim(),
            password
        ).addOnCompleteListener { task ->

            if (!task.isSuccessful) {
                onResult(
                    Result.failure(
                        task.exception ?: Exception("Account registration failed.")
                    )
                )
                return@addOnCompleteListener
            }

            val user = auth.currentUser

            if (user == null) {
                onResult(
                    Result.failure(
                        Exception("Account created, but user information is unavailable.")
                    )
                )
                return@addOnCompleteListener
            }

            val profileUpdates = UserProfileChangeRequest.Builder()
                .setDisplayName(fullName.trim())
                .build()

            user.updateProfile(profileUpdates)
                .addOnCompleteListener { profileTask ->

                    if (!profileTask.isSuccessful) {
                        onResult(
                            Result.failure(
                                profileTask.exception
                                    ?: Exception("Could not update your profile.")
                            )
                        )
                        return@addOnCompleteListener
                    }

                    // Save the user's information and role in Firestore.
                    val userData = hashMapOf(
                        "fullName" to fullName.trim(),
                        "email" to email.trim(),
                        "role" to selectedRole,
                        "createdAt" to FieldValue.serverTimestamp()
                    )

                    db.collection("users")
                        .document(user.uid)
                        .set(userData)
                        .addOnSuccessListener {
                            onResult(Result.success(Unit))
                        }
                        .addOnFailureListener { exception ->
                            onResult(
                                Result.failure(
                                    Exception(
                                        "Your authentication account was created, " +
                                                "but your user profile could not be saved. " +
                                                "Please contact support before trying again.",
                                        exception
                                    )
                                )
                            )
                        }
                }
        }
    }

    // Login and verify the selected role against the saved Firestore role.
    fun login(
        email: String,
        password: String,
        expectedRole: String,
        onResult: (Result<String>) -> Unit
    ) {
        val selectedRole = expectedRole.trim().lowercase()

        if (selectedRole !in listOf("buyer", "seller")) {
            onResult(Result.failure(Exception("Please select Buyer or Seller.")))
            return
        }

        auth.signInWithEmailAndPassword(
            email.trim(),
            password
        ).addOnCompleteListener { task ->

            if (!task.isSuccessful) {
                onResult(
                    Result.failure(
                        task.exception ?: Exception("Login failed.")
                    )
                )
                return@addOnCompleteListener
            }

            val user = auth.currentUser

            if (user == null) {
                onResult(
                    Result.failure(Exception("User information is unavailable."))
                )
                return@addOnCompleteListener
            }

            getUserRole(user.uid) { roleResult ->

                roleResult.onSuccess { savedRole ->

                    if (savedRole != selectedRole) {
                        auth.signOut()

                        onResult(
                            Result.failure(
                                Exception(
                                    "This account is registered as ${savedRole.uppercase()}. " +
                                            "Please select the correct account type."
                                )
                            )
                        )
                    } else {
                        onResult(Result.success(savedRole))
                    }

                }.onFailure { exception ->
                    auth.signOut()
                    onResult(Result.failure(exception))
                }
            }
        }
    }

    // Retrieve the saved role for a Firebase user.
    fun getUserRole(
        userId: String,
        onResult: (Result<String>) -> Unit
    ) {
        db.collection("users")
            .document(userId)
            .get()
            .addOnSuccessListener { document ->

                if (!document.exists()) {
                    onResult(
                        Result.failure(
                            Exception(
                                "Your account does not have a saved Buyer/Seller profile. " +
                                        "Please complete account setup."
                            )
                        )
                    )
                    return@addOnSuccessListener
                }

                val role = document.getString("role")

                if (role == "buyer" || role == "seller") {
                    onResult(Result.success(role))
                } else {
                    onResult(
                        Result.failure(
                            Exception("Your account has an invalid role.")
                        )
                    )
                }
            }
            .addOnFailureListener { exception ->
                onResult(Result.failure(exception))
            }
    }

    // Log out the current user.
    fun logout() {
        auth.signOut()
    }

    // Send a password reset email.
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
