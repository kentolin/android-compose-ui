package com.example.composeui.components.selection

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class DropdownItem<T>(
    val value: T,
    val label: String,
    val description: String? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> DropdownSelector(
    items: List<DropdownItem<T>>,
    selectedItem: DropdownItem<T>?,
    onItemSelected: (DropdownItem<T>) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String = "Select an option",
    enabled: Boolean = true
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { if (enabled) expanded = it },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selectedItem?.label ?: "",
            onValueChange = {},
            readOnly = true,
            label = label?.let { { Text(it) } },
            placeholder = { Text(placeholder) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth(),
            enabled = enabled
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(item.label)
                            if (item.description != null) {
                                Text(
                                    text = item.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    },
                    onClick = {
                        onItemSelected(item)
                        expanded = false
                    },
                    trailingIcon = if (selectedItem?.value == item.value) {
                        {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    } else null
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleDropdown(
    items: List<String>,
    selectedItem: String?,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String = "Select an option",
    enabled: Boolean = true
) {
    val dropdownItems = items.map { DropdownItem(value = it, label = it) }
    val selectedDropdownItem = dropdownItems.find { it.value == selectedItem }

    DropdownSelector(
        items = dropdownItems,
        selectedItem = selectedDropdownItem,
        onItemSelected = { onItemSelected(it.value) },
        modifier = modifier,
        label = label,
        placeholder = placeholder,
        enabled = enabled
    )
}

@Preview(showBackground = true)
@Composable
private fun DropdownSelectorPreview() {
    val items = listOf(
        DropdownItem("us", "United States", "North America"),
        DropdownItem("uk", "United Kingdom", "Europe"),
        DropdownItem("ca", "Canada", "North America"),
        DropdownItem("au", "Australia", "Oceania")
    )
    var selectedItem by remember { mutableStateOf<DropdownItem<String>?>(null) }

    DropdownSelector(
        items = items,
        selectedItem = selectedItem,
        onItemSelected = { selectedItem = it },
        label = "Country",
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun SimpleDropdownPreview() {
    val items = listOf("Small", "Medium", "Large", "Extra Large")
    var selectedItem by remember { mutableStateOf<String?>(null) }

    SimpleDropdown(
        items = items,
        selectedItem = selectedItem,
        onItemSelected = { selectedItem = it },
        label = "Size",
        modifier = Modifier.padding(16.dp)
    )
}
