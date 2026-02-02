package com.example.composeui.demo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.cards.ElevatedCardComponent
import com.example.composeui.components.dialogs.ConfirmationDialog
import com.example.composeui.components.lists.Divider
import com.example.composeui.components.lists.IconListItem
import com.example.composeui.components.lists.SectionHeader
import com.example.composeui.components.lists.SwitchListItem
import com.example.composeui.components.navigation.TopAppBarComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    var darkModeEnabled by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Settings")

        Column(modifier = Modifier.padding(16.dp)) {
            // Account Section
            SectionHeader(title = "Account")
            ElevatedCardComponent {
                IconListItem(
                    icon = Icons.Default.Person,
                    headlineText = "Profile",
                    supportingText = "View and edit your profile",
                    showArrow = true,
                    onClick = {}
                )
                Divider(startIndent = true)
                IconListItem(
                    icon = Icons.Default.Security,
                    headlineText = "Security",
                    supportingText = "Password and authentication",
                    showArrow = true,
                    onClick = {}
                )
            }

            // Preferences Section
            SectionHeader(title = "Preferences")
            ElevatedCardComponent(modifier = Modifier.padding(top = 8.dp)) {
                SwitchListItem(
                    headlineText = "Dark Mode",
                    supportingText = "Enable dark theme",
                    icon = Icons.Default.DarkMode,
                    checked = darkModeEnabled,
                    onCheckedChange = { darkModeEnabled = it }
                )
                Divider(startIndent = true)
                SwitchListItem(
                    headlineText = "Notifications",
                    supportingText = "Enable push notifications",
                    icon = Icons.Default.Notifications,
                    checked = notificationsEnabled,
                    onCheckedChange = { notificationsEnabled = it }
                )
                Divider(startIndent = true)
                IconListItem(
                    icon = Icons.Default.Language,
                    headlineText = "Language",
                    supportingText = "English",
                    showArrow = true,
                    onClick = {}
                )
            }

            // About Section
            SectionHeader(title = "About")
            ElevatedCardComponent(modifier = Modifier.padding(top = 8.dp)) {
                IconListItem(
                    icon = Icons.AutoMirrored.Filled.Help,
                    headlineText = "Help & Support",
                    showArrow = true,
                    onClick = {}
                )
                Divider(startIndent = true)
                IconListItem(
                    icon = Icons.Default.Info,
                    headlineText = "About",
                    supportingText = "Version 1.0.0",
                    showArrow = true,
                    onClick = {}
                )
            }

            // Logout
            ElevatedCardComponent(modifier = Modifier.padding(top = 16.dp)) {
                IconListItem(
                    icon = Icons.AutoMirrored.Filled.Logout,
                    headlineText = "Log Out",
                    onClick = { showLogoutDialog = true }
                )
            }
        }
    }

    if (showLogoutDialog) {
        ConfirmationDialog(
            title = "Log Out",
            message = "Are you sure you want to log out?",
            confirmLabel = "Log Out",
            isDestructive = true,
            onDismiss = { showLogoutDialog = false },
            onConfirm = { showLogoutDialog = false }
        )
    }
}
