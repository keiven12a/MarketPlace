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
    val sentAt: Timestamp? = null,
    val readBy: List<String> = emptyList()
)

data class ChatConversation(
    val id: String = "",
    val buyerId: String = "",
    val sellerId: String = "",
    val buyerName: String = "Buyer",
    val productId: String = "",
    val productName: String = "",
    val lastMessage: String = "",
    val lastMessageAt: Timestamp? = null,
    val unreadCount: Int = 0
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

        db.collection("users")
            .document(buyerId)
            .get()
            .addOnSuccessListener { userDocument ->

                val buyerName = userDocument
                    .getString("fullName")
                    ?.trim()
                    ?.takeIf { it.isNotEmpty() }
                    ?: "Buyer"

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
                            "buyerName" to buyerName,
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
            .addOnFailureListener { exception ->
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

        val conversationRef = db.collection("conversations")
            .document(conversationId)

        conversationRef.get()
            .addOnSuccessListener { conversation ->

                if (!conversation.exists()) {
                    onError(Exception("Conversation not found."))
                    return@addOnSuccessListener
                }

                val buyerId = conversation.getString("buyerId") ?: ""
                val sellerId = conversation.getString("sellerId") ?: ""
                val productName = conversation.getString("productName") ?: ""

                if (buyerId.isBlank() || sellerId.isBlank() || buyerId == sellerId) {
                    onError(Exception("Conversation participant information is invalid."))
                    return@addOnSuccessListener
                }

                if (currentUserId != buyerId && currentUserId != sellerId) {
                    onError(Exception("You are not a participant in this conversation."))
                    return@addOnSuccessListener
                }

                // Identify the other participant.
                val recipientId = if (currentUserId == buyerId) {
                    sellerId
                } else {
                    buyerId
                }

                // Get the actual name of the person sending the message.
                db.collection("users")
                    .document(currentUserId)
                    .get()
                    .addOnSuccessListener { senderDocument ->

                        val senderName = senderDocument
                            .getString("fullName")
                            ?.trim()
                            ?.takeIf { it.isNotEmpty() }
                            ?: if (currentUserId == buyerId) "Buyer" else "Seller"

                        val messageRef = conversationRef
                            .collection("messages")
                            .document()

                        // Use the message ID as the notification ID.
                        val notificationRef = db.collection("notifications")
                            .document(messageRef.id)

                        val batch = db.batch()

                        val messageData = hashMapOf(
                            "senderId" to currentUserId,
                            "text" to cleanMessage,
                            "sentAt" to FieldValue.serverTimestamp(),
                            "readBy" to listOf(currentUserId)
                        )

                        val notificationData = hashMapOf(
                            "senderId" to currentUserId,
                            "senderName" to senderName,
                            "recipientId" to recipientId,
                            "conversationId" to conversationId,
                            "messageId" to messageRef.id,
                            "productName" to productName,
                            "messageText" to cleanMessage,
                            "createdAt" to FieldValue.serverTimestamp(),
                            "isRead" to false
                        )

                        batch.set(messageRef, messageData)

                        batch.update(
                            conversationRef,
                            mapOf(
                                "lastMessage" to cleanMessage,
                                "lastMessageAt" to FieldValue.serverTimestamp()
                            )
                        )

                        batch.set(notificationRef, notificationData)

                        batch.commit()
                            .addOnSuccessListener {
                                onSuccess()
                            }
                            .addOnFailureListener { exception ->
                                onError(exception)
                            }
                    }
                    .addOnFailureListener { exception ->
                        onError(exception)
                    }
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
                        sentAt = document.getTimestamp("sentAt"),
                        readBy = (document.get("readBy") as? List<*>)
                            ?.filterIsInstance<String>()
                            ?: emptyList()
                    )
                }

                onMessagesChanged(messages)
            }
    }

    // ==========================================
    // MARK INCOMING MESSAGES AS READ
    // ==========================================

    fun markMessagesAsRead(
        conversationId: String,
        messages: List<ChatMessage>,
        onError: (Exception) -> Unit
    ) {
        val currentUserId = auth.currentUser?.uid

        if (currentUserId == null) {
            onError(Exception("Please log in to update message read status."))
            return
        }

        val unreadMessages = messages.filter { message ->
            message.senderId != currentUserId &&
                    currentUserId !in message.readBy
        }

        if (unreadMessages.isEmpty()) {
            return
        }

        val batch = db.batch()

        unreadMessages.forEach { message ->

            val messageRef = db.collection("conversations")
                .document(conversationId)
                .collection("messages")
                .document(message.id)

            batch.update(
                messageRef,
                "readBy",
                FieldValue.arrayUnion(currentUserId)
            )
        }

        batch.commit()
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }

    // ==========================================
    // LISTEN TO CONVERSATIONS AND UNREAD COUNTS
    // ==========================================

    fun listenToConversations(
        onConversationsChanged: (List<ChatConversation>) -> Unit,
        onError: (Exception) -> Unit
    ): ListenerRegistration {

        val currentUserId = auth.currentUser?.uid

        if (currentUserId == null) {
            onError(Exception("Please log in to view your messages."))

            return ListenerRegistration {}
        }

        val unreadCounts = mutableMapOf<String, Int>()
        val unreadListeners =
            mutableMapOf<String, ListenerRegistration>()

        var latestConversations = emptyList<ChatConversation>()

        fun publishConversations() {
            onConversationsChanged(
                latestConversations.map { conversation ->
                    conversation.copy(
                        unreadCount = unreadCounts[conversation.id] ?: 0
                    )
                }
            )
        }

        val mainListener = db.collection("conversations")
            .whereArrayContains("participants", currentUserId)
            .orderBy("lastMessageAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }

                if (snapshot == null) {
                    latestConversations = emptyList()
                    publishConversations()
                    return@addSnapshotListener
                }

                latestConversations = snapshot.documents.map { document ->

                    ChatConversation(
                        id = document.id,
                        buyerId = document.getString("buyerId") ?: "",
                        sellerId = document.getString("sellerId") ?: "",
                        buyerName = document.getString("buyerName") ?: "Buyer",
                        productId = document.getString("productId") ?: "",
                        productName = document.getString("productName") ?: "",
                        lastMessage = document.getString("lastMessage") ?: "",
                        lastMessageAt = document.getTimestamp("lastMessageAt")
                    )
                }

                val activeConversationIds =
                    latestConversations.map { it.id }.toSet()

                // Remove listeners for conversations no longer present.
                val removedIds = unreadListeners.keys
                    .filter { it !in activeConversationIds }

                removedIds.forEach { id ->
                    unreadListeners.remove(id)?.remove()
                    unreadCounts.remove(id)
                }

                // Listen to messages in each conversation to calculate
                // the current user's unread message count.
                latestConversations.forEach { conversation ->

                    if (!unreadListeners.containsKey(conversation.id)) {

                        val unreadListener =
                            db.collection("conversations")
                                .document(conversation.id)
                                .collection("messages")
                                .addSnapshotListener { messageSnapshot, messageError ->

                                    if (messageError != null) {
                                        onError(messageError)
                                        return@addSnapshotListener
                                    }

                                    if (messageSnapshot == null) {
                                        unreadCounts[conversation.id] = 0
                                    } else {

                                        val count =
                                            messageSnapshot.documents.count { message ->

                                                val senderId =
                                                    message.getString("senderId") ?: ""

                                                val readBy =
                                                    (message.get("readBy") as? List<*>)
                                                        ?.filterIsInstance<String>()
                                                        ?: emptyList()

                                                senderId != currentUserId &&
                                                        currentUserId !in readBy
                                            }

                                        unreadCounts[conversation.id] = count
                                    }

                                    publishConversations()
                                }

                        unreadListeners[conversation.id] = unreadListener
                    }
                }

                publishConversations()
            }

        // Remove the main listener and all unread-count listeners
        // when the Messages screen is closed.
        return ListenerRegistration {
            mainListener.remove()

            unreadListeners.values.forEach { listener ->
                listener.remove()
            }

            unreadListeners.clear()
            unreadCounts.clear()
        }
    }
}