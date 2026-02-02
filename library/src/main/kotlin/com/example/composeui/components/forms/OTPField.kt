package com.example.composeui.components.forms

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OTPField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    length: Int = 6,
    isError: Boolean = false,
    errorMessage: String? = null,
    cellSize: Dp = 48.dp,
    cellSpacing: Dp = 8.dp
) {
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Column(modifier = modifier) {
        BasicTextField(
            value = value,
            onValueChange = { newValue ->
                if (newValue.length <= length && newValue.all { it.isDigit() }) {
                    onValueChange(newValue)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            modifier = Modifier.focusRequester(focusRequester),
            decorationBox = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(cellSpacing)
                ) {
                    repeat(length) { index ->
                        val char = value.getOrNull(index)?.toString() ?: ""
                        val isFocused = value.length == index

                        OTPCell(
                            value = char,
                            isFocused = isFocused,
                            isError = isError,
                            size = cellSize
                        )
                    }
                }
            }
        )

        if (isError && errorMessage != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
private fun OTPCell(
    value: String,
    isFocused: Boolean,
    isError: Boolean,
    size: Dp,
    modifier: Modifier = Modifier
) {
    val borderColor = when {
        isError -> MaterialTheme.colorScheme.error
        isFocused -> MaterialTheme.colorScheme.primary
        value.isNotEmpty() -> MaterialTheme.colorScheme.outline
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    val borderWidth = if (isFocused) 2.dp else 1.dp

    Surface(
        modifier = modifier
            .size(size)
            .border(borderWidth, borderColor, RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp),
        color = if (value.isNotEmpty()) {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        } else {
            Color.Transparent
        }
    ) {
        Box(contentAlignment = Alignment.Center) {
            if (value.isNotEmpty()) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            } else if (isFocused) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(24.dp)
                        .padding(vertical = 4.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .width(2.dp)
                            .height(24.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {}
                }
            }
        }
    }
}

@Composable
fun OTPFieldWithLabel(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Enter verification code",
    length: Int = 6,
    isError: Boolean = false,
    errorMessage: String? = null,
    helperText: String? = null
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        if (helperText != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = helperText,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OTPField(
            value = value,
            onValueChange = onValueChange,
            length = length,
            isError = isError,
            errorMessage = errorMessage
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OTPFieldPreview() {
    var otp by remember { mutableStateOf("123") }
    OTPField(
        value = otp,
        onValueChange = { otp = it },
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun OTPFieldErrorPreview() {
    OTPField(
        value = "123456",
        onValueChange = {},
        isError = true,
        errorMessage = "Invalid code. Please try again.",
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun OTPFieldWithLabelPreview() {
    var otp by remember { mutableStateOf("") }
    OTPFieldWithLabel(
        value = otp,
        onValueChange = { otp = it },
        label = "Verification Code",
        helperText = "We sent a code to your email address",
        modifier = Modifier.padding(16.dp)
    )
}
