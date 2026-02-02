package com.example.composeui.components.onboarding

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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Rocket
import androidx.compose.material.icons.filled.WavingHand
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeui.components.buttons.PrimaryButton
import com.example.composeui.components.buttons.TextButtonComponent

@Composable
fun WelcomeCard(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = Icons.Default.WavingHand,
    primaryActionLabel: String? = null,
    onPrimaryAction: (() -> Unit)? = null,
    secondaryActionLabel: String? = null,
    onSecondaryAction: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = containerColor
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top
            ) {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = contentColor,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = contentColor
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor.copy(alpha = 0.8f)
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
                            tint = contentColor.copy(alpha = 0.7f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            if (primaryActionLabel != null || secondaryActionLabel != null) {
                Spacer(modifier = Modifier.height(20.dp))
                Row {
                    if (secondaryActionLabel != null && onSecondaryAction != null) {
                        TextButtonComponent(
                            text = secondaryActionLabel,
                            onClick = onSecondaryAction
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    if (primaryActionLabel != null && onPrimaryAction != null) {
                        PrimaryButton(
                            text = primaryActionLabel,
                            onClick = onPrimaryAction
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GettingStartedCard(
    userName: String?,
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier,
    onDismiss: (() -> Unit)? = null
) {
    val greeting = if (userName != null) "Welcome, $userName!" else "Welcome!"

    WelcomeCard(
        title = greeting,
        message = "We're excited to have you here. Let's get you set up and explore what you can do.",
        icon = Icons.Default.Rocket,
        primaryActionLabel = "Get Started",
        onPrimaryAction = onGetStarted,
        secondaryActionLabel = "Maybe Later",
        onSecondaryAction = onDismiss,
        onDismiss = onDismiss,
        modifier = modifier
    )
}

@Composable
fun FeatureAnnouncementCard(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    actionLabel: String = "Learn More",
    onAction: () -> Unit = {},
    onDismiss: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    if (icon != null) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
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
                            tint = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            TextButtonComponent(
                text = actionLabel,
                onClick = onAction
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WelcomeCardPreview() {
    WelcomeCard(
        title = "Welcome to the app!",
        message = "We're glad you're here. Explore the features and make the most of your experience.",
        primaryActionLabel = "Explore",
        onPrimaryAction = {},
        onDismiss = {},
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun GettingStartedCardPreview() {
    GettingStartedCard(
        userName = "John",
        onGetStarted = {},
        onDismiss = {},
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun FeatureAnnouncementCardPreview() {
    FeatureAnnouncementCard(
        title = "New Feature: Dark Mode",
        description = "You can now switch to dark mode for a better viewing experience at night.",
        icon = Icons.Default.Rocket,
        onAction = {},
        onDismiss = {},
        modifier = Modifier.padding(16.dp)
    )
}
