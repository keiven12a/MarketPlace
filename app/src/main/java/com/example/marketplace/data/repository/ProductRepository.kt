
package com.example.marketplace.data.repository

import com.example.marketplace.data.model.Product
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query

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
                Query.Direction.DESCENDING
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
                        val status = document.getString("status") ?: "AVAILABLE"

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
                                createdAt = createdAt,
                                status = status
                            )
                        } else {
                            null
                        }
                    }

                    onProductsUpdated(products)
                }
            }
    }

    // Process a simulated purchase safely using a Firestore transaction
    fun purchaseProduct(
        productId: String,
        sellerId: String,
        paymentMethod: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val currentUser = auth.currentUser

        if (currentUser == null) {
            onError("Please log in before purchasing.")
            return
        }

        val buyerId = currentUser.uid

        if (productId.isBlank() || sellerId.isBlank()) {
            onError("Invalid product information.")
            return
        }

        if (buyerId == sellerId) {
            onError("You cannot purchase your own product.")
            return
        }

        if (paymentMethod !in listOf("PayPal", "CBE")) {
            onError("Please select a valid demo payment method.")
            return
        }

        val productRef = firestore.collection("products")
            .document(productId)

        val orderRef = firestore.collection("orders")
            .document()

        val sellerNotificationRef = firestore.collection("notifications")
            .document()

        val buyerNotificationRef = firestore.collection("notifications")
            .document()

        firestore.runTransaction { transaction ->

            // Read product before writing anything.
            val productSnapshot = transaction.get(productRef)

            if (!productSnapshot.exists()) {
                throw IllegalStateException("This product no longer exists.")
            }

            val actualSellerId =
                productSnapshot.getString("sellerId") ?: ""

            val productName =
                productSnapshot.getString("name") ?: ""

            val productPrice =
                (productSnapshot.get("price") as? Number)?.toDouble()
                    ?: throw IllegalStateException("Invalid product price.")

            val productStatus =
                productSnapshot.getString("status") ?: "AVAILABLE"

            if (actualSellerId != sellerId) {
                throw IllegalStateException("Seller information does not match.")
            }

            if (productStatus != "AVAILABLE") {
                throw IllegalStateException("Sorry, this product has already been sold.")
            }

            if (productPrice <= 0.0 || productName.isBlank()) {
                throw IllegalStateException("Invalid product information.")
            }

            // Save the order as a simulated purchase.
            val orderData = hashMapOf(
                "orderId" to orderRef.id,
                "productId" to productId,
                "productName" to productName,
                "buyerId" to buyerId,
                "sellerId" to actualSellerId,
                "price" to productPrice,
                "paymentMethod" to paymentMethod,
                "paymentMode" to "SIMULATED",
                "paymentStatus" to "SIMULATED_SUCCESS",
                "orderStatus" to "CONFIRMED_DEMO",
                "createdAt" to FieldValue.serverTimestamp()
            )

            transaction.set(orderRef, orderData)

            // Mark the product as sold.
            transaction.update(
                productRef,
                mapOf(
                    "status" to "SOLD",
                    "lastOrderId" to orderRef.id
                )
            )

            // Notify the seller.
            val sellerNotification = hashMapOf(
                "senderId" to buyerId,
                "senderName" to "MarketPlace",
                "recipientId" to actualSellerId,
                "conversationId" to "",
                "messageId" to sellerNotificationRef.id,
                "productName" to productName,
                "messageText" to "A buyer has completed a simulated purchase of your product.",
                "createdAt" to FieldValue.serverTimestamp(),
                "isRead" to false,
                "notificationType" to "PURCHASE",
                "orderId" to orderRef.id
            )

            transaction.set(
                sellerNotificationRef,
                sellerNotification
            )

            // Notify the buyer.
            val buyerNotification = hashMapOf(
                "senderId" to buyerId,
                "senderName" to "MarketPlace",
                "recipientId" to buyerId,
                "conversationId" to "",
                "messageId" to buyerNotificationRef.id,
                "productName" to productName,
                "messageText" to "Your simulated purchase was successful.",
                "createdAt" to FieldValue.serverTimestamp(),
                "isRead" to false,
                "notificationType" to "PURCHASE",
                "orderId" to orderRef.id
            )

            transaction.set(
                buyerNotificationRef,
                buyerNotification
            )

            orderRef.id

        }.addOnSuccessListener { orderId ->
            onSuccess(orderId)
        }.addOnFailureListener { exception ->
            onError(
                exception.localizedMessage
                    ?: "Unable to complete the simulated purchase."
            )
        }
    }
}
