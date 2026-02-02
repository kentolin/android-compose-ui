package com.example.composeui.components.social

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeui.components.media.Avatar
import com.example.composeui.components.media.AvatarSize
import com.example.composeui.components.media.AvatarWithStatus

data class UserData(
    val id: String,
    val name: String,
    val username: String,
    val avatarInitials: String,
    val bio: String? = null,
    val isVerified: Boolean = false,
    val isOnline: Boolean = false,
    val isFollowing: Boolean = false,
    val mutualFollowers: Int = 0
)

@Composable
fun UserCard(
    user: UserData,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onFollowClick: (() -> Unit)? = null,
    onMoreClick: (() -> Unit)? = null,
    showFollowButton: Boolean = true
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AvatarWithStatus(
                initials = user.avatarInitials,
                isOnline = user.isOnline,
                size = AvatarSize.Medium
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (user.isVerified) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified",
                            tint = Color(0xFF1DA1F2),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(
                    text = "@${user.username}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (user.mutualFollowers > 0) {
                    Text(
                        text = "${user.mutualFollowers} mutual followers",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (showFollowButton && onFollowClick != null) {
                FollowButton(
                    isFollowing = user.isFollowing,
                    onClick = onFollowClick
                )
            }

            if (onMoreClick != null) {
                IconButton(
                    onClick = onMoreClick,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CompactUserCard(
    user: UserData,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .width(100.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Avatar(
                initials = user.avatarInitials,
                size = AvatarSize.Large
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = user.name,
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (user.isVerified) {
                    Spacer(modifier = Modifier.width(2.dp))
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = "Verified",
                        tint = Color(0xFF1DA1F2),
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
            Text(
                text = "@${user.username}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun UserListItem(
    user: UserData,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onFollowClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Avatar(
            initials = user.avatarInitials,
            size = AvatarSize.Medium
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = user.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                if (user.isVerified) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = "Verified",
                        tint = Color(0xFF1DA1F2),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Text(
                text = "@${user.username}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (onFollowClick != null) {
            FollowButton(
                isFollowing = user.isFollowing,
                onClick = onFollowClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun UserCardPreview() {
    UserCard(
        user = UserData(
            id = "1",
            name = "Jane Smith",
            username = "janesmith",
            avatarInitials = "JS",
            isVerified = true,
            isOnline = true,
            mutualFollowers = 12
        ),
        onClick = {},
        onFollowClick = {},
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun CompactUserCardPreview() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CompactUserCard(
            user = UserData(
                id = "1",
                name = "John",
                username = "john",
                avatarInitials = "JD",
                isVerified = true
            ),
            onClick = {}
        )
        CompactUserCard(
            user = UserData(
                id = "2",
                name = "Alice",
                username = "alice",
                avatarInitials = "AB"
            ),
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun UserListItemPreview() {
    Column {
        UserListItem(
            user = UserData(
                id = "1",
                name = "John Doe",
                username = "johndoe",
                avatarInitials = "JD",
                isVerified = true
            ),
            onClick = {},
            onFollowClick = {}
        )
        UserListItem(
            user = UserData(
                id = "2",
                name = "Jane Smith",
                username = "janesmith",
                avatarInitials = "JS",
                isFollowing = true
            ),
            onClick = {},
            onFollowClick = {}
        )
    }
}
