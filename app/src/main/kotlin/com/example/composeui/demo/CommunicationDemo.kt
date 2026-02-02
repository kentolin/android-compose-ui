package com.example.composeui.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.communication.AnnouncementBanner
import com.example.composeui.components.communication.ChatBubble
import com.example.composeui.components.communication.ChatBubbleWithAvatar
import com.example.composeui.components.communication.CommentCard
import com.example.composeui.components.communication.CommentData
import com.example.composeui.components.communication.MessageStatus
import com.example.composeui.components.communication.NotificationCard
import com.example.composeui.components.communication.NotificationType
import com.example.composeui.components.navigation.TopAppBarComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunicationDemo(modifier: Modifier = Modifier) {
    var showBanner by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Communication")

        // Announcement Banner
        if (showBanner) {
            AnnouncementBanner(
                message = "New version 2.0 is available!",
                type = NotificationType.Info,
                actionLabel = "Update",
                onAction = {},
                onDismiss = { showBanner = false }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Chat Bubbles
            SectionTitle("Chat Bubbles")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ChatBubble(
                    message = "Hey! How are you doing?",
                    isOutgoing = false,
                    timestamp = "10:30 AM"
                )
                ChatBubble(
                    message = "I'm doing great, thanks for asking! Just finished working on that project we discussed earlier.",
                    isOutgoing = true,
                    timestamp = "10:32 AM",
                    status = MessageStatus.Read
                )
                ChatBubble(
                    message = "That's awesome! Can't wait to see it.",
                    isOutgoing = false,
                    timestamp = "10:33 AM"
                )
                ChatBubble(
                    message = "I'll send you the link shortly",
                    isOutgoing = true,
                    timestamp = "10:34 AM",
                    status = MessageStatus.Delivered
                )
            }

            // Chat with Avatar
            SectionTitle("Chat with Avatar")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ChatBubbleWithAvatar(
                    message = "Hello there!",
                    isOutgoing = false,
                    avatarInitials = "JD",
                    timestamp = "10:30 AM"
                )
                ChatBubbleWithAvatar(
                    message = "Hi! Nice to meet you.",
                    isOutgoing = true,
                    avatarInitials = "ME",
                    timestamp = "10:31 AM",
                    status = MessageStatus.Read
                )
            }

            // Comment Card
            SectionTitle("Comment Card")
            CommentCard(
                comment = CommentData(
                    id = "1",
                    authorName = "John Doe",
                    authorInitials = "JD",
                    content = "This is a great article! I really enjoyed reading it and learned a lot. The examples were very helpful and well-explained.",
                    timestamp = "2 hours ago",
                    likes = 12,
                    isLiked = true,
                    replies = listOf(
                        CommentData(
                            id = "2",
                            authorName = "Jane Smith",
                            authorInitials = "JS",
                            content = "I agree! Thanks for sharing.",
                            timestamp = "1 hour ago",
                            likes = 3
                        )
                    )
                ),
                onLikeClick = {},
                onReplyClick = {},
                onMoreClick = {}
            )

            // Notification Cards
            SectionTitle("Notification Cards")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
                NotificationCard(
                    title = "Payment Successful",
                    message = "Your payment of $99.99 was processed successfully",
                    type = NotificationType.Success,
                    timestamp = "5h ago"
                )
                NotificationCard(
                    title = "Warning",
                    message = "Your subscription will expire in 3 days",
                    type = NotificationType.Warning,
                    timestamp = "1d ago"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}
