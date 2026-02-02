package com.example.composeui.components.communication

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

enum class NotificationType {
    Info, Success, Warning, Error, Message, Like, Follow, Order, Announcement
}

@Composable
fun NotificationCard(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    type: NotificationType = NotificationType.Info,
    timestamp: String? = null,
    isUnread: Boolean = false,
    onClick: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    val (icon, iconColor, backgroundColor) = getNotificationStyle(type)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        shape = RoundedCornerShape(12.dp),
        color = if (isUnread) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Icon
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(backgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Content
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = if (isUnread) FontWeight.Bold else FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )
                    if (timestamp != null) {
                        Text(
                            text = timestamp,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                // Unread indicator
                if (isUnread) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                }
            }

            // Dismiss button
            if (onDismiss != null) {
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Dismiss",
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun getNotificationStyle(type: NotificationType): Triple<ImageVector, Color, Color> {
    return when (type) {
        NotificationType.Info -> Triple(
            Icons.Default.Info,
            Color(0xFF2196F3),
            Color(0xFF2196F3).copy(alpha = 0.1f)
        )
        NotificationType.Success -> Triple(
            Icons.Default.CheckCircle,
            Color(0xFF4CAF50),
            Color(0xFF4CAF50).copy(alpha = 0.1f)
        )
        NotificationType.Warning -> Triple(
            Icons.Default.Warning,
            Color(0xFFFFA000),
            Color(0xFFFFA000).copy(alpha = 0.1f)
        )
        NotificationType.Error -> Triple(
            Icons.Default.Warning,
            Color(0xFFF44336),
            Color(0xFFF44336).copy(alpha = 0.1f)
        )
        NotificationType.Message -> Triple(
            Icons.Default.Chat,
            Color(0xFF9C27B0),
            Color(0xFF9C27B0).copy(alpha = 0.1f)
        )
        NotificationType.Like -> Triple(
            Icons.Default.Favorite,
            Color(0xFFE91E63),
            Color(0xFFE91E63).copy(alpha = 0.1f)
        )
        NotificationType.Follow -> Triple(
            Icons.Default.Person,
            Color(0xFF00BCD4),
            Color(0xFF00BCD4).copy(alpha = 0.1f)
        )
        NotificationType.Order -> Triple(
            Icons.Default.ShoppingCart,
            Color(0xFF795548),
            Color(0xFF795548).copy(alpha = 0.1f)
        )
        NotificationType.Announcement -> Triple(
            Icons.Default.Campaign,
            Color(0xFFFF5722),
            Color(0xFFFF5722).copy(alpha = 0.1f)
        )
    }
}

@Composable
fun AnnouncementBanner(
    message: String,
    modifier: Modifier = Modifier,
    type: NotificationType = NotificationType.Info,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    val (_, iconColor, backgroundColor) = getNotificationStyle(type)

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = iconColor,
                modifier = Modifier.weight(1f)
            )

            if (actionLabel != null && onAction != null) {
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = iconColor,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .clickable(onClick = onAction)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            if (onDismiss != null) {
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Dismiss",
                        tint = iconColor,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NotificationCardPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
    ) {
        NotificationCard(
            title = "New Message",
            message = "John Doe sent you a message: Hey, how are you doing?",
            type = NotificationType.Message,
            timestamp = "2m ago",
            isUnread = true,
            onDismiss = {}
        )
        NotificationCard(
            title = "Order Shipped",
            message = "Your order #12345 has been shipped and is on its way!",
            type = NotificationType.Order,
            timestamp = "1h ago"
        )
        NotificationCard(
            title = "New Follower",
            message = "Jane Smith started following you",
            type = NotificationType.Follow,
            timestamp = "3h ago"
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AnnouncementBannerPreview() {
    Column {
        AnnouncementBanner(
            message = "New version available!",
            type = NotificationType.Info,
            actionLabel = "Update",
            onAction = {},
            onDismiss = {}
        )
        Spacer(modifier = Modifier.height(8.dp))
        AnnouncementBanner(
            message = "Your payment was successful",
            type = NotificationType.Success,
            onDismiss = {}
        )
    }
}
