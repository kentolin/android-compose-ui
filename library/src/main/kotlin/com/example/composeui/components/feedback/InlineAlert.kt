package com.example.composeui.components.feedback

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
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

enum class AlertType {
    Info, Success, Warning, Error
}

@Composable
fun InlineAlert(
    message: String,
    type: AlertType,
    modifier: Modifier = Modifier,
    title: String? = null,
    onDismiss: (() -> Unit)? = null
) {
    val (icon, iconColor, backgroundColor) = when (type) {
        AlertType.Info -> Triple(
            Icons.Default.Info,
            Color(0xFF2196F3),
            Color(0xFF2196F3).copy(alpha = 0.1f)
        )
        AlertType.Success -> Triple(
            Icons.Default.CheckCircle,
            Color(0xFF4CAF50),
            Color(0xFF4CAF50).copy(alpha = 0.1f)
        )
        AlertType.Warning -> Triple(
            Icons.Default.Warning,
            Color(0xFFFFA000),
            Color(0xFFFFA000).copy(alpha = 0.1f)
        )
        AlertType.Error -> Triple(
            Icons.Default.Error,
            Color(0xFFF44336),
            Color(0xFFF44336).copy(alpha = 0.1f)
        )
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = type.name,
                tint = iconColor,
                modifier = Modifier.size(20.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                if (title != null) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = iconColor
                    )
                }
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (onDismiss != null) {
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(20.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Dismiss",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun InfoAlert(
    message: String,
    modifier: Modifier = Modifier,
    title: String? = null,
    onDismiss: (() -> Unit)? = null
) {
    InlineAlert(
        message = message,
        type = AlertType.Info,
        modifier = modifier,
        title = title,
        onDismiss = onDismiss
    )
}

@Composable
fun SuccessAlert(
    message: String,
    modifier: Modifier = Modifier,
    title: String? = null,
    onDismiss: (() -> Unit)? = null
) {
    InlineAlert(
        message = message,
        type = AlertType.Success,
        modifier = modifier,
        title = title,
        onDismiss = onDismiss
    )
}

@Composable
fun WarningAlert(
    message: String,
    modifier: Modifier = Modifier,
    title: String? = null,
    onDismiss: (() -> Unit)? = null
) {
    InlineAlert(
        message = message,
        type = AlertType.Warning,
        modifier = modifier,
        title = title,
        onDismiss = onDismiss
    )
}

@Composable
fun ErrorAlert(
    message: String,
    modifier: Modifier = Modifier,
    title: String? = null,
    onDismiss: (() -> Unit)? = null
) {
    InlineAlert(
        message = message,
        type = AlertType.Error,
        modifier = modifier,
        title = title,
        onDismiss = onDismiss
    )
}

@Preview(showBackground = true)
@Composable
private fun InlineAlertPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
    ) {
        InfoAlert(
            title = "Information",
            message = "This is an informational message.",
            onDismiss = {}
        )
        SuccessAlert(
            title = "Success",
            message = "Your changes have been saved successfully."
        )
        WarningAlert(
            title = "Warning",
            message = "Please review your information before continuing."
        )
        ErrorAlert(
            title = "Error",
            message = "Something went wrong. Please try again."
        )
    }
}
