package com.example.composeui.demo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.feedback.EmptyState
import com.example.composeui.components.navigation.TopAppBarComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        TopAppBarComponent(title = "Favorites")

        EmptyState(
            title = "No favorites yet",
            description = "Items you mark as favorite will appear here",
            icon = Icons.Default.FavoriteBorder,
            actionLabel = "Browse Items",
            onAction = {},
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        )
    }
}
