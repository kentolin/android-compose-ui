package com.example.composeui.components.data

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ExpandableText(
    text: String,
    modifier: Modifier = Modifier,
    minimizedMaxLines: Int = 3,
    expandText: String = "Read more",
    collapseText: String = "Show less",
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    toggleColor: Color = MaterialTheme.colorScheme.primary
) {
    var isExpanded by remember { mutableStateOf(false) }
    var hasOverflow by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.animateContentSize()
    ) {
        Text(
            text = text,
            style = style,
            color = color,
            maxLines = if (isExpanded) Int.MAX_VALUE else minimizedMaxLines,
            overflow = TextOverflow.Ellipsis,
            onTextLayout = { textLayoutResult ->
                if (!isExpanded) {
                    hasOverflow = textLayoutResult.hasVisualOverflow
                }
            }
        )

        if (hasOverflow || isExpanded) {
            Text(
                text = if (isExpanded) collapseText else expandText,
                style = MaterialTheme.typography.labelMedium,
                color = toggleColor,
                modifier = Modifier
                    .clickable { isExpanded = !isExpanded }
                    .padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun ExpandableTextInline(
    text: String,
    modifier: Modifier = Modifier,
    minimizedMaxLines: Int = 3,
    expandText: String = "... Read more",
    collapseText: String = " Show less",
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    toggleColor: Color = MaterialTheme.colorScheme.primary
) {
    var isExpanded by remember { mutableStateOf(false) }
    var hasOverflow by remember { mutableStateOf(false) }
    var lastVisibleCharIndex by remember { mutableStateOf(0) }

    if (isExpanded) {
        val annotatedString = buildAnnotatedString {
            append(text)
            withStyle(SpanStyle(color = toggleColor)) {
                append(collapseText)
            }
        }
        Text(
            text = annotatedString,
            style = style,
            color = color,
            modifier = modifier.clickable { isExpanded = false }
        )
    } else {
        Text(
            text = text,
            style = style,
            color = color,
            maxLines = minimizedMaxLines,
            overflow = TextOverflow.Ellipsis,
            onTextLayout = { textLayoutResult ->
                hasOverflow = textLayoutResult.hasVisualOverflow
                if (hasOverflow) {
                    lastVisibleCharIndex = textLayoutResult.getLineEnd(minimizedMaxLines - 1, true)
                }
            },
            modifier = modifier.then(
                if (hasOverflow) {
                    Modifier.clickable { isExpanded = true }
                } else Modifier
            )
        )

        if (hasOverflow) {
            Text(
                text = expandText,
                style = MaterialTheme.typography.labelMedium,
                color = toggleColor,
                modifier = Modifier
                    .clickable { isExpanded = true }
                    .padding(top = 2.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ExpandableTextPreview() {
    ExpandableText(
        text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur.",
        minimizedMaxLines = 2,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun ExpandableTextShortPreview() {
    ExpandableText(
        text = "This is a short text that doesn't need expanding.",
        minimizedMaxLines = 3,
        modifier = Modifier.padding(16.dp)
    )
}
