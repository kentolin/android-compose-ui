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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composeui.components.forms.CreditCardField
import com.example.composeui.components.forms.FormSection
import com.example.composeui.components.forms.OTPField
import com.example.composeui.components.forms.OTPFieldWithLabel
import com.example.composeui.components.forms.PhoneNumberField
import com.example.composeui.components.forms.TagInput
import com.example.composeui.components.navigation.TopAppBarComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormsDemo(modifier: Modifier = Modifier) {
    var otpValue by remember { mutableStateOf("") }
    var otpWithLabelValue by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var tags by remember { mutableStateOf(listOf("Android", "Kotlin")) }
    var skillTags by remember { mutableStateOf(listOf<String>()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "Forms")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // OTP Field
            SectionTitle("OTP Field")
            OTPField(
                value = otpValue,
                onValueChange = { otpValue = it },
                length = 6
            )

            // OTP Field with Label
            SectionTitle("OTP Field with Label")
            OTPFieldWithLabel(
                value = otpWithLabelValue,
                onValueChange = { otpWithLabelValue = it },
                label = "Verification Code",
                helperText = "We sent a 6-digit code to your email",
                length = 6,
                isError = otpWithLabelValue.length == 6 && otpWithLabelValue != "123456",
                errorMessage = if (otpWithLabelValue.length == 6) "Invalid code" else null
            )

            // Phone Number Field
            SectionTitle("Phone Number Field")
            PhoneNumberField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                label = "Phone Number",
                countryCode = "+1"
            )

            // Credit Card Field
            SectionTitle("Credit Card Field")
            CreditCardField(
                value = cardNumber,
                onValueChange = { cardNumber = it },
                label = "Card Number"
            )

            // Tag Input
            SectionTitle("Tag Input")
            TagInput(
                tags = tags,
                onTagsChanged = { tags = it },
                label = "Technologies",
                placeholder = "Add technology...",
                maxTags = 10
            )

            // Tag Input with Suggestions
            SectionTitle("Tag Input with Suggestions")
            TagInput(
                tags = skillTags,
                onTagsChanged = { skillTags = it },
                label = "Skills",
                placeholder = "Type to search...",
                suggestions = listOf(
                    "JavaScript",
                    "TypeScript",
                    "Python",
                    "Java",
                    "Swift",
                    "React",
                    "Flutter",
                    "Compose"
                ),
                maxTags = 5
            )

            // Form Section
            SectionTitle("Form Section")
            FormSection(
                title = "Contact Information",
                description = "Please provide your contact details"
            ) {
                var contactPhone by remember { mutableStateOf("") }
                var contactCard by remember { mutableStateOf("") }

                PhoneNumberField(
                    value = contactPhone,
                    onValueChange = { contactPhone = it },
                    label = "Mobile Number"
                )
                Spacer(modifier = Modifier.height(16.dp))
                CreditCardField(
                    value = contactCard,
                    onValueChange = { contactCard = it },
                    label = "Payment Card"
                )
            }

            // Form Section with Validation
            FormSection(
                title = "Payment Details",
                description = "Enter your billing information"
            ) {
                var billingPhone by remember { mutableStateOf("") }
                var billingCard by remember { mutableStateOf("") }

                PhoneNumberField(
                    value = billingPhone,
                    onValueChange = { billingPhone = it },
                    label = "Billing Phone",
                    isError = billingPhone.isNotEmpty() && billingPhone.length < 10,
                    errorMessage = if (billingPhone.isNotEmpty() && billingPhone.length < 10)
                        "Please enter a valid phone number" else null
                )
                Spacer(modifier = Modifier.height(16.dp))
                CreditCardField(
                    value = billingCard,
                    onValueChange = { billingCard = it },
                    label = "Card Number",
                    isError = billingCard.isNotEmpty() && billingCard.length < 16,
                    errorMessage = if (billingCard.isNotEmpty() && billingCard.length < 16)
                        "Please enter a valid card number" else null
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
