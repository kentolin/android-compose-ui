package com.example.composeui.components.selection

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun RatingBar(
    rating: Float,
    onRatingChanged: ((Float) -> Unit)? = null,
    modifier: Modifier = Modifier,
    maxRating: Int = 5,
    starSize: Dp = 32.dp,
    starSpacing: Dp = 4.dp,
    activeColor: Color = Color(0xFFFFC107),
    inactiveColor: Color = MaterialTheme.colorScheme.outlineVariant,
    allowHalfRating: Boolean = true,
    isIndicator: Boolean = onRatingChanged == null
) {
    var rowWidth by remember { mutableFloatStateOf(0f) }

    Row(
        modifier = modifier
            .onSizeChanged { rowWidth = it.width.toFloat() }
            .then(
                if (!isIndicator && onRatingChanged != null) {
                    Modifier.pointerInput(Unit) {
                        detectTapGestures { offset ->
                            val starWidth = rowWidth / maxRating
                            val newRating = (offset.x / starWidth).coerceIn(0f, maxRating.toFloat())
                            val adjustedRating = if (allowHalfRating) {
                                (newRating * 2).toInt() / 2f
                            } else {
                                newRating.toInt().toFloat()
                            }
                            onRatingChanged(adjustedRating.coerceIn(0f, maxRating.toFloat()))
                        }
                    }
                } else Modifier
            ),
        horizontalArrangement = Arrangement.spacedBy(starSpacing)
    ) {
        repeat(maxRating) { index ->
            val starRating = index + 1
            val icon = when {
                rating >= starRating -> Icons.Default.Star
                rating >= starRating - 0.5f && allowHalfRating -> Icons.Default.StarHalf
                else -> Icons.Default.StarBorder
            }
            val color = if (rating >= starRating - 0.5f) activeColor else inactiveColor

            Icon(
                imageVector = icon,
                contentDescription = "Star $starRating",
                tint = color,
                modifier = Modifier
                    .size(starSize)
                    .then(
                        if (!isIndicator && onRatingChanged != null) {
                            Modifier.clickable {
                                val newRating = if (rating == starRating.toFloat()) {
                                    (starRating - 1).toFloat()
                                } else {
                                    starRating.toFloat()
                                }
                                onRatingChanged(newRating)
                            }
                        } else Modifier
                    )
            )
        }
    }
}

@Composable
fun RatingBarWithLabel(
    rating: Float,
    modifier: Modifier = Modifier,
    maxRating: Int = 5,
    starSize: Dp = 24.dp,
    activeColor: Color = Color(0xFFFFC107),
    showRatingValue: Boolean = true,
    ratingCount: Int? = null
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        RatingBar(
            rating = rating,
            maxRating = maxRating,
            starSize = starSize,
            activeColor = activeColor,
            isIndicator = true
        )
        if (showRatingValue) {
            Text(
                text = String.format("%.1f", rating),
                style = MaterialTheme.typography.titleMedium
            )
        }
        if (ratingCount != null) {
            Text(
                text = "($ratingCount)",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun RatingInput(
    rating: Float,
    onRatingChanged: (Float) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    showValue: Boolean = true
) {
    Column(modifier = modifier) {
        if (label != null) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(top = if (label != null) 8.dp else 0.dp)
        ) {
            RatingBar(
                rating = rating,
                onRatingChanged = onRatingChanged,
                starSize = 36.dp
            )
            if (showValue) {
                Text(
                    text = if (rating == 0f) "Tap to rate" else String.format("%.1f / 5", rating),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RatingBarPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        RatingBar(rating = 4.5f)
        RatingBar(rating = 3f)
        RatingBar(rating = 2.5f, activeColor = Color(0xFFE91E63))
    }
}

@Preview(showBackground = true)
@Composable
private fun RatingBarWithLabelPreview() {
    RatingBarWithLabel(
        rating = 4.2f,
        ratingCount = 1234,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun RatingInputPreview() {
    var rating by remember { mutableFloatStateOf(3.5f) }
    RatingInput(
        rating = rating,
        onRatingChanged = { rating = it },
        label = "Rate this product",
        modifier = Modifier.padding(16.dp)
    )
}
