package com.example.composeui.components.social

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Verified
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeui.components.buttons.OutlinedButtonComponent
import com.example.composeui.components.buttons.PrimaryButton
import com.example.composeui.components.media.Avatar
import com.example.composeui.components.media.AvatarSize
import com.example.composeui.components.media.ImagePlaceholder
import com.example.composeui.components.media.ImageState

data class ProfileData(
    val name: String,
    val username: String,
    val bio: String? = null,
    val avatarInitials: String,
    val isVerified: Boolean = false,
    val followers: Int = 0,
    val following: Int = 0,
    val posts: Int = 0,
    val isFollowing: Boolean = false,
    val isOwnProfile: Boolean = false
)

@Composable
fun ProfileHeader(
    profile: ProfileData,
    modifier: Modifier = Modifier,
    onFollowClick: (() -> Unit)? = null,
    onEditClick: (() -> Unit)? = null,
    onSettingsClick: (() -> Unit)? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Cover image
        Box {
            ImagePlaceholder(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                shape = RoundedCornerShape(0.dp),
                state = ImageState.Empty
            )

            // Settings button
            if (profile.isOwnProfile && onSettingsClick != null) {
                IconButton(
                    onClick = onSettingsClick,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings"
                    )
                }
            }
        }

        // Profile info
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = (-40).dp)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                // Avatar
                Box {
                    Avatar(
                        initials = profile.avatarInitials,
                        size = AvatarSize.ExtraLarge,
                        borderColor = MaterialTheme.colorScheme.surface,
                        borderWidth = 4.dp
                    )
                }

                // Action buttons
                Row(
                    modifier = Modifier.padding(top = 48.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (profile.isOwnProfile) {
                        OutlinedButtonComponent(
                            text = "Edit Profile",
                            onClick = { onEditClick?.invoke() },
                            leadingIcon = Icons.Default.Edit
                        )
                    } else {
                        FollowButton(
                            isFollowing = profile.isFollowing,
                            onClick = { onFollowClick?.invoke() }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Name and username
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = profile.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                if (profile.isVerified) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = "Verified",
                        tint = Color(0xFF1DA1F2),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Text(
                text = "@${profile.username}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Bio
            if (profile.bio != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = profile.bio,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Stats
            SocialStats(
                followers = profile.followers,
                following = profile.following,
                posts = profile.posts
            )
        }
    }
}

@Composable
fun FollowButton(
    isFollowing: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (isFollowing) {
        OutlinedButtonComponent(
            text = "Following",
            onClick = onClick,
            modifier = modifier
        )
    } else {
        PrimaryButton(
            text = "Follow",
            onClick = onClick,
            modifier = modifier
        )
    }
}

@Composable
fun SocialStats(
    followers: Int,
    following: Int,
    posts: Int,
    modifier: Modifier = Modifier,
    onFollowersClick: (() -> Unit)? = null,
    onFollowingClick: (() -> Unit)? = null,
    onPostsClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        StatItem(
            value = formatCount(posts),
            label = "Posts",
            onClick = onPostsClick
        )
        StatItem(
            value = formatCount(followers),
            label = "Followers",
            onClick = onFollowersClick
        )
        StatItem(
            value = formatCount(following),
            label = "Following",
            onClick = onFollowingClick
        )
    }
}

@Composable
private fun StatItem(
    value: String,
    label: String,
    onClick: (() -> Unit)? = null
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = if (onClick != null) {
            Modifier.padding(4.dp)
        } else Modifier
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun formatCount(count: Int): String {
    return when {
        count >= 1_000_000 -> "${count / 1_000_000}M"
        count >= 1_000 -> "${count / 1_000}K"
        else -> count.toString()
    }
}

@Composable
fun StoryCircle(
    initials: String,
    hasUnseenStory: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    name: String? = null,
    size: AvatarSize = AvatarSize.Large
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .then(
                    if (hasUnseenStory) {
                        Modifier
                            .border(
                                width = 3.dp,
                                brush = androidx.compose.ui.graphics.Brush.linearGradient(
                                    colors = listOf(
                                        Color(0xFFFCAF45),
                                        Color(0xFFFF543E),
                                        Color(0xFFC13584)
                                    )
                                ),
                                shape = CircleShape
                            )
                            .padding(3.dp)
                    } else {
                        Modifier
                            .border(
                                width = 2.dp,
                                color = MaterialTheme.colorScheme.outlineVariant,
                                shape = CircleShape
                            )
                            .padding(2.dp)
                    }
                )
        ) {
            Surface(
                onClick = onClick,
                shape = CircleShape
            ) {
                Avatar(
                    initials = initials,
                    size = size
                )
            }
        }

        if (name != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileHeaderPreview() {
    ProfileHeader(
        profile = ProfileData(
            name = "John Doe",
            username = "johndoe",
            bio = "Software developer | Coffee enthusiast | Building awesome apps",
            avatarInitials = "JD",
            isVerified = true,
            followers = 12500,
            following = 890,
            posts = 142,
            isFollowing = false,
            isOwnProfile = false
        ),
        onFollowClick = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun SocialStatsPreview() {
    SocialStats(
        followers = 1234,
        following = 567,
        posts = 89,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun StoryCirclePreview() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        StoryCircle(
            initials = "JD",
            hasUnseenStory = true,
            onClick = {},
            name = "John"
        )
        StoryCircle(
            initials = "AB",
            hasUnseenStory = false,
            onClick = {},
            name = "Alice"
        )
    }
}
