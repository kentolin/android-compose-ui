package com.example.composeui.demo

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.composeui.components.buttons.OutlinedButtonComponent
import com.example.composeui.components.buttons.PrimaryButton
import com.example.composeui.components.buttons.SecondaryButton
import com.example.composeui.components.buttons.TextButtonComponent
import com.example.composeui.components.buttons.ToggleIconButton
import com.example.composeui.components.cards.ContentCard
import com.example.composeui.components.cards.ElevatedCardComponent
import com.example.composeui.components.dialogs.AlertDialogComponent
import com.example.composeui.components.dialogs.ConfirmationDialog
import com.example.composeui.components.feedback.BadgedIconButton
import com.example.composeui.components.feedback.EmptyState
import com.example.composeui.components.feedback.LinearLoadingIndicator
import com.example.composeui.components.feedback.LoadingIndicator
import com.example.composeui.components.feedback.ShimmerListItem
import com.example.composeui.components.inputs.EmailField
import com.example.composeui.components.inputs.PasswordField
import com.example.composeui.components.inputs.SearchBar
import com.example.composeui.components.inputs.TextFieldComponent
import com.example.composeui.components.lists.ChipGroup
import com.example.composeui.components.lists.FilterChipComponent
import com.example.composeui.components.lists.IconListItem
import com.example.composeui.components.lists.SectionHeader
import com.example.composeui.components.lists.SwitchListItem
import com.example.composeui.components.media.Avatar
import com.example.composeui.components.media.AvatarGroup
import com.example.composeui.components.media.AvatarSize
import com.example.composeui.components.media.AvatarWithStatus
import com.example.composeui.components.navigation.BottomSheetWithTitle
import com.example.composeui.components.navigation.TopAppBarComponent

private enum class DemoScreen {
    Main, Onboarding, DataDisplay, Selection, Communication, Ecommerce, Social, Forms, Navigation, Feedback
}

