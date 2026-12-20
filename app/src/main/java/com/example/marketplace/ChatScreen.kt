
package com.example.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marketplace.ui.theme.BorderColor
import com.example.marketplace.ui.theme.MarketplaceBackground
import com.example.marketplace.ui.theme.MarketplaceCard
import com.example.marketplace.ui.theme.NeonCyan
import com.example.marketplace.ui.theme.PrimaryText
import com.example.marketplace.ui.theme.SecondaryText
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ChatScreen(
    conversationId: String,
    productName: String,
    onBackClick: () -> Unit
) {
    val repository = remember { ChatRepository() }

    val currentUserId =
        FirebaseAuth.getInstance().currentUser?.uid ?: ""

    var messages by remember {
        mutableStateOf<List<ChatMessage>>(emptyList())
    }

    var messageText by remember {
        mutableStateOf("")
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    var isSending by remember {
        mutableStateOf(false)
    }

    val listState = rememberLazyListState()

    // Listen for new messages in Firestore.
    DisposableEffect(conversationId) {

        val listener = repository.listenToMessages(
            conversationId = conversationId,
            onMessagesChanged = { updatedMessages ->
                messages = updatedMessages
                errorMessage = ""

                repository.markMessagesAsRead(
                    conversationId = conversationId,
                    messages = updatedMessages,
                    onError = { exception ->
                        errorMessage = exception.localizedMessage
                            ?: "Unable to update message read status."
                    }
                )
            },
            onError = { exception ->
                errorMessage =
                    exception.localizedMessage
                        ?: "Unable to load messages."
            }
        )

        onDispose {
            listener.remove()
        }
    }

    // Scroll to the latest message when a new one arrives.
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground)
            .imePadding()
    ) {

        // ======================================
        // CHAT HEADER
        // ======================================

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MarketplaceCard)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(
                onClick = onBackClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MarketplaceBackground,
                    contentColor = NeonCyan
                )
            ) {
                Text("< Back")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Chat",
                    color = PrimaryText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = productName,
                    color = SecondaryText,
                    fontSize = 13.sp,
                    maxLines = 1
                )
            }
        }

        HorizontalDivider(color = BorderColor)

        // ======================================
        // MESSAGE LIST
        // ======================================

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            state = listState,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            if (messages.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(30.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No messages yet. Start the conversation!",
                            color = SecondaryText
                        )
                    }
                }
            }

            items(
                items = messages,
                key = { message -> message.id }
            ) { message ->

                val isMyMessage =
                    message.senderId == currentUserId

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isMyMessage) {
                        Arrangement.End
                    } else {
                        Arrangement.Start
                    }
                ) {

                    Column(
                        modifier = Modifier
                            .sizeIn(maxWidth = 300.dp)
                            .background(
                                color = if (isMyMessage) {
                                    NeonCyan
                                } else {
                                    MarketplaceCard
                                },
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(
                                horizontal = 14.dp,
                                vertical = 10.dp
                            )
                    ) {

                        Text(
                            text = message.text,
                            color = if (isMyMessage) {
                                MarketplaceBackground
                            } else {
                                PrimaryText
                            },
                            style = MaterialTheme.typography.bodyLarge
                        )

                        message.sentAt?.let { timestamp ->

                            val formattedTime =
                                remember(timestamp) {
                                    SimpleDateFormat(
                                        "hh:mm a",
                                        Locale.getDefault()
                                    ).format(timestamp.toDate())
                                }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = formattedTime,
                                color = if (isMyMessage) {
                                    MarketplaceBackground
                                } else {
                                    SecondaryText
                                },
                                fontSize = 10.sp
                            )
                        }
                        if (isMyMessage) {
                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = if (message.readBy.size > 1) {
                                    "Read"
                                } else {
                                    "Sent"
                                },
                                color = MarketplaceBackground,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // ======================================
        // ERROR MESSAGE
        // ======================================

        if (errorMessage.isNotBlank()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // ======================================
        // MESSAGE INPUT AND SEND BUTTON
        // ======================================

        HorizontalDivider(color = BorderColor)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MarketplaceCard)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = messageText,
                onValueChange = { newText ->
                    if (newText.length <= 2000) {
                        messageText = newText
                    }
                },
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text("Type a message...")
                },
                maxLines = 4,
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {

                    val textToSend = messageText.trim()

                    if (
                        textToSend.isNotEmpty() &&
                        !isSending
                    ) {
                        isSending = true
                        errorMessage = ""

                        repository.sendMessage(
                            conversationId = conversationId,
                            messageText = textToSend,

                            onSuccess = {
                                messageText = ""
                                isSending = false
                            },

                            onError = { exception ->
                                errorMessage =
                                    exception.localizedMessage
                                        ?: "Message could not be sent."

                                isSending = false
                            }
                        )
                    }
                },
                enabled = messageText.isNotBlank() && !isSending,
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonCyan,
                    contentColor = MarketplaceBackground
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (isSending) "..." else "Send",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

