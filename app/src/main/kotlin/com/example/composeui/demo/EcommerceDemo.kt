package com.example.composeui.demo

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.CreditCard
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.composeui.components.ecommerce.CartItem
import com.example.composeui.components.ecommerce.CartItemData
import com.example.composeui.components.ecommerce.CartSummary
import com.example.composeui.components.ecommerce.CardType
import com.example.composeui.components.ecommerce.CreditCardDisplay
import com.example.composeui.components.ecommerce.DiscountBadge
import com.example.composeui.components.ecommerce.PaymentMethod
import com.example.composeui.components.ecommerce.PaymentMethodCard
import com.example.composeui.components.ecommerce.PriceTag
import com.example.composeui.components.ecommerce.ProductCard
import com.example.composeui.components.ecommerce.ProductData
import com.example.composeui.components.navigation.TopAppBarComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcommerceDemo(modifier: Modifier = Modifier) {
    var cartQuantity1 by remember { mutableIntStateOf(2) }
    var cartQuantity2 by remember { mutableIntStateOf(1) }
    var selectedPayment by remember { mutableStateOf("1") }
    var favorites by remember { mutableStateOf(setOf("1", "3")) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBarComponent(title = "E-Commerce")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Product Cards
            SectionTitle("Product Cards")
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ProductCard(
                    product = ProductData(
                        id = "1",
                        name = "Wireless Headphones",
                        price = 79.99,
                        originalPrice = 129.99,
                        rating = 4.5f,
                        reviewCount = 234,
                        badge = "Sale",
                        isFavorite = "1" in favorites
                    ),
                    onClick = {},
                    onFavoriteClick = {
                        favorites = if ("1" in favorites) favorites - "1" else favorites + "1"
                    },
                    onAddToCartClick = {}
                )
                ProductCard(
                    product = ProductData(
                        id = "2",
                        name = "Smart Watch Pro",
                        price = 299.99,
                        rating = 4.8f,
                        reviewCount = 89,
                        isFavorite = "2" in favorites
                    ),
                    onClick = {},
                    onFavoriteClick = {
                        favorites = if ("2" in favorites) favorites - "2" else favorites + "2"
                    },
                    onAddToCartClick = {}
                )
                ProductCard(
                    product = ProductData(
                        id = "3",
                        name = "Bluetooth Speaker",
                        price = 49.99,
                        originalPrice = 69.99,
                        rating = 4.2f,
                        reviewCount = 156,
                        badge = "Hot",
                        isFavorite = "3" in favorites
                    ),
                    onClick = {},
                    onFavoriteClick = {
                        favorites = if ("3" in favorites) favorites - "3" else favorites + "3"
                    },
                    onAddToCartClick = {}
                )
            }

            // Price Tags
            SectionTitle("Price Tags")
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                PriceTag(price = 29.99)
                PriceTag(price = 19.99, originalPrice = 29.99)
                DiscountBadge(discountPercent = 30)
            }

            // Cart Items
            SectionTitle("Cart Items")
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                CartItem(
                    item = CartItemData(
                        id = "1",
                        name = "Wireless Bluetooth Headphones Pro Max",
                        variant = "Black / Large",
                        price = 79.99,
                        quantity = cartQuantity1
                    ),
                    onQuantityChange = { cartQuantity1 = it },
                    onRemove = {}
                )
                CartItem(
                    item = CartItemData(
                        id = "2",
                        name = "Smart Watch Series 5",
                        variant = "Silver / 44mm",
                        price = 299.99,
                        quantity = cartQuantity2
                    ),
                    onQuantityChange = { cartQuantity2 = it },
                    onRemove = {}
                )
            }

            // Cart Summary
            SectionTitle("Cart Summary")
            CartSummary(
                subtotal = 79.99 * cartQuantity1 + 299.99 * cartQuantity2,
                shipping = 0.0,
                tax = (79.99 * cartQuantity1 + 299.99 * cartQuantity2) * 0.08,
                total = (79.99 * cartQuantity1 + 299.99 * cartQuantity2) * 1.08
            )

            // Credit Card Display
            SectionTitle("Credit Card Display")
            CreditCardDisplay(
                cardNumber = "4532015112830366",
                cardHolderName = "John Doe",
                expiryDate = "12/25",
                cardType = CardType.Visa
            )

            CreditCardDisplay(
                cardNumber = "5425233430109903",
                cardHolderName = "Jane Smith",
                expiryDate = "08/26",
                cardType = CardType.Mastercard,
                backgroundColor = Brush.linearGradient(
                    colors = listOf(Color(0xFF1A1A2E), Color(0xFF16213E))
                )
            )

            // Payment Method Cards
            SectionTitle("Payment Methods")
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PaymentMethodCard(
                    method = PaymentMethod(
                        id = "1",
                        name = "Visa •••• 4242",
                        description = "Expires 12/25",
                        icon = Icons.Default.CreditCard,
                        isDefault = true
                    ),
                    isSelected = selectedPayment == "1",
                    onClick = { selectedPayment = "1" }
                )
                PaymentMethodCard(
                    method = PaymentMethod(
                        id = "2",
                        name = "Mastercard •••• 8888",
                        description = "Expires 06/24",
                        icon = Icons.Default.CreditCard
                    ),
                    isSelected = selectedPayment == "2",
                    onClick = { selectedPayment = "2" }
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
