package com.example.composeui.components.feedback

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun SuccessAnimation(
    visible: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 80.dp,
    color: Color = Color(0xFF4CAF50),
    onAnimationEnd: () -> Unit = {}
) {
    val scale = remember { Animatable(0f) }
    val checkProgress = remember { Animatable(0f) }

    LaunchedEffect(visible) {
        if (visible) {
            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
            checkProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(300, easing = FastOutSlowInEasing)
            )
            delay(500)
            onAnimationEnd()
        } else {
            scale.snapTo(0f)
            checkProgress.snapTo(0f)
        }
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(),
        exit = fadeOut() + scaleOut()
    ) {
        Box(
            modifier = modifier.size(size),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier
                    .size(size)
                    .scale(scale.value)
            ) {
                // Circle
                drawCircle(
                    color = color,
                    radius = size.toPx() / 2 - 4.dp.toPx()
                )

                // Checkmark
                val strokeWidth = 4.dp.toPx()
                val centerX = this.size.width / 2
                val centerY = this.size.height / 2
                val checkSize = this.size.width * 0.3f

                val startX = centerX - checkSize * 0.5f
                val startY = centerY
                val midX = centerX - checkSize * 0.1f
                val midY = centerY + checkSize * 0.4f
                val endX = centerX + checkSize * 0.5f
                val endY = centerY - checkSize * 0.3f

                val progress = checkProgress.value

                if (progress > 0) {
                    // First stroke of checkmark
                    val firstProgress = (progress * 2).coerceAtMost(1f)
                    if (firstProgress > 0) {
                        drawLine(
                            color = Color.White,
                            start = Offset(startX, startY),
                            end = Offset(
                                startX + (midX - startX) * firstProgress,
                                startY + (midY - startY) * firstProgress
                            ),
                            strokeWidth = strokeWidth,
                            cap = StrokeCap.Round
                        )
                    }

                    // Second stroke of checkmark
                    val secondProgress = ((progress - 0.5f) * 2).coerceIn(0f, 1f)
                    if (secondProgress > 0) {
                        drawLine(
                            color = Color.White,
                            start = Offset(midX, midY),
                            end = Offset(
                                midX + (endX - midX) * secondProgress,
                                midY + (endY - midY) * secondProgress
                            ),
                            strokeWidth = strokeWidth,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ErrorAnimation(
    visible: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 80.dp,
    color: Color = Color(0xFFF44336),
    onAnimationEnd: () -> Unit = {}
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy
            )
        ),
        exit = fadeOut() + scaleOut()
    ) {
        LaunchedEffect(visible) {
            if (visible) {
                delay(1500)
                onAnimationEnd()
            }
        }

        Surface(
            modifier = modifier.size(size),
            shape = CircleShape,
            color = color
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Error",
                    tint = Color.White,
                    modifier = Modifier.size(size * 0.5f)
                )
            }
        }
    }
}

@Composable
fun PulseAnimation(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    size: Dp = 24.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )
    val alpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Box(
        modifier = modifier
            .size(size)
            .scale(scale),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.size(size),
            shape = CircleShape,
            color = color.copy(alpha = alpha)
        ) {}
    }
}

@Composable
fun ResultAnimation(
    isSuccess: Boolean,
    visible: Boolean,
    modifier: Modifier = Modifier,
    message: String? = null,
    onAnimationEnd: () -> Unit = {}
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isSuccess) {
            SuccessAnimation(
                visible = visible,
                onAnimationEnd = onAnimationEnd
            )
        } else {
            ErrorAnimation(
                visible = visible,
                onAnimationEnd = onAnimationEnd
            )
        }

        if (message != null && visible) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SuccessAnimationPreview() {
    var visible by remember { mutableStateOf(true) }
    SuccessAnimation(
        visible = visible,
        modifier = Modifier.padding(32.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun ErrorAnimationPreview() {
    ErrorAnimation(
        visible = true,
        modifier = Modifier.padding(32.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun PulseAnimationPreview() {
    PulseAnimation(
        modifier = Modifier.padding(32.dp),
        size = 48.dp
    )
}

@Preview(showBackground = true)
@Composable
private fun ResultAnimationPreview() {
    ResultAnimation(
        isSuccess = true,
        visible = true,
        message = "Payment Successful!",
        modifier = Modifier.padding(32.dp)
    )
}
