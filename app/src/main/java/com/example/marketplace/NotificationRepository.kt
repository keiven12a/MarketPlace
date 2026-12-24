
package com.example.marketplace

import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query

data class AppNotification(
    val id: String = "",
    val senderId: String = "",
    val senderName: String = "",
    val recipientId: String = "",
    val conversationId: String = "",
    val messageId: String = "",
    val productName: String = "",
    val messageText: String = "",
    val createdAt: Timestamp? = null,
    val isRead: Boolean = false,

    // MESSAGE for chat notifications, PURCHASE for order notifications
    val notificationType: String = "MESSAGE",
    val orderId: String = ""
)

class NotificationRepository {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun listenToNotifications(
        onNotificationsChanged: (List<AppNotification>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {

        val currentUserId = auth.currentUser?.uid
            ?: throw IllegalStateException("Please log in to view notifications.")

        return db.collection("notifications")
            .whereEqualTo("recipientId", currentUserId)
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                if (snapshot == null) {
                    onNotificationsChanged(emptyList())
                    return@addSnapshotListener
                }

                val notifications = snapshot.documents.map { document ->

                    AppNotification(
                        id = document.id,
                        senderId = document.getString("senderId") ?: "",
                        senderName = document.getString("senderName") ?: "",
                        recipientId = document.getString("recipientId") ?: "",
                        conversationId = document.getString("conversationId") ?: "",
                        messageId = document.getString("messageId") ?: "",
                        productName = document.getString("productName") ?: "",
                        messageText = document.getString("messageText") ?: "",
                        createdAt = document.getTimestamp("createdAt"),
                        isRead = document.getBoolean("isRead") ?: false,

                        // Existing notifications without this field are MESSAGE notifications.
                        notificationType = document.getString("notificationType")
                            ?: "MESSAGE",

                        orderId = document.getString("orderId") ?: ""
                    )
                }

                onNotificationsChanged(notifications)
            }
    }

    fun markAsRead(
        notificationId: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {

        if (notificationId.isBlank()) {
            onError(Exception("Invalid notification ID."))
            return
        }

        db.collection("notifications")
            .document(notificationId)
            .update("isRead", true)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }
}
