package com.example.composeui.components.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class TabItem(
    val title: String,
    val icon: ImageVector? = null,
    val badge: Int = 0
)

@Composable
fun TabBarComponent(
    tabs: List<TabItem>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    scrollable: Boolean = false
) {
    if (scrollable) {
        ScrollableTabRow(
            selectedTabIndex = selectedIndex,
            modifier = modifier.fillMaxWidth(),
            edgePadding = 16.dp
        ) {
            tabs.forEachIndexed { index, tab ->
                Tab(
                    selected = selectedIndex == index,
                    onClick = { onTabSelected(index) },
                    text = { Text(tab.title) },
                    icon = tab.icon?.let {
                        {
                            Icon(
                                imageVector = it,
                                contentDescription = tab.title
                            )
                        }
                    }
                )
            }
        }
    } else {
        TabRow(
            selectedTabIndex = selectedIndex,
            modifier = modifier.fillMaxWidth()
        ) {
            tabs.forEachIndexed { index, tab ->
                Tab(
                    selected = selectedIndex == index,
                    onClick = { onTabSelected(index) },
                    text = { Text(tab.title) },
                    icon = tab.icon?.let {
                        {
                            Icon(
                                imageVector = it,
                                contentDescription = tab.title
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun TextTabBar(
    tabs: List<String>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    scrollable: Boolean = false
) {
    TabBarComponent(
        tabs = tabs.map { TabItem(title = it) },
        selectedIndex = selectedIndex,
        onTabSelected = onTabSelected,
        modifier = modifier,
        scrollable = scrollable
    )
}

@Composable
fun IconTabBar(
    tabs: List<Pair<String, ImageVector>>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    TabBarComponent(
        tabs = tabs.map { TabItem(title = it.first, icon = it.second) },
        selectedIndex = selectedIndex,
        onTabSelected = onTabSelected,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun TabBarPreview() {
    var selectedIndex by remember { mutableIntStateOf(0) }

    Column {
        TabBarComponent(
            tabs = listOf(
                TabItem("Home", Icons.Default.Home),
                TabItem("Favorites", Icons.Default.Favorite),
                TabItem("Profile", Icons.Default.Person),
                TabItem("Settings", Icons.Default.Settings)
            ),
            selectedIndex = selectedIndex,
            onTabSelected = { selectedIndex = it }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TextTabBarPreview() {
    var selectedIndex by remember { mutableIntStateOf(0) }

    TextTabBar(
        tabs = listOf("All", "Active", "Completed", "Archived"),
        selectedIndex = selectedIndex,
        onTabSelected = { selectedIndex = it }
    )
}

@Preview(showBackground = true)
@Composable
private fun ScrollableTabBarPreview() {
    var selectedIndex by remember { mutableIntStateOf(0) }

    TextTabBar(
        tabs = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"),
        selectedIndex = selectedIndex,
        onTabSelected = { selectedIndex = it },
        scrollable = true
    )
}
