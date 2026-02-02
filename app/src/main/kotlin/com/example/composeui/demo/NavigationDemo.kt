package com.example.composeui.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.navigation.ExpandableFAB
import com.example.composeui.components.navigation.FABMenuItem
import com.example.composeui.components.navigation.IconTabBar
import com.example.composeui.components.navigation.SpeedDialFAB
import com.example.composeui.components.navigation.StepItem
import com.example.composeui.components.navigation.Stepper
import com.example.composeui.components.navigation.TabBarComponent
import com.example.composeui.components.navigation.TabItem
import com.example.composeui.components.navigation.TextTabBar
import com.example.composeui.components.navigation.TopAppBarComponent
import com.example.composeui.components.navigation.VerticalStepper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationDemo(modifier: Modifier = Modifier) {
    var tabIndex by remember { mutableIntStateOf(0) }
    var iconTabIndex by remember { mutableIntStateOf(0) }
    var scrollableTabIndex by remember { mutableIntStateOf(0) }
    var stepperIndex by remember { mutableIntStateOf(1) }
    var verticalStepperIndex by remember { mutableIntStateOf(2) }
    var fabExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Navigation Components")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Tab Bar
            SectionTitle("Tab Bar")
            TabBarComponent(
                tabs = listOf(
                    TabItem("Home", Icons.Default.Home),
                    TabItem("Favorites", Icons.Default.Favorite),
                    TabItem("Profile", Icons.Default.Person),
                    TabItem("Settings", Icons.Default.Settings)
                ),
                selectedIndex = tabIndex,
                onTabSelected = { tabIndex = it }
            )

            // Text Tab Bar
            SectionTitle("Text Tab Bar")
            TextTabBar(
                tabs = listOf("All", "Active", "Completed", "Archived"),
                selectedIndex = iconTabIndex,
                onTabSelected = { iconTabIndex = it }
            )

            // Icon Tab Bar
            SectionTitle("Icon Tab Bar")
            IconTabBar(
                tabs = listOf(
                    "Home" to Icons.Default.Home,
                    "Favorites" to Icons.Default.Favorite,
                    "Profile" to Icons.Default.Person
                ),
                selectedIndex = iconTabIndex,
                onTabSelected = { iconTabIndex = it }
            )

            // Scrollable Tab Bar
            SectionTitle("Scrollable Tab Bar")
            TextTabBar(
                tabs = listOf(
                    "Monday",
                    "Tuesday",
                    "Wednesday",
                    "Thursday",
                    "Friday",
                    "Saturday",
                    "Sunday"
                ),
                selectedIndex = scrollableTabIndex,
                onTabSelected = { scrollableTabIndex = it },
                scrollable = true
            )

            // Horizontal Stepper
            SectionTitle("Horizontal Stepper")
            Stepper(
                steps = listOf(
                    StepItem("Cart"),
                    StepItem("Address"),
                    StepItem("Payment"),
                    StepItem("Confirm")
                ),
                currentStep = stepperIndex
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Current step: ${stepperIndex + 1}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Vertical Stepper
            SectionTitle("Vertical Stepper")
            VerticalStepper(
                steps = listOf(
                    StepItem("Account", "Create your account"),
                    StepItem("Profile", "Set up your profile"),
                    StepItem("Preferences", "Customize settings"),
                    StepItem("Done", "You're all set!")
                ),
                currentStep = verticalStepperIndex
            )

            // Expandable FAB
            SectionTitle("Expandable FAB")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                ExpandableFAB(
                    items = listOf(
                        FABMenuItem(Icons.Default.Edit, "Edit") {},
                        FABMenuItem(Icons.Default.Image, "Image") {},
                        FABMenuItem(Icons.Default.Link, "Link") {}
                    )
                )
            }

            // Speed Dial FAB
            SectionTitle("Speed Dial FAB (Controlled)")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                SpeedDialFAB(
                    items = listOf(
                        FABMenuItem(Icons.Default.Camera, "Take Photo") {},
                        FABMenuItem(Icons.Default.Image, "Gallery") {},
                        FABMenuItem(Icons.Default.Edit, "Edit") {},
                        FABMenuItem(Icons.Default.Add, "Create New") {}
                    ),
                    expanded = fabExpanded,
                    onExpandedChange = { fabExpanded = it }
                )
            }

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
