package com.example.composeui.components.media

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class AvatarSize(val size: Dp, val fontSize: Int) {
    Small(32.dp, 12),
    Medium(40.dp, 14),
    Large(56.dp, 20),
    ExtraLarge(72.dp, 28)
}

@Composable
fun Avatar(
    modifier: Modifier = Modifier,
    size: AvatarSize = AvatarSize.Medium,
    initials: String? = null,
    icon: ImageVector = Icons.Default.Person,
    backgroundColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    borderColor: Color? = null,
    borderWidth: Dp = 2.dp
) {
    Box(
        modifier = modifier
            .size(size.size)
            .clip(CircleShape)
            .background(backgroundColor)
            .then(
                if (borderColor != null) {
                    Modifier.border(borderWidth, borderColor, CircleShape)
                } else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        if (initials != null) {
            Text(
                text = initials.take(2).uppercase(),
                color = contentColor,
                fontSize = size.fontSize.sp,
                fontWeight = FontWeight.Medium
            )
        } else {
            Icon(
                imageVector = icon,
                contentDescription = "Avatar",
                modifier = Modifier.size(size.size * 0.5f),
                tint = contentColor
            )
        }
    }
}

@Composable
fun AvatarWithStatus(
    modifier: Modifier = Modifier,
    size: AvatarSize = AvatarSize.Medium,
    initials: String? = null,
    isOnline: Boolean = false,
    backgroundColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    Box(modifier = modifier) {
        Avatar(
            size = size,
            initials = initials,
            backgroundColor = backgroundColor,
            contentColor = contentColor
        )
        if (isOnline) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(size.size * 0.3f)
                    .clip(CircleShape)
                    .background(Color(0xFF4CAF50))
                    .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape)
            )
        }
    }
}

@Composable
fun AvatarGroup(
    count: Int,
    modifier: Modifier = Modifier,
    size: AvatarSize = AvatarSize.Medium,
    maxVisible: Int = 3,
    overlap: Dp = 12.dp,
    avatarContent: @Composable (index: Int) -> Unit = { index ->
        Avatar(
            size = size,
            initials = (index + 1).toString(),
            borderColor = MaterialTheme.colorScheme.surface
        )
    }
) {
    val visibleCount = minOf(count, maxVisible)
    val remaining = count - visibleCount

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy((-overlap))
    ) {
        repeat(visibleCount) { index ->
            Box(modifier = Modifier.offset(x = (-overlap) * index)) {
                avatarContent(index)
            }
        }
        if (remaining > 0) {
            Box(
                modifier = Modifier
                    .offset(x = (-overlap) * visibleCount)
                    .size(size.size)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .border(2.dp, MaterialTheme.colorScheme.surface, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+$remaining",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = size.fontSize.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun InitialsFromName(name: String): String {
    val parts = name.trim().split(" ")
    return when {
        parts.size >= 2 -> "${parts.first().firstOrNull() ?: ""}${parts.last().firstOrNull() ?: ""}"
        parts.isNotEmpty() -> parts.first().take(2)
        else -> ""
    }.uppercase()
}

@Preview(showBackground = true)
@Composable
private fun AvatarPreview() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Avatar(size = AvatarSize.Small)
        Avatar(size = AvatarSize.Medium, initials = "JD")
        Avatar(size = AvatarSize.Large, initials = "AB")
        Avatar(size = AvatarSize.ExtraLarge, initials = "XY")
    }
}

@Preview(showBackground = true)
@Composable
private fun AvatarWithStatusPreview() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AvatarWithStatus(
            initials = "JD",
            isOnline = true
        )
        AvatarWithStatus(
            initials = "AB",
            isOnline = false
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AvatarGroupPreview() {
    AvatarGroup(
        count = 7,
        maxVisible = 4,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun AvatarColorVariantsPreview() {
    val colors = listOf(
        Color(0xFFE57373) to Color.White,
        Color(0xFF81C784) to Color.White,
        Color(0xFF64B5F6) to Color.White,
        Color(0xFFFFD54F) to Color.Black
    )

    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        colors.forEachIndexed { index, (bg, content) ->
            Avatar(
                initials = listOf("JD", "AB", "CD", "EF")[index],
                backgroundColor = bg,
                contentColor = content
            )
        }
    }
}
