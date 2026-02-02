package com.example.composeui.components.feedback

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarDefaults
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

enum class SnackbarType {
    Default,
    Success,
    Error,
    Warning
}

@Composable
fun CustomSnackbar(
    snackbarData: SnackbarData,
    modifier: Modifier = Modifier,
    type: SnackbarType = SnackbarType.Default,
    shape: Shape = SnackbarDefaults.shape
) {
    val containerColor = when (type) {
        SnackbarType.Default -> SnackbarDefaults.color
        SnackbarType.Success -> Color(0xFF4CAF50)
        SnackbarType.Error -> MaterialTheme.colorScheme.errorContainer
        SnackbarType.Warning -> Color(0xFFFFA000)
    }

    val contentColor = when (type) {
        SnackbarType.Default -> SnackbarDefaults.contentColor
        SnackbarType.Success -> Color.White
        SnackbarType.Error -> MaterialTheme.colorScheme.onErrorContainer
        SnackbarType.Warning -> Color.Black
    }

    Snackbar(
        snackbarData = snackbarData,
        modifier = modifier,
        shape = shape,
        containerColor = containerColor,
        contentColor = contentColor,
        actionColor = contentColor
    )
}

@Composable
fun SnackbarHostComponent(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    snackbar: @Composable (SnackbarData) -> Unit = { snackbarData ->
        CustomSnackbar(snackbarData = snackbarData)
    }
) {
    SnackbarHost(
        hostState = hostState,
        modifier = modifier,
        snackbar = snackbar
    )
}

suspend fun SnackbarHostState.showSnackbar(
    message: String,
    actionLabel: String? = null,
    duration: SnackbarDuration = SnackbarDuration.Short,
    onAction: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    val result = showSnackbar(
        message = message,
        actionLabel = actionLabel,
        duration = duration
    )
    when (result) {
        SnackbarResult.ActionPerformed -> onAction?.invoke()
        SnackbarResult.Dismissed -> onDismiss?.invoke()
    }
}

@Preview(showBackground = true)
@Composable
private fun SnackbarPreview() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    TextButton(onClick = {
        scope.launch {
            snackbarHostState.showSnackbar(
                message = "This is a snackbar message",
                actionLabel = "Undo"
            )
        }
    }) {
        Text("Show Snackbar")
    }

    SnackbarHostComponent(
        hostState = snackbarHostState,
        modifier = Modifier.padding(16.dp)
    )
}
