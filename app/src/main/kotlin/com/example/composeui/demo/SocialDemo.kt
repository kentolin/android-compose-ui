package com.example.composeui.demo

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.example.composeui.components.navigation.TopAppBarComponent
import com.example.composeui.components.social.CompactUserCard
import com.example.composeui.components.social.FollowButton
import com.example.composeui.components.social.ProfileData
import com.example.composeui.components.social.ProfileHeader
import com.example.composeui.components.social.SocialStats
import com.example.composeui.components.social.StoryCircle
import com.example.composeui.components.social.UserCard
import com.example.composeui.components.social.UserData
import com.example.composeui.components.social.UserListItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SocialDemo(modifier: Modifier = Modifier) {
    var isFollowing by remember { mutableStateOf(false) }
    var followingUsers by remember { mutableStateOf(setOf("2")) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Social")

        // Profile Header
        ProfileHeader(
            profile = ProfileData(
                name = "John Doe",
                username = "johndoe",
                bio = "Software developer | Coffee enthusiast | Building awesome apps with Compose",
                avatarInitials = "JD",
                isVerified = true,
                followers = 12500,
                following = 890,
                posts = 142,
                isFollowing = isFollowing
            ),
            onFollowClick = { isFollowing = !isFollowing }
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Story Circles
            SectionTitle("Stories")
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StoryCircle(
                    initials = "YO",
                    hasUnseenStory = false,
                    onClick = {},
                    name = "Your Story"
                )
                StoryCircle(
                    initials = "JD",
                    hasUnseenStory = true,
                    onClick = {},
                    name = "John"
                )
                StoryCircle(
                    initials = "AB",
                    hasUnseenStory = true,
                    onClick = {},
                    name = "Alice"
                )
                StoryCircle(
                    initials = "MK",
                    hasUnseenStory = false,
                    onClick = {},
                    name = "Mike"
                )
                StoryCircle(
                    initials = "SR",
                    hasUnseenStory = true,
                    onClick = {},
                    name = "Sarah"
                )
            }

            // Social Stats
            SectionTitle("Social Stats")
            SocialStats(
                followers = 12500,
                following = 890,
                posts = 142,
                onFollowersClick = {},
                onFollowingClick = {},
                onPostsClick = {}
            )

            // Follow Button
            SectionTitle("Follow Button")
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                FollowButton(
                    isFollowing = false,
                    onClick = {}
                )
                FollowButton(
                    isFollowing = true,
                    onClick = {}
                )
            }

            // User Cards
            SectionTitle("User Cards")
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                UserCard(
                    user = UserData(
                        id = "1",
                        name = "Jane Smith",
                        username = "janesmith",
                        avatarInitials = "JS",
                        isVerified = true,
                        isOnline = true,
                        mutualFollowers = 12,
                        isFollowing = "1" in followingUsers
                    ),
                    onClick = {},
                    onFollowClick = {
                        followingUsers = if ("1" in followingUsers) {
                            followingUsers - "1"
                        } else {
                            followingUsers + "1"
                        }
                    }
                )
                UserCard(
                    user = UserData(
                        id = "2",
                        name = "Bob Wilson",
                        username = "bobwilson",
                        avatarInitials = "BW",
                        isOnline = false,
                        mutualFollowers = 5,
                        isFollowing = "2" in followingUsers
                    ),
                    onClick = {},
                    onFollowClick = {
                        followingUsers = if ("2" in followingUsers) {
                            followingUsers - "2"
                        } else {
                            followingUsers + "2"
                        }
                    }
                )
            }

            // Compact User Cards
            SectionTitle("Compact User Cards")
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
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
                CompactUserCard(
                    user = UserData(
                        id = "3",
                        name = "Mike",
                        username = "mike",
                        avatarInitials = "MK",
                        isVerified = true
                    ),
                    onClick = {}
                )
            }

            // User List Items
            SectionTitle("User List Items")
            Column {
                UserListItem(
                    user = UserData(
                        id = "1",
                        name = "Emma Johnson",
                        username = "emmaj",
                        avatarInitials = "EJ",
                        isVerified = true,
                        isFollowing = false
                    ),
                    onClick = {},
                    onFollowClick = {}
                )
                HorizontalDivider()
                UserListItem(
                    user = UserData(
                        id = "2",
                        name = "David Lee",
                        username = "davidlee",
                        avatarInitials = "DL",
                        isFollowing = true
                    ),
                    onClick = {},
                    onFollowClick = {}
                )
                HorizontalDivider()
                UserListItem(
                    user = UserData(
                        id = "3",
                        name = "Sarah Connor",
                        username = "sarahc",
                        avatarInitials = "SC",
                        isVerified = true,
                        isFollowing = true
                    ),
                    onClick = {},
                    onFollowClick = {}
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
