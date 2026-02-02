package com.example.composeui.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.buttons.OutlinedButtonComponent
import com.example.composeui.components.buttons.PrimaryButton
import com.example.composeui.components.feedback.AlertType
import com.example.composeui.components.feedback.ErrorAlert
import com.example.composeui.components.feedback.ErrorAnimation
import com.example.composeui.components.feedback.InfoAlert
import com.example.composeui.components.feedback.InlineAlert
import com.example.composeui.components.feedback.PulseAnimation
import com.example.composeui.components.feedback.ResultAnimation
import com.example.composeui.components.feedback.SuccessAlert
import com.example.composeui.components.feedback.SuccessAnimation
import com.example.composeui.components.feedback.WarningAlert
import com.example.composeui.components.navigation.TopAppBarComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackDemo(modifier: Modifier = Modifier) {
    var showSuccess by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }
    var showResult by remember { mutableStateOf(false) }
    var isResultSuccess by remember { mutableStateOf(true) }
    var showInfoAlert by remember { mutableStateOf(true) }
    var showWarningAlert by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Feedback Components")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Pulse Animation
            SectionTitle("Pulse Animation")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PulseAnimation(size = 24.dp)
                Text(
                    text = "Live indicator",
                    style = MaterialTheme.typography.bodyMedium
                )
                PulseAnimation(
                    size = 32.dp,
                    color = MaterialTheme.colorScheme.error
                )
                Text(
                    text = "Recording",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Success Animation
            SectionTitle("Success Animation")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PrimaryButton(
                    text = if (showSuccess) "Hide" else "Show Success",
                    onClick = { showSuccess = !showSuccess }
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                SuccessAnimation(
                    visible = showSuccess,
                    onAnimationEnd = {}
                )
            }

            // Error Animation
            SectionTitle("Error Animation")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PrimaryButton(
                    text = if (showError) "Hide" else "Show Error",
                    onClick = { showError = !showError }
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                ErrorAnimation(
                    visible = showError,
                    onAnimationEnd = {}
                )
            }

            // Result Animation
            SectionTitle("Result Animation with Message")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PrimaryButton(
                    text = "Success",
                    onClick = {
                        isResultSuccess = true
                        showResult = true
                    }
                )
                OutlinedButtonComponent(
                    text = "Error",
                    onClick = {
                        isResultSuccess = false
                        showResult = true
                    }
                )
                if (showResult) {
                    OutlinedButtonComponent(
                        text = "Reset",
                        onClick = { showResult = false }
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                contentAlignment = Alignment.Center
            ) {
                ResultAnimation(
                    isSuccess = isResultSuccess,
                    visible = showResult,
                    message = if (isResultSuccess) "Payment Successful!" else "Payment Failed",
                    onAnimationEnd = {}
                )
            }

            // Inline Alerts
            SectionTitle("Inline Alerts")

            // Info Alert
            if (showInfoAlert) {
                InfoAlert(
                    title = "Information",
                    message = "This is an informational message to keep you updated.",
                    onDismiss = { showInfoAlert = false }
                )
            }

            // Success Alert
            SuccessAlert(
                title = "Success",
                message = "Your changes have been saved successfully."
            )

            // Warning Alert
            if (showWarningAlert) {
                WarningAlert(
                    title = "Warning",
                    message = "Please review your information before continuing.",
                    onDismiss = { showWarningAlert = false }
                )
            }

            // Error Alert
            ErrorAlert(
                title = "Error",
                message = "Something went wrong. Please try again later."
            )

            // Inline Alert without title
            SectionTitle("Inline Alert (Simple)")
            InlineAlert(
                message = "Your session will expire in 5 minutes.",
                type = AlertType.Warning
            )

            InlineAlert(
                message = "File uploaded successfully!",
                type = AlertType.Success
            )

            // Reset buttons
            if (!showInfoAlert || !showWarningAlert) {
                SectionTitle("Reset Dismissed Alerts")
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (!showInfoAlert) {
                        OutlinedButtonComponent(
                            text = "Show Info",
                            onClick = { showInfoAlert = true }
                        )
                    }
                    if (!showWarningAlert) {
                        OutlinedButtonComponent(
                            text = "Show Warning",
                            onClick = { showWarningAlert = true }
                        )
                    }
                }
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
