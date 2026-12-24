package com.example.marketplace.data.model

import com.google.firebase.Timestamp

data class Product(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val price: Double = 0.0,
    val description: String = "",
    val sellerId: String = "",
    val createdAt: Timestamp? = null,
    val status: String = "AVAILABLE"
)
