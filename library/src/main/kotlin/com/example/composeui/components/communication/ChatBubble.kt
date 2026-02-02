package com.example.composeui.components.communication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.composeui.components.media.Avatar
import com.example.composeui.components.media.AvatarSize

enum class MessageStatus {
    Sending, Sent, Delivered, Read
}

@Composable
fun ChatBubble(
    message: String,
    isOutgoing: Boolean,
    modifier: Modifier = Modifier,
    timestamp: String? = null,
    status: MessageStatus? = null,
    maxWidth: Dp = 280.dp
) {
    val bubbleShape = if (isOutgoing) {
        RoundedCornerShape(16.dp, 4.dp, 16.dp, 16.dp)
    } else {
        RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp)
    }

    val backgroundColor = if (isOutgoing) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }

    val contentColor = if (isOutgoing) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (isOutgoing) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            modifier = Modifier.widthIn(max = maxWidth),
            shape = bubbleShape,
            color = backgroundColor
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor
                )

                if (timestamp != null || status != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.align(Alignment.End),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (timestamp != null) {
                            Text(
                                text = timestamp,
                                style = MaterialTheme.typography.labelSmall,
                                color = contentColor.copy(alpha = 0.7f)
                            )
                        }
                        if (isOutgoing && status != null) {
                            Spacer(modifier = Modifier.width(4.dp))
                            MessageStatusIcon(
                                status = status,
                                tint = contentColor.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MessageStatusIcon(
    status: MessageStatus,
    tint: Color,
    modifier: Modifier = Modifier
) {
    val icon = when (status) {
        MessageStatus.Sending -> Icons.Default.Schedule
        MessageStatus.Sent -> Icons.Default.Check
        MessageStatus.Delivered -> Icons.Default.DoneAll
        MessageStatus.Read -> Icons.Default.DoneAll
    }

    val iconTint = if (status == MessageStatus.Read) {
        Color(0xFF2196F3)
    } else {
        tint
    }

    Icon(
        imageVector = icon,
        contentDescription = status.name,
        modifier = modifier.size(14.dp),
        tint = iconTint
    )
}

@Composable
fun ChatBubbleWithAvatar(
    message: String,
    isOutgoing: Boolean,
    modifier: Modifier = Modifier,
    avatarInitials: String? = null,
    timestamp: String? = null,
    status: MessageStatus? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (isOutgoing) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!isOutgoing && avatarInitials != null) {
            Avatar(
                initials = avatarInitials,
                size = AvatarSize.Small
            )
            Spacer(modifier = Modifier.width(8.dp))
        }

        ChatBubble(
            message = message,
            isOutgoing = isOutgoing,
            timestamp = timestamp,
            status = status
        )

        if (isOutgoing && avatarInitials != null) {
            Spacer(modifier = Modifier.width(8.dp))
            Avatar(
                initials = avatarInitials,
                size = AvatarSize.Small
            )
        }
    }
}

@Composable
fun ChatConversation(
    messages: List<Triple<String, Boolean, String>>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        messages.forEach { (message, isOutgoing, time) ->
            ChatBubble(
                message = message,
                isOutgoing = isOutgoing,
                timestamp = time,
                status = if (isOutgoing) MessageStatus.Read else null
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatBubblePreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ChatBubble(
            message = "Hey! How are you doing?",
            isOutgoing = false,
            timestamp = "10:30 AM"
        )
        ChatBubble(
            message = "I'm doing great, thanks for asking! Just finished working on that project we discussed.",
            isOutgoing = true,
            timestamp = "10:32 AM",
            status = MessageStatus.Read
        )
        ChatBubble(
            message = "That's awesome! Can't wait to see it.",
            isOutgoing = false,
            timestamp = "10:33 AM"
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatBubbleWithAvatarPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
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
            status = MessageStatus.Delivered
        )
    }
}
