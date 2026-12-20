
package com.example.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
fun MessagesScreen(
    onBackClick: () -> Unit,
    onConversationClick: (String, String) -> Unit
) {
    val repository = remember { ChatRepository() }

    var conversations by remember {
        mutableStateOf<List<ChatConversation>>(emptyList())
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    val currentUserId =
        FirebaseAuth.getInstance().currentUser?.uid ?: ""

    DisposableEffect(Unit) {
        val listener = repository.listenToConversations(
            onConversationsChanged = { updatedConversations ->
                conversations = updatedConversations
                isLoading = false
                errorMessage = ""
            },
            onError = { exception ->
                errorMessage = exception.localizedMessage
                    ?: "Unable to load conversations."
                isLoading = false
            }
        )

        onDispose {
            listener.remove()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MarketplaceBackground)
    ) {

        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MarketplaceCard)
                .padding(16.dp)
        ) {
            Text(
                text = "< Back",
                color = NeonCyan,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    onBackClick()
                }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Messages",
                color = PrimaryText,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Your buyer and seller conversations",
                color = SecondaryText,
                fontSize = 13.sp
            )
        }

        HorizontalDivider(color = BorderColor)

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = NeonCyan
                    )
                }
            }

            errorMessage.isNotBlank() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            conversations.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No conversations yet.",
                        color = SecondaryText
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = conversations,
                        key = { conversation -> conversation.id }
                    ) { conversation ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = 12.dp,
                                    vertical = 4.dp
                                )
                                .clickable {
                                    onConversationClick(
                                        conversation.id,
                                        conversation.productName
                                    )
                                },
                            colors = CardDefaults.cardColors(
                                containerColor = MarketplaceCard
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = conversation.productName,
                                            color = PrimaryText,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                        )

                                        Text(
                                            text = if (
                                                currentUserId == conversation.buyerId
                                            ) {
                                                "Seller conversation"
                                            } else {
                                                "Buyer: ${conversation.buyerName}"
                                            },
                                            color = NeonCyan,
                                            fontSize = 12.sp
                                        )
                                    }

                                    conversation.lastMessageAt?.let { timestamp ->
                                        Text(
                                            text = SimpleDateFormat(
                                                "MMM dd, hh:mm a",
                                                Locale.getDefault()
                                            ).format(timestamp.toDate()),
                                            color = SecondaryText,
                                            fontSize = 10.sp
                                        )
                                    }
                                }

                                Spacer(
                                    modifier = Modifier.padding(top = 8.dp)
                                )

                                Text(
                                    text = conversation.lastMessage.ifBlank {
                                        "No messages yet"
                                    },
                                    color = SecondaryText,
                                    fontSize = 14.sp,
                                    maxLines = 1
                                )
                                if (conversation.unreadCount > 0) {
                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = "${conversation.unreadCount} unread message(s)",
                                        color = NeonCyan,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
