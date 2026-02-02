package com.example.composeui.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.data.CircularProgressWithLabel
import com.example.composeui.components.data.DataTable
import com.example.composeui.components.data.ExpandableText
import com.example.composeui.components.data.GoalProgressCard
import com.example.composeui.components.data.HorizontalTimeline
import com.example.composeui.components.data.KeyValueTable
import com.example.composeui.components.data.ProgressCard
import com.example.composeui.components.data.StatCard
import com.example.composeui.components.data.StatCardRow
import com.example.composeui.components.data.TableColumn
import com.example.composeui.components.data.Timeline
import com.example.composeui.components.data.TimelineItem
import com.example.composeui.components.data.TrendDirection
import com.example.composeui.components.navigation.TopAppBarComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DataDisplayDemo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Data Display")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Stat Cards
            SectionTitle("Stat Cards")
            StatCard(
                title = "Total Revenue",
                value = "$45,231",
                icon = Icons.Default.ShoppingCart,
                trend = TrendDirection.Up,
                trendValue = "+12.5%",
                trendLabel = "from last month"
            )

            StatCardRow(
                stats = listOf(
                    Triple("Users", "2.4K", Icons.Default.People),
                    Triple("Orders", "1.2K", Icons.Default.ShoppingCart)
                )
            )

            // Progress Cards
            SectionTitle("Progress Cards")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CircularProgressWithLabel(
                    progress = 0.75f,
                    label = "Complete"
                )
                CircularProgressWithLabel(
                    progress = 0.45f,
                    label = "In Progress"
                )
            }

            ProgressCard(
                title = "Project Progress",
                subtitle = "8 of 12 tasks completed",
                progress = 0.67f
            )

            GoalProgressCard(
                title = "Daily Steps",
                current = 7500,
                goal = 10000,
                unit = "steps"
            )

            // Timeline
            SectionTitle("Timeline")
            Timeline(
                items = listOf(
                    TimelineItem(
                        title = "Order Placed",
                        description = "Your order has been confirmed",
                        timestamp = "10:30 AM",
                        icon = Icons.Default.ShoppingCart,
                        isCompleted = true
                    ),
                    TimelineItem(
                        title = "Payment Confirmed",
                        description = "Payment received",
                        timestamp = "10:32 AM",
                        icon = Icons.Default.Payment,
                        isCompleted = true
                    ),
                    TimelineItem(
                        title = "Shipped",
                        description = "On the way",
                        timestamp = "2:15 PM",
                        icon = Icons.Default.LocalShipping,
                        isActive = true
                    ),
                    TimelineItem(
                        title = "Delivered",
                        description = "Arriving tomorrow",
                        icon = Icons.Default.Check
                    )
                )
            )

            // Horizontal Timeline
            SectionTitle("Horizontal Timeline")
            HorizontalTimeline(
                items = listOf("Cart", "Address", "Payment", "Confirm"),
                currentStep = 2
            )

            // Data Table
            SectionTitle("Data Table")
            DataTable(
                columns = listOf(
                    TableColumn("Name", 1.5f),
                    TableColumn("Role", 1f),
                    TableColumn("Status", 0.8f)
                ),
                rows = listOf(
                    listOf("John Doe", "Developer", "Active"),
                    listOf("Jane Smith", "Designer", "Active"),
                    listOf("Bob Johnson", "Manager", "Away")
                )
            )

            // Key Value Table
            SectionTitle("Key Value Table")
            KeyValueTable(
                data = listOf(
                    "Order ID" to "#12345",
                    "Date" to "Jan 15, 2024",
                    "Status" to "Shipped",
                    "Total" to "$129.99"
                )
            )

            // Expandable Text
            SectionTitle("Expandable Text")
            ExpandableText(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.",
                minimizedMaxLines = 2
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