private data class DemoCategory(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val screen: DemoScreen
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentsDemo(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf(DemoScreen.Main) }

    AnimatedContent(
        targetState = currentScreen,
        label = "screen_transition",
        modifier = modifier
    ) { screen ->
        when (screen) {
            DemoScreen.Main -> MainComponentsScreen(
                modifier = Modifier.fillMaxSize(),
                onNavigate = { currentScreen = it }
            )
            DemoScreen.Onboarding -> OnboardingDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.DataDisplay -> DataDisplayDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.Selection -> SelectionDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.Communication -> CommunicationDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.Ecommerce -> EcommerceDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.Social -> SocialDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.Forms -> FormsDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.Navigation -> NavigationDemo(modifier = Modifier.fillMaxSize())
            DemoScreen.Feedback -> FeedbackDemo(modifier = Modifier.fillMaxSize())
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainComponentsScreen(
    modifier: Modifier = Modifier,
    onNavigate: (DemoScreen) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var textFieldValue by remember { mutableStateOf("") }
    var emailValue by remember { mutableStateOf("") }
    var passwordValue by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var isFavorite by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }
    var showConfirmDialog by remember { mutableStateOf(false) }
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedChips by remember { mutableStateOf(setOf("All")) }
    var notificationsEnabled by remember { mutableStateOf(true) }

    val demoCategories = listOf(
        DemoCategory("Onboarding", "Welcome cards, tooltips, pagers", Icons.Default.Waves, DemoScreen.Onboarding),
        DemoCategory("Data Display", "Stats, timelines, tables", Icons.Default.BarChart, DemoScreen.DataDisplay),
        DemoCategory("Selection", "Ratings, counters, dropdowns", Icons.Default.TouchApp, DemoScreen.Selection),
        DemoCategory("Communication", "Chat bubbles, notifications", Icons.AutoMirrored.Filled.Chat, DemoScreen.Communication),
        DemoCategory("E-Commerce", "Products, cart, payments", Icons.Default.ShoppingCart, DemoScreen.Ecommerce),
        DemoCategory("Social", "Profiles, user cards, stories", Icons.Default.People, DemoScreen.Social),
        DemoCategory("Forms", "OTP, tags, formatted inputs", Icons.Default.Edit, DemoScreen.Forms),
        DemoCategory("Navigation", "Tabs, steppers, FAB menus", Icons.Default.Menu, DemoScreen.Navigation),
        DemoCategory("Feedback", "Animations, inline alerts", Icons.Default.CheckCircle, DemoScreen.Feedback)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(
            title = "Components",
            actions = {
                BadgedIconButton(
                    icon = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    onClick = {},
                    badgeCount = 5
                )
                IconButton(onClick = {}) {
                    Icon(Icons.Default.MoreVert, contentDescription = "More")
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Demo Categories
            SectionTitle("Component Categories")
            ElevatedCardComponent {
                demoCategories.forEachIndexed { index, category ->
                    IconListItem(
                        icon = category.icon,
                        headlineText = category.title,
                        supportingText = category.description,
                        showArrow = true,
                        onClick = { onNavigate(category.screen) }
                    )
                    if (index < demoCategories.lastIndex) {
                        HorizontalDivider(modifier = Modifier.padding(start = 72.dp))
                    }
                }
            }

            // Search Bar
            SectionTitle("Search")
            SearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onSearch = {}
            )

            // Buttons
            SectionTitle("Buttons")
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                PrimaryButton(
                    text = "Primary",
                    onClick = { showDialog = true },
                    loading = isLoading
                )
                SecondaryButton(
                    text = "Secondary",
                    onClick = { isLoading = !isLoading }
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButtonComponent(
                    text = "Outlined",
                    onClick = { showConfirmDialog = true }
                )
                TextButtonComponent(
                    text = "Text Button",
                    onClick = {}
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                PrimaryButton(
                    text = "Add Item",
                    onClick = {},
                    leadingIcon = Icons.Default.Add
                )
                ToggleIconButton(
                    icon = Icons.Outlined.FavoriteBorder,
                    selectedIcon = Icons.Filled.Favorite,
                    contentDescription = "Favorite",
                    selected = isFavorite,
                    onToggle = { isFavorite = it }
                )
            }

            // Text Fields
            SectionTitle("Text Fields")
            TextFieldComponent(
                value = textFieldValue,
                onValueChange = { textFieldValue = it },
                label = "Username",
                placeholder = "Enter your username"
            )
            EmailField(
                value = emailValue,
                onValueChange = { emailValue = it }
            )
            PasswordField(
                value = passwordValue,
                onValueChange = { passwordValue = it }
            )

            // Chips
            SectionTitle("Chips")
            ChipGroup(
                chips = listOf("All", "Active", "Completed", "Archived"),
                selectedChips = selectedChips,
                onChipSelected = { chip, selected ->
                    selectedChips = if (selected) {
                        selectedChips + chip
                    } else {
                        selectedChips - chip
                    }
                }
            )

            // Cards
            SectionTitle("Cards")
            ContentCard(
                title = "Project Update",
                subtitle = "2 hours ago",
                description = "The new feature implementation is complete. Please review the pull request.",
                trailingContent = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                },
                onClick = {}
            )

            // Avatars
            SectionTitle("Avatars")
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Avatar(size = AvatarSize.Small, initials = "JD")
                AvatarWithStatus(initials = "AB", isOnline = true)
                Avatar(size = AvatarSize.Large, initials = "XY")
            }
            Spacer(modifier = Modifier.height(8.dp))
            AvatarGroup(count = 7, maxVisible = 4)

            // Loading States
            SectionTitle("Loading States")
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                LoadingIndicator(size = 32.dp)
                Column(modifier = Modifier.weight(1f)) {
                    LinearLoadingIndicator()
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearLoadingIndicator(progress = 0.6f)
                }
            }

            // Shimmer
            SectionTitle("Shimmer Loading")
            ElevatedCardComponent {
                ShimmerListItem()
                ShimmerListItem()
            }

            // List Items
            SectionTitle("List Items")
            ElevatedCardComponent {
                IconListItem(
                    icon = Icons.Default.Notifications,
                    headlineText = "Notifications",
                    supportingText = "Manage notification preferences",
                    showArrow = true,
                    onClick = { showBottomSheet = true }
                )
                HorizontalDivider(modifier = Modifier.padding(start = 72.dp))
                SwitchListItem(
                    headlineText = "Push Notifications",
                    supportingText = "Receive push notifications",
                    icon = Icons.Default.Notifications,
                    checked = notificationsEnabled,
                    onCheckedChange = { notificationsEnabled = it }
                )
            }
        }
    }

    // Dialogs
    if (showDialog) {
        AlertDialogComponent(
            title = "Hello!",
            message = "This is an example alert dialog.",
            onDismiss = { showDialog = false },
            onConfirm = { showDialog = false }
        )
    }

    if (showConfirmDialog) {
        ConfirmationDialog(
            title = "Confirm Action",
            message = "Are you sure you want to proceed?",
            onDismiss = { showConfirmDialog = false },
            onConfirm = { showConfirmDialog = false }
        )
    }

    // Bottom Sheet
    if (showBottomSheet) {
        BottomSheetWithTitle(
            title = "Notification Settings",
            onDismissRequest = { showBottomSheet = false }
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                SwitchListItem(
                    headlineText = "All Notifications",
                    checked = notificationsEnabled,
                    onCheckedChange = { notificationsEnabled = it }
                )
                SwitchListItem(
                    headlineText = "Email Notifications",
                    checked = true,
                    onCheckedChange = {}
                )
                SwitchListItem(
                    headlineText = "SMS Notifications",
                    checked = false,
                    onCheckedChange = {}
                )
            }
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
