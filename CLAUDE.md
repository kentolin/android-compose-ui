# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Compose UI is a Kotlin/Compose Android component library for building reusable UI components. It serves as both a learning playground and a foundation for future Android applications.

## Build Environment

- **JDK**: 21 (Temurin)
- **Gradle**: 8.14 (wrapper)
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Min SDK**: 24
- **Target SDK**: 35

## Common Commands

```bash
# Build the project
./gradlew build

# Run tests
./gradlew test

# Run a single test class
./gradlew test --tests "com.example.ClassName"

# Clean build
./gradlew clean build

# Check for lint issues
./gradlew lint

# Install debug APK on connected device
./gradlew installDebug
```

## Project Structure

```
android-compose-ui/
├── app/                           # Demo application
│   └── src/main/kotlin/com/example/composeui/
│       ├── MainActivity.kt        # Main entry with bottom navigation
│       ├── theme/Theme.kt         # App theme configuration
│       └── demo/                  # Demo screens
│           ├── ComponentsDemo.kt  # Main demo with category navigation
│           ├── OnboardingDemo.kt  # Onboarding components showcase
│           ├── DataDisplayDemo.kt # Data display components showcase
│           ├── SelectionDemo.kt   # Selection components showcase
│           ├── CommunicationDemo.kt # Communication components showcase
│           ├── EcommerceDemo.kt   # E-commerce components showcase
│           ├── SocialDemo.kt      # Social components showcase
│           ├── FormsDemo.kt       # Forms components showcase
│           ├── NavigationDemo.kt  # Navigation components showcase
│           ├── FeedbackDemo.kt    # Feedback & animations showcase
│           ├── FavoritesScreen.kt # Empty state example
│           └── SettingsScreen.kt  # Settings list example
│
└── library/                       # Reusable component library
    └── src/main/kotlin/com/example/composeui/components/
        │
        ├── buttons/               # Button components
        │   ├── Buttons.kt         # PrimaryButton, SecondaryButton, OutlinedButton, TextButton
        │   └── IconButton.kt      # IconButton variants, ToggleIconButton, IconWithLabel
        │
        ├── inputs/                # Input components
        │   ├── TextField.kt       # TextFieldComponent, PasswordField, EmailField
        │   └── SearchBar.kt       # SearchBar with clear and back support
        │
        ├── cards/                 # Card components
        │   └── Cards.kt           # Card, ElevatedCard, OutlinedCard, ContentCard
        │
        ├── feedback/              # Feedback & status components
        │   ├── LoadingIndicator.kt # LoadingIndicator, Shimmer, LinearProgress
        │   ├── Snackbar.kt        # CustomSnackbar with type variants
        │   ├── States.kt          # EmptyState, ErrorState, NoResults, NoConnection
        │   ├── Badge.kt           # Badge, DotBadge, BadgedIconButton
        │   ├── Animations.kt      # SuccessAnimation, ErrorAnimation, PulseAnimation
        │   └── InlineAlert.kt     # InlineAlert (Info, Success, Warning, Error)
        │
        ├── navigation/            # Navigation components
        │   ├── TopAppBar.kt       # TopAppBar variants (Standard, Center, Medium, Large)
        │   ├── BottomNavigation.kt # BottomNavigationBar with badge support
        │   ├── BottomSheet.kt     # BottomSheet, BottomSheetWithTitle
        │   ├── TabBar.kt          # TabBar, TextTabBar, IconTabBar
        │   ├── Stepper.kt         # Stepper, VerticalStepper
        │   └── FABMenu.kt         # ExpandableFAB, SpeedDialFAB
        │
        ├── lists/                 # List & selection components
        │   ├── ListItem.kt        # ListItem, IconListItem, SwitchListItem, Divider
        │   └── Chips.kt           # Chip, FilterChip, InputChip, ChipGroup
        │
        ├── media/                 # Media components
        │   ├── Avatar.kt          # Avatar, AvatarWithStatus, AvatarGroup
        │   └── Image.kt           # ImagePlaceholder, ImageContainer
        │
        ├── dialogs/               # Dialog components
        │   ├── Dialogs.kt         # AlertDialog, ConfirmationDialog, ActionDialog
        │   └── DateTimePicker.kt  # DatePickerDialog, TimePickerDialog
        │
        ├── onboarding/            # Onboarding components
        │   ├── OnboardingPager.kt # OnboardingPager, PageIndicator
        │   ├── Tooltip.kt         # Tooltip, FeatureHighlight
        │   └── WelcomeCard.kt     # WelcomeCard, GettingStartedCard
        │
        ├── data/                  # Data display components
        │   ├── StatCard.kt        # StatCard, CompactStatCard with trends
        │   ├── ProgressCard.kt    # CircularProgress, ProgressCard, GoalProgressCard
        │   ├── Timeline.kt        # Timeline, HorizontalTimeline
        │   ├── DataTable.kt       # DataTable, SimpleTable, KeyValueTable
        │   └── ExpandableText.kt  # ExpandableText with read more/less
        │
        ├── selection/             # Selection & picker components
        │   ├── SegmentedButton.kt # SegmentedButton, IconSegmentedButton
        │   ├── RatingBar.kt       # RatingBar, RatingBarWithLabel, RatingInput
        │   ├── CounterButton.kt   # CounterButton, CompactCounterButton
        │   ├── DropdownMenu.kt    # DropdownSelector, SimpleDropdown
        │   └── ColorPicker.kt     # ColorPicker, ColorPickerRow
        │
        ├── communication/         # Communication components
        │   ├── ChatBubble.kt      # ChatBubble, ChatBubbleWithAvatar
        │   ├── CommentCard.kt     # CommentCard with replies
        │   └── NotificationCard.kt # NotificationCard, AnnouncementBanner
        │
        ├── ecommerce/             # E-commerce components
        │   ├── ProductCard.kt     # ProductCard, PriceTag, DiscountBadge
        │   ├── CartItem.kt        # CartItem, CartSummary
        │   └── PaymentCard.kt     # CreditCardDisplay, PaymentMethodCard
        │
        ├── social/                # Social components
        │   ├── ProfileHeader.kt   # ProfileHeader, SocialStats, StoryCircle
        │   └── UserCard.kt        # UserCard, CompactUserCard, FollowButton
        │
        └── forms/                 # Form components
            ├── OTPField.kt        # OTPField, OTPFieldWithLabel
            ├── TagInput.kt        # TagInput with suggestions
            └── FormFields.kt      # PhoneNumberField, CreditCardField, FormSection
```

## Architecture

Components in the library follow these conventions:

- **Stateless composables** with state hoisting
- **Modifier parameter** - all components accept a `Modifier` for customization
- **Preview annotations** - include `@Preview` for Android Studio preview
- **Default parameters** - provide sensible defaults
- **Consistent naming** - component names describe their purpose

## Adding New Components

1. Create the component in the appropriate package under `library/src/main/kotlin/com/example/composeui/components/`
2. Follow the stateless composable pattern with state hoisting
3. Add `@Preview` composables for Android Studio previews
4. Optionally add usage example in the demo app
