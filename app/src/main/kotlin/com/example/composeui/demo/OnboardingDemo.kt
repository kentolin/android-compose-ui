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
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Rocket
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.buttons.PrimaryButton
import com.example.composeui.components.navigation.TopAppBarComponent
import com.example.composeui.components.onboarding.FeatureAnnouncementCard
import com.example.composeui.components.onboarding.GettingStartedCard
import com.example.composeui.components.onboarding.OnboardingPage
import com.example.composeui.components.onboarding.OnboardingPager
import com.example.composeui.components.onboarding.PageIndicator
import com.example.composeui.components.onboarding.WelcomeCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingDemo(modifier: Modifier = Modifier) {
    var showFullOnboarding by remember { mutableStateOf(false) }
    var currentPage by remember { mutableIntStateOf(0) }

    if (showFullOnboarding) {
        OnboardingPager(
            pages = listOf(
                OnboardingPage(
                    title = "Welcome to Compose UI",
                    description = "Discover amazing components that will help you build beautiful apps",
                    icon = Icons.Default.Star
                ),
                OnboardingPage(
                    title = "Stay Notified",
                    description = "Get notified about important updates and never miss anything",
                    icon = Icons.Default.Notifications
                ),
                OnboardingPage(
                    title = "Personalize",
                    description = "Customize the app to match your preferences and style",
                    icon = Icons.Default.Person
                )
            ),
            onFinish = { showFullOnboarding = false },
            onSkip = { showFullOnboarding = false }
        )
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            TopAppBarComponent(title = "Onboarding Components")

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Page Indicator Demo
                SectionTitle("Page Indicator")
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    PageIndicator(pageCount = 5, currentPage = currentPage)
                    PrimaryButton(
                        text = "Next Page",
                        onClick = { currentPage = (currentPage + 1) % 5 }
                    )
                }

                // Welcome Card
                SectionTitle("Welcome Card")
                WelcomeCard(
                    title = "Hello, Developer!",
                    message = "Welcome to the Compose UI library. Explore our collection of beautiful components.",
                    primaryActionLabel = "Get Started",
                    onPrimaryAction = {},
                    onDismiss = {}
                )

                // Getting Started Card
                SectionTitle("Getting Started Card")
                GettingStartedCard(
                    userName = "John",
                    onGetStarted = { showFullOnboarding = true },
                    onDismiss = {}
                )

                // Feature Announcement
                SectionTitle("Feature Announcement")
                FeatureAnnouncementCard(
                    title = "New: Dark Mode Support",
                    description = "You can now switch to dark mode for a better viewing experience at night.",
                    icon = Icons.Default.Rocket,
                    onAction = {},
                    onDismiss = {}
                )

                // Full Onboarding Button
                SectionTitle("Full Onboarding Flow")
                PrimaryButton(
                    text = "Launch Onboarding",
                    onClick = { showFullOnboarding = true },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))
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
