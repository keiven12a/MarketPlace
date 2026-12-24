
package com.example.marketplace

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Locale

private fun formatNotificationTime(
    timestamp: com.google.firebase.Timestamp
): String {

    val notificationDate = timestamp.toDate()
    val currentDate = System.currentTimeMillis()

    val difference = currentDate - notificationDate.time

    val minutes = difference / (1000 * 60)
    val hours = difference / (1000 * 60 * 60)
    val days = difference / (1000 * 60 * 60 * 24)

    return when {
        difference < 60_000 -> "Just now"

        minutes < 60 ->
            "$minutes minutes ago"

        hours < 24 ->
            "$hours hours ago"

        days == 1L ->
            "Yesterday"

        days < 7 ->
            "$days days ago"

        else ->
            SimpleDateFormat(
                "MMM dd, yyyy",
                Locale.getDefault()
            ).format(notificationDate)
    }
}

@Composable
fun NotificationsScreen(
    onBackClick: () -> Unit,
    onNotificationClick: (String, String) -> Unit
) {

    val repository = remember {
        NotificationRepository()
    }

    var notifications by remember {
        mutableStateOf<List<AppNotification>>(emptyList())
    }

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    DisposableEffect(repository) {

        val registration = repository.listenToNotifications(
            onNotificationsChanged = { updatedNotifications ->
                notifications = updatedNotifications
                errorMessage = null
            },
            onError = { exception ->
                errorMessage = exception.localizedMessage
                    ?: "Unable to load notifications."
            }
        )

        onDispose {
            registration.remove()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = "Notifications",
                style = MaterialTheme.typography.headlineSmall
            )

            Button(onClick = onBackClick) {
                Text("Back")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMessage != null) {

            Text(
                text = errorMessage ?: "",
                color = MaterialTheme.colorScheme.error
            )

        } else if (notifications.isEmpty()) {

            Text(
                text = "You have no notifications yet.",
                style = MaterialTheme.typography.bodyLarge
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                items(
                    items = notifications,
                    key = { it.id }
                ) { notification ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {

                                // Only MESSAGE notifications open a chat.
                                fun openNotification() {
                                    if (
                                        notification.notificationType == "MESSAGE"
                                    ) {
                                        onNotificationClick(
                                            notification.conversationId,
                                            notification.productName
                                        )
                                    }
                                }

                                if (notification.isRead) {

                                    openNotification()

                                } else {

                                    repository.markAsRead(
                                        notificationId = notification.id,

                                        onSuccess = {
                                            openNotification()
                                        },

                                        onError = { exception ->
                                            errorMessage =
                                                exception.localizedMessage
                                                    ?: "Unable to mark notification as read."
                                        }
                                    )
                                }
                            },
                        colors = CardDefaults.cardColors(
                            containerColor =
                                if (notification.isRead) {
                                    MaterialTheme.colorScheme.surface
                                } else {
                                    MaterialTheme.colorScheme.secondaryContainer
                                }
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = notification.productName,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text =
                                    if (notification.notificationType == "PURCHASE") {
                                        "Purchase notification"
                                    } else {
                                        "Message notification"
                                    },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "From: ${notification.senderName}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = notification.messageText,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            if (
                                notification.notificationType == "PURCHASE" &&
                                notification.orderId.isNotBlank()
                            ) {
                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Order ID: ${notification.orderId}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = if (notification.isRead) {
                                    "Read"
                                } else {
                                    "Unread"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color =
                                    if (notification.isRead) {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    }
                            )

                            notification.createdAt?.let { timestamp ->

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = formatNotificationTime(timestamp),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
