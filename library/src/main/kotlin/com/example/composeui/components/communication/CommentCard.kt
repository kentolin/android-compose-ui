package com.example.composeui.components.communication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Reply
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeui.components.data.ExpandableText
import com.example.composeui.components.media.Avatar
import com.example.composeui.components.media.AvatarSize

data class CommentData(
    val id: String,
    val authorName: String,
    val authorInitials: String,
    val content: String,
    val timestamp: String,
    val likes: Int = 0,
    val isLiked: Boolean = false,
    val replies: List<CommentData> = emptyList()
)

@Composable
fun CommentCard(
    comment: CommentData,
    modifier: Modifier = Modifier,
    onLikeClick: ((String) -> Unit)? = null,
    onReplyClick: ((String) -> Unit)? = null,
    onMoreClick: ((String) -> Unit)? = null,
    showReplies: Boolean = true
) {
    Column(modifier = modifier.fillMaxWidth()) {
        CommentItem(
            comment = comment,
            onLikeClick = onLikeClick,
            onReplyClick = onReplyClick,
            onMoreClick = onMoreClick
        )

        if (showReplies && comment.replies.isNotEmpty()) {
            Column(
                modifier = Modifier.padding(start = 48.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                comment.replies.forEach { reply ->
                    CommentItem(
                        comment = reply,
                        onLikeClick = onLikeClick,
                        onReplyClick = onReplyClick,
                        onMoreClick = onMoreClick,
                        isReply = true
                    )
                }
            }
        }
    }
}

@Composable
private fun CommentItem(
    comment: CommentData,
    modifier: Modifier = Modifier,
    onLikeClick: ((String) -> Unit)? = null,
    onReplyClick: ((String) -> Unit)? = null,
    onMoreClick: ((String) -> Unit)? = null,
    isReply: Boolean = false
) {
    Row(modifier = modifier.fillMaxWidth()) {
        Avatar(
            initials = comment.authorInitials,
            size = if (isReply) AvatarSize.Small else AvatarSize.Medium
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = comment.authorName,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = comment.timestamp,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (onMoreClick != null) {
                    IconButton(
                        onClick = { onMoreClick(comment.id) },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More options",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            ExpandableText(
                text = comment.content,
                minimizedMaxLines = 3,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Actions
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Like button
                Row(
                    modifier = Modifier
                        .clickable(enabled = onLikeClick != null) {
                            onLikeClick?.invoke(comment.id)
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (comment.isLiked) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = "Like",
                        modifier = Modifier.size(18.dp),
                        tint = if (comment.isLiked) {
                            Color(0xFFE91E63)
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    if (comment.likes > 0) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = comment.likes.toString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Reply button
                if (onReplyClick != null) {
                    Row(
                        modifier = Modifier.clickable { onReplyClick(comment.id) },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Reply,
                            contentDescription = "Reply",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Reply",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CommentCardPreview() {
    val comment = CommentData(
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
    )

    CommentCard(
        comment = comment,
        onLikeClick = {},
        onReplyClick = {},
        onMoreClick = {},
        modifier = Modifier.padding(16.dp)
    )
}
