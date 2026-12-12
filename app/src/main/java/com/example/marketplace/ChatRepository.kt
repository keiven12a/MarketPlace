
package com.example.marketplace

import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query

data class ChatMessage(
    val id: String = "",
    val senderId: String = "",
    val text: String = "",
    val sentAt: Timestamp? = null
)
data class ChatConversation(
    val id: String = "",
    val buyerId: String = "",
    val sellerId: String = "",
    val productId: String = "",
    val productName: String = "",
    val lastMessage: String = "",
    val lastMessageAt: Timestamp? = null
)
class ChatRepository {


    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    // ==========================================
    // CREATE OR OPEN A CONVERSATION
    // ==========================================

    fun getOrCreateConversation(
        productId: String,
        sellerId: String,
        productName: String,
        onSuccess: (String) -> Unit,
        onError: (Exception) -> Unit
    ) {

        val buyerId = auth.currentUser?.uid

        if (buyerId == null) {
            onError(Exception("Please log in to contact the seller."))
            return
        }

        if (productId.isBlank() || sellerId.isBlank()) {
            onError(Exception("Product or seller information is missing."))
            return
        }

        if (buyerId == sellerId) {
            onError(Exception("You cannot contact yourself about your own product."))
            return
        }

        val conversationId =
            "${productId}_${buyerId}_${sellerId}"

        val conversationRef =
            db.collection("conversations")
                .document(conversationId)

        db.runTransaction { transaction ->

            val existingConversation =
                transaction.get(conversationRef)

            if (!existingConversation.exists()) {

                val conversationData = hashMapOf(
                    "buyerId" to buyerId,
                    "sellerId" to sellerId,
                    "productId" to productId,
                    "productName" to productName,
                    "participants" to listOf(buyerId, sellerId),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "lastMessage" to "",
                    "lastMessageAt" to FieldValue.serverTimestamp()
                )

                transaction.set(
                    conversationRef,
                    conversationData
                )
            }

            conversationId

        }.addOnSuccessListener { id ->
            onSuccess(id)
        }.addOnFailureListener { exception ->
            onError(exception)
        }
    }


    // ==========================================
    // SEND A MESSAGE
    // ==========================================

    fun sendMessage(
        conversationId: String,
        messageText: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {

        val currentUserId = auth.currentUser?.uid

        if (currentUserId == null) {
            onError(Exception("Please log in before sending a message."))
            return
        }

        val cleanMessage = messageText.trim()

        if (cleanMessage.isEmpty()) {
            onError(Exception("Message cannot be empty."))
            return
        }

        if (cleanMessage.length > 2000) {
            onError(Exception("Message cannot exceed 2000 characters."))
            return
        }

        val conversationRef =
            db.collection("conversations")
                .document(conversationId)

        val messageRef =
            conversationRef.collection("messages")
                .document()

        val batch = db.batch()

        val messageData = hashMapOf(
            "senderId" to currentUserId,
            "text" to cleanMessage,
            "sentAt" to FieldValue.serverTimestamp()
        )

        batch.set(messageRef, messageData)

        batch.update(
            conversationRef,
            mapOf(
                "lastMessage" to cleanMessage,
                "lastMessageAt" to FieldValue.serverTimestamp()
            )
        )

        batch.commit()
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }


    // ==========================================
    // LISTEN TO MESSAGES IN REAL TIME
    // ==========================================

    fun listenToMessages(
        conversationId: String,
        onMessagesChanged: (List<ChatMessage>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {

        return db.collection("conversations")
            .document(conversationId)
            .collection("messages")
            .orderBy("sentAt", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                if (snapshot == null) {
                    onMessagesChanged(emptyList())
                    return@addSnapshotListener
                }

                val messages = snapshot.documents.map { document ->

                    ChatMessage(
                        id = document.id,
                        senderId = document.getString("senderId") ?: "",
                        text = document.getString("text") ?: "",
                        sentAt = document.getTimestamp("sentAt")
                    )
                }

                onMessagesChanged(messages)
            }
    }
    fun listenToConversations(
        onConversationsChanged: (List<ChatConversation>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {

        val currentUserId = auth.currentUser?.uid

        if (currentUserId == null) {
            onError(Exception("Please log in to view your messages."))

            // Return a harmless listener registration.
            return db.collection("conversations")
                .addSnapshotListener { _, _ -> }
        }

        return db.collection("conversations")
            .whereArrayContains("participants", currentUserId)
            .orderBy("lastMessageAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                if (snapshot == null) {
                    onConversationsChanged(emptyList())
                    return@addSnapshotListener
                }

                val conversations = snapshot.documents.map { document ->
                    ChatConversation(
                        id = document.id,
                        buyerId = document.getString("buyerId") ?: "",
                        sellerId = document.getString("sellerId") ?: "",
                        productId = document.getString("productId") ?: "",
                        productName = document.getString("productName") ?: "",
                        lastMessage = document.getString("lastMessage") ?: "",
                        lastMessageAt = document.getTimestamp("lastMessageAt")
                    )
                }

                onConversationsChanged(conversations)
            }
    }
}
