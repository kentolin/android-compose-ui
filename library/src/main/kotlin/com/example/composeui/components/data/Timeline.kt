package com.example.composeui.components.data

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class TimelineItem(
    val title: String,
    val description: String? = null,
    val timestamp: String? = null,
    val icon: ImageVector? = null,
    val isCompleted: Boolean = false,
    val isActive: Boolean = false
)

@Composable
fun Timeline(
    items: List<TimelineItem>,
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.outlineVariant,
    activeColor: Color = MaterialTheme.colorScheme.primary,
    completedColor: Color = Color(0xFF4CAF50)
) {
    Column(modifier = modifier) {
        items.forEachIndexed { index, item ->
            TimelineItemRow(
                item = item,
                isLast = index == items.lastIndex,
                lineColor = lineColor,
                activeColor = activeColor,
                completedColor = completedColor
            )
        }
    }
}

@Composable
private fun TimelineItemRow(
    item: TimelineItem,
    isLast: Boolean,
    lineColor: Color,
    activeColor: Color,
    completedColor: Color,
    modifier: Modifier = Modifier
) {
    val dotColor = when {
        item.isCompleted -> completedColor
        item.isActive -> activeColor
        else -> lineColor
    }

    Row(modifier = modifier.fillMaxWidth()) {
        // Timeline indicator
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Dot or icon
            Surface(
                modifier = Modifier.size(32.dp),
                shape = CircleShape,
                color = if (item.isCompleted || item.isActive) dotColor else Color.Transparent,
                border = if (!item.isCompleted && !item.isActive) {
                    androidx.compose.foundation.BorderStroke(2.dp, lineColor)
                } else null
            ) {
                Box(contentAlignment = Alignment.Center) {
                    when {
                        item.isCompleted -> {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Completed",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        item.icon != null -> {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = null,
                                tint = if (item.isActive) Color.White else lineColor,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            // Line
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(48.dp)
                        .background(lineColor)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Content
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = if (item.isActive) FontWeight.Bold else FontWeight.Normal,
                    color = if (item.isActive) activeColor else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                if (item.timestamp != null) {
                    Text(
                        text = item.timestamp,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (item.description != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun HorizontalTimeline(
    items: List<String>,
    currentStep: Int,
    modifier: Modifier = Modifier,
    activeColor: Color = MaterialTheme.colorScheme.primary,
    completedColor: Color = Color(0xFF4CAF50),
    inactiveColor: Color = MaterialTheme.colorScheme.outlineVariant
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, label ->
            val isCompleted = index < currentStep
            val isActive = index == currentStep

            val color = when {
                isCompleted -> completedColor
                isActive -> activeColor
                else -> inactiveColor
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    modifier = Modifier.size(28.dp),
                    shape = CircleShape,
                    color = if (isCompleted || isActive) color else Color.Transparent,
                    border = if (!isCompleted && !isActive) {
                        androidx.compose.foundation.BorderStroke(2.dp, inactiveColor)
                    } else null
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        if (isCompleted) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Completed",
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                        } else {
                            Text(
                                text = "${index + 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isActive) Color.White else inactiveColor
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isCompleted || isActive) color else inactiveColor
                )
            }

            if (index < items.lastIndex) {
                Box(
                    modifier = Modifier
                        .weight(0.5f)
                        .height(2.dp)
                        .background(if (index < currentStep) completedColor else inactiveColor)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TimelinePreview() {
    val items = listOf(
        TimelineItem(
            title = "Order Placed",
            description = "Your order has been confirmed",
            timestamp = "10:30 AM",
            icon = Icons.Default.ShoppingCart,
            isCompleted = true
        ),
        TimelineItem(
            title = "Payment Confirmed",
            description = "Payment received successfully",
            timestamp = "10:32 AM",
            icon = Icons.Default.Payment,
            isCompleted = true
        ),
        TimelineItem(
            title = "Shipped",
            description = "Your order is on the way",
            timestamp = "2:15 PM",
            icon = Icons.Default.LocalShipping,
            isActive = true
        ),
        TimelineItem(
            title = "Delivered",
            description = "Estimated delivery by tomorrow",
            icon = Icons.Default.Check
        )
    )

    Timeline(
        items = items,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun HorizontalTimelinePreview() {
    HorizontalTimeline(
        items = listOf("Cart", "Address", "Payment", "Confirm"),
        currentStep = 2,
        modifier = Modifier.padding(16.dp)
    )
}
