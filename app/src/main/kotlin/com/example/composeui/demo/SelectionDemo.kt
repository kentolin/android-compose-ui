package com.example.composeui.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.composeui.components.navigation.TopAppBarComponent
import com.example.composeui.components.selection.ColorPicker
import com.example.composeui.components.selection.ColorPickerWithPreview
import com.example.composeui.components.selection.CompactCounterButton
import com.example.composeui.components.selection.CounterButton
import com.example.composeui.components.selection.DropdownItem
import com.example.composeui.components.selection.DropdownSelector
import com.example.composeui.components.selection.IconSegmentedButton
import com.example.composeui.components.selection.MaterialColors
import com.example.composeui.components.selection.RatingBar
import com.example.composeui.components.selection.RatingBarWithLabel
import com.example.composeui.components.selection.RatingInput
import com.example.composeui.components.selection.SegmentedButton
import com.example.composeui.components.selection.SegmentedButtonItem
import com.example.composeui.components.selection.SimpleDropdown
import com.example.composeui.components.selection.VerticalCounterButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectionDemo(modifier: Modifier = Modifier) {
    var segmentedIndex by remember { mutableIntStateOf(0) }
    var iconSegmentedIndex by remember { mutableIntStateOf(0) }
    var rating by remember { mutableFloatStateOf(3.5f) }
    var counterValue by remember { mutableIntStateOf(3) }
    var selectedColor by remember { mutableStateOf(MaterialColors[4]) }
    var selectedCountry by remember { mutableStateOf<DropdownItem<String>?>(null) }
    var selectedSize by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Selection Components")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Segmented Button
            SectionTitle("Segmented Button")
            SegmentedButton(
                items = listOf(
                    SegmentedButtonItem("Day"),
                    SegmentedButtonItem("Week"),
                    SegmentedButtonItem("Month")
                ),
                selectedIndex = segmentedIndex,
                onItemSelected = { segmentedIndex = it }
            )

            // Icon Segmented Button
            SectionTitle("Icon Segmented Button")
            IconSegmentedButton(
                items = listOf(
                    Icons.Default.List to "List",
                    Icons.Default.GridView to "Grid",
                    Icons.Default.ViewModule to "Module"
                ),
                selectedIndex = iconSegmentedIndex,
                onItemSelected = { iconSegmentedIndex = it }
            )

            // Rating Bar
            SectionTitle("Rating Bar")
            RatingBar(
                rating = rating,
                onRatingChanged = { rating = it }
            )

            RatingBarWithLabel(
                rating = 4.2f,
                ratingCount = 1234
            )

            RatingInput(
                rating = rating,
                onRatingChanged = { rating = it },
                label = "Rate this product"
            )

            // Counter Button
            SectionTitle("Counter Button")
            CounterButton(
                value = counterValue,
                onValueChange = { counterValue = it },
                minValue = 0,
                maxValue = 10
            )

            CompactCounterButton(
                value = counterValue,
                onValueChange = { counterValue = it },
                minValue = 1,
                maxValue = 99
            )

            VerticalCounterButton(
                value = counterValue,
                onValueChange = { counterValue = it },
                minValue = 1,
                maxValue = 10
            )

            // Dropdown
            SectionTitle("Dropdown Selector")
            DropdownSelector(
                items = listOf(
                    DropdownItem("us", "United States", "North America"),
                    DropdownItem("uk", "United Kingdom", "Europe"),
                    DropdownItem("ca", "Canada", "North America"),
                    DropdownItem("au", "Australia", "Oceania")
                ),
                selectedItem = selectedCountry,
                onItemSelected = { selectedCountry = it },
                label = "Country"
            )

            SimpleDropdown(
                items = listOf("Small", "Medium", "Large", "Extra Large"),
                selectedItem = selectedSize,
                onItemSelected = { selectedSize = it },
                label = "Size"
            )

            // Color Picker
            SectionTitle("Color Picker")
            ColorPickerWithPreview(
                selectedColor = selectedColor,
                onColorSelected = { selectedColor = it },
                label = "Choose a color"
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}
