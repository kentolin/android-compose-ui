package com.example.composeui.components.ecommerce

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeui.components.media.ImagePlaceholder
import com.example.composeui.components.media.ImageState
import com.example.composeui.components.selection.CompactCounterButton

data class CartItemData(
    val id: String,
    val name: String,
    val variant: String? = null,
    val price: Double,
    val quantity: Int,
    val imageUrl: String? = null
)

@Composable
fun CartItem(
    item: CartItemData,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
    maxQuantity: Int = 99
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Product image
            ImagePlaceholder(
                modifier = Modifier.size(80.dp),
                shape = RoundedCornerShape(8.dp),
                state = ImageState.Empty
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Product details
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.titleSmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (item.variant != null) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = item.variant,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    IconButton(
                        onClick = onRemove,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Remove",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CompactCounterButton(
                        value = item.quantity,
                        onValueChange = onQuantityChange,
                        minValue = 1,
                        maxValue = maxQuantity
                    )

                    Text(
                        text = "$${String.format("%.2f", item.price * item.quantity)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun CartSummary(
    subtotal: Double,
    shipping: Double?,
    tax: Double?,
    total: Double,
    modifier: Modifier = Modifier,
    currency: String = "$"
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            SummaryRow(label = "Subtotal", value = subtotal, currency = currency)

            if (shipping != null) {
                Spacer(modifier = Modifier.height(8.dp))
                SummaryRow(
                    label = "Shipping",
                    value = shipping,
                    currency = currency,
                    freeLabel = if (shipping == 0.0) "Free" else null
                )
            }

            if (tax != null) {
                Spacer(modifier = Modifier.height(8.dp))
                SummaryRow(label = "Tax", value = tax, currency = currency)
            }

            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            ) {}
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Total",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$currency${String.format("%.2f", total)}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun SummaryRow(
    label: String,
    value: Double,
    currency: String,
    freeLabel: String? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = freeLabel ?: "$currency${String.format("%.2f", value)}",
            style = MaterialTheme.typography.bodyMedium,
            color = if (freeLabel != null) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CartItemPreview() {
    var quantity by remember { mutableIntStateOf(2) }

    CartItem(
        item = CartItemData(
            id = "1",
            name = "Wireless Bluetooth Headphones Pro Max",
            variant = "Black / Large",
            price = 79.99,
            quantity = quantity
        ),
        onQuantityChange = { quantity = it },
        onRemove = {},
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun CartSummaryPreview() {
    CartSummary(
        subtotal = 159.98,
        shipping = 0.0,
        tax = 12.80,
        total = 172.78,
        modifier = Modifier.padding(16.dp)
    )
}
