package com.example.composeui.components.media

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class ImageState {
    Loading,
    Success,
    Error,
    Empty
}

@Composable
fun ImagePlaceholder(
    modifier: Modifier = Modifier,
    state: ImageState = ImageState.Empty,
    shape: Shape = RoundedCornerShape(8.dp),
    backgroundColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    contentColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    icon: ImageVector = Icons.Default.Image,
    iconSize: Dp = 48.dp
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        when (state) {
            ImageState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.size(32.dp),
                    color = contentColor,
                    strokeWidth = 3.dp
                )
            }
            ImageState.Error -> {
                Icon(
                    imageVector = Icons.Default.BrokenImage,
                    contentDescription = "Error loading image",
                    modifier = Modifier.size(iconSize),
                    tint = contentColor.copy(alpha = 0.6f)
                )
            }
            ImageState.Empty, ImageState.Success -> {
                Icon(
                    imageVector = icon,
                    contentDescription = "Image placeholder",
                    modifier = Modifier.size(iconSize),
                    tint = contentColor.copy(alpha = 0.6f)
                )
            }
        }
    }
}

@Composable
fun ImageContainer(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(8.dp),
    aspectRatio: Float? = null,
    isLoading: Boolean = false,
    isError: Boolean = false,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .then(
                if (aspectRatio != null) Modifier.aspectRatio(aspectRatio)
                else Modifier
            )
            .clip(shape),
        contentAlignment = Alignment.Center
    ) {
        when {
            isLoading -> {
                ImagePlaceholder(
                    state = ImageState.Loading,
                    shape = shape,
                    modifier = Modifier.fillMaxSize()
                )
            }
            isError -> {
                ImagePlaceholder(
                    state = ImageState.Error,
                    shape = shape,
                    modifier = Modifier.fillMaxSize()
                )
            }
            else -> {
                content()
            }
        }
    }
}

@Composable
fun ThumbnailImage(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    shape: Shape = RoundedCornerShape(8.dp),
    state: ImageState = ImageState.Empty
) {
    ImagePlaceholder(
        modifier = modifier.size(size),
        state = state,
        shape = shape,
        iconSize = size * 0.5f
    )
}

@Preview(showBackground = true)
@Composable
private fun ImagePlaceholderPreview() {
    ImagePlaceholder(
        modifier = Modifier
            .padding(16.dp)
            .size(200.dp),
        state = ImageState.Empty
    )
}

@Preview(showBackground = true)
@Composable
private fun ImagePlaceholderLoadingPreview() {
    ImagePlaceholder(
        modifier = Modifier
            .padding(16.dp)
            .size(200.dp),
        state = ImageState.Loading
    )
}

@Preview(showBackground = true)
@Composable
private fun ImagePlaceholderErrorPreview() {
    ImagePlaceholder(
        modifier = Modifier
            .padding(16.dp)
            .size(200.dp),
        state = ImageState.Error
    )
}

@Preview(showBackground = true)
@Composable
private fun ThumbnailImagePreview() {
    ThumbnailImage(
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun ImageContainerPreview() {
    ImageContainer(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        aspectRatio = 16f / 9f,
        isLoading = true
    ) {
        // Actual image would go here
    }
}
