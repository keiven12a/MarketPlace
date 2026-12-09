
package com.example.marketplace.data.repository

import com.example.marketplace.data.model.Product
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

class ProductRepository {

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    // Publish a product to Firestore
    fun publishProduct(
        product: Product,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val currentUser = auth.currentUser

        if (currentUser == null) {
            onError("Please log in before publishing a product.")
            return
        }

        val productData = hashMapOf(
            "name" to product.name.trim(),
            "category" to product.category,
            "price" to product.price,
            "description" to product.description.trim(),
            "sellerId" to currentUser.uid,
            "createdAt" to FieldValue.serverTimestamp()
        )

        firestore.collection("products")
            .add(productData)
            .addOnSuccessListener { document ->
                onSuccess(document.id)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.localizedMessage
                        ?: "Unable to publish product."
                )
            }
    }

    // Listen for products from Firestore in real time
    fun listenToProducts(
        onProductsUpdated: (List<Product>) -> Unit,
        onError: (String) -> Unit
    ): ListenerRegistration {

        return firestore.collection("products")
            .orderBy(
                "createdAt",
                com.google.firebase.firestore.Query.Direction.DESCENDING
            )
            .addSnapshotListener { snapshot, exception ->

                if (exception != null) {
                    onError(
                        exception.localizedMessage
                            ?: "Unable to load products."
                    )
                    return@addSnapshotListener
                }

                if (snapshot != null) {

                    val products = snapshot.documents.mapNotNull { document ->

                        val name = document.getString("name")
                        val category = document.getString("category")
                        val price = (document.get("price") as? Number)?.toDouble()
                        val description = document.getString("description")
                        val sellerId = document.getString("sellerId")
                        val createdAt = document.getTimestamp("createdAt")

                        if (
                            name != null &&
                            category != null &&
                            price != null &&
                            description != null &&
                            sellerId != null
                        ) {
                            Product(
                                id = document.id,
                                name = name,
                                category = category,
                                price = price,
                                description = description,
                                sellerId = sellerId,
                                createdAt = createdAt
                            )
                        } else {
                            null
                        }
                    }

                    onProductsUpdated(products)
                }
            }
    }
}
