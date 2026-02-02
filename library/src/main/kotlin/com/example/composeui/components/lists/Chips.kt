package com.example.composeui.components.lists

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ElevatedAssistChip
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.ElevatedSuggestionChip
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ChipComponent(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true
) {
    AssistChip(
        onClick = onClick,
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        leadingIcon = leadingIcon?.let {
            {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    )
}

@Composable
fun FilterChipComponent(
    label: String,
    selected: Boolean,
    onSelectedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true
) {
    FilterChip(
        selected = selected,
        onClick = { onSelectedChange(!selected) },
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        leadingIcon = if (selected) {
            {
                Icon(
                    imageVector = Icons.Default.Done,
                    contentDescription = null,
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        } else leadingIcon?.let {
            {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        }
    )
}

@Composable
fun InputChipComponent(
    label: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true
) {
    InputChip(
        selected = false,
        onClick = onDismiss,
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        leadingIcon = leadingIcon?.let {
            {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    modifier = Modifier.size(InputChipDefaults.IconSize)
                )
            }
        },
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Remove",
                modifier = Modifier.size(InputChipDefaults.IconSize)
            )
        }
    )
}

@Composable
fun SuggestionChipComponent(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true
) {
    SuggestionChip(
        onClick = onClick,
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        icon = icon?.let {
            {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    )
}

@Composable
fun SelectableChip(
    label: String,
    selected: Boolean,
    onSelectionChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    ElevatedFilterChip(
        selected = selected,
        onClick = { onSelectionChanged(!selected) },
        label = { Text(label) },
        modifier = modifier,
        enabled = enabled,
        leadingIcon = if (selected) {
            {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        } else null
    )
}

@Composable
fun ChipGroup(
    chips: List<String>,
    selectedChips: Set<String>,
    onChipSelected: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
    singleSelection: Boolean = false
) {
    Row(
        modifier = modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        chips.forEach { chip ->
            val isSelected = chip in selectedChips
            FilterChipComponent(
                label = chip,
                selected = isSelected,
                onSelectedChange = { selected ->
                    if (singleSelection) {
                        onChipSelected(chip, true)
                    } else {
                        onChipSelected(chip, selected)
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChipPreview() {
    Row(modifier = Modifier.padding(16.dp)) {
        ChipComponent(
            label = "Assist",
            onClick = {},
            leadingIcon = Icons.Default.Star
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FilterChipPreview() {
    var selected by remember { mutableStateOf(false) }
    Row(modifier = Modifier.padding(16.dp)) {
        FilterChipComponent(
            label = "Filter",
            selected = selected,
            onSelectedChange = { selected = it }
        )
        Spacer(modifier = Modifier.width(8.dp))
        FilterChipComponent(
            label = "Selected",
            selected = true,
            onSelectedChange = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun InputChipPreview() {
    Row(modifier = Modifier.padding(16.dp)) {
        InputChipComponent(
            label = "Tag",
            onDismiss = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ChipGroupPreview() {
    var selectedChips by remember { mutableStateOf(setOf("All")) }
    ChipGroup(
        chips = listOf("All", "Active", "Completed", "Archived"),
        selectedChips = selectedChips,
        onChipSelected = { chip, selected ->
            selectedChips = if (selected) {
                selectedChips + chip
            } else {
                selectedChips - chip
            }
        },
        modifier = Modifier.padding(16.dp)
    )
}
