package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.CartItem
import com.example.ui.StoreUiState
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwBorder
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSuccess
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartBottomSheet(
    uiState: StoreUiState,
    formatPrice: (Int) -> String,
    onUpdateQty: (CartItem, Int) -> Unit,
    onPlaceOrder: () -> Unit,
    onNoItemsMessage: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            // Drawer Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "YOUR CART (${uiState.cartCount})",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                    color = FwwText
                )
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("cart_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close cart",
                        tint = FwwDark
                    )
                }
            }

            HorizontalDivider(color = FwwBorder)

            if (uiState.cartItems.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 44.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.ShoppingBag,
                        contentDescription = null,
                        tint = FwwMuted,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Your cart is empty. Add some gear!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = FwwMuted
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 340.dp)
                        .padding(horizontal = 18.dp)
                ) {
                    items(
                        items = uiState.cartItems,
                        key = { "${it.product.id}_${it.variant}_${it.colorName ?: ""}" }
                    ) { item ->
                        CartLineItemRow(
                            item = item,
                            formatPrice = formatPrice,
                            onDecrement = { onUpdateQty(item, -1) },
                            onIncrement = { onUpdateQty(item, 1) }
                        )
                        HorizontalDivider(color = FwwBorder)
                    }
                }
            }

            // Summary Footer
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = FwwSurface,
                border = BorderStroke(1.dp, FwwBorder)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    CartSummaryLine("Subtotal", formatPrice(uiState.subtotal), FwwText)
                    Spacer(Modifier.height(6.dp))
                    CartSummaryLine(
                        label = "Discount (FWW25 - 25% OFF)",
                        value = "-${formatPrice(uiState.discountAmount)}",
                        color = FwwSuccess
                    )
                    Spacer(Modifier.height(8.dp))
                    HorizontalDivider(color = FwwBorder)
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Total Payable",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                            color = FwwText
                        )
                        Text(
                            text = formatPrice(uiState.totalPayable),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                            color = FwwText
                        )
                    }

                    Spacer(Modifier.height(14.dp))

                    Button(
                        onClick = onPlaceOrder,
                        shape = RoundedCornerShape(9.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FwwAccent,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("complete_order_button")
                    ) {
                        Text("COMPLETE ORDER", style = MaterialTheme.typography.labelLarge)
                    }

                    Spacer(Modifier.height(8.dp))

                    Button(
                        onClick = {
                            if (uiState.cartItems.isEmpty()) {
                                onNoItemsMessage("Add items to cart first!")
                            } else {
                                val listText = uiState.cartItems.joinToString("\n") {
                                    "• ${it.product.name} (${it.displayVariant}) x${it.qty} = ${formatPrice(it.lineTotal)}"
                                }
                                val msg = "Hi FitnessWorksWorld! I want to order:\n$listText\n\nTotal after FWW25: ${formatPrice(uiState.totalPayable)}"
                                val uri = Uri.parse("https://wa.me/919800000000?text=${Uri.encode(msg)}")
                                val intent = Intent(Intent.ACTION_VIEW, uri)
                                runCatching { context.startActivity(intent) }
                                    .onFailure {
                                        onNoItemsMessage("WhatsApp not installed. Complete order directly in-app!")
                                    }
                            }
                        },
                        shape = RoundedCornerShape(9.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FwwSuccess,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("whatsapp_order_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SupportAgent,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Order via WhatsApp", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
private fun CartLineItemRow(
    item: CartItem,
    formatPrice: (Int) -> String,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    val thumb = item.product.colorOptions
        .find { it.name == item.colorName }?.gallery?.firstOrNull()
        ?: item.product.gallery.firstOrNull()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(width = 64.dp, height = 74.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(FwwSurface)
        ) {
            if (thumb != null) {
                ProductPhoto(
                    source = thumb,
                    contentDescription = item.product.name,
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                    modifier = Modifier.matchParentSize()
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.product.name,
                style = MaterialTheme.typography.titleSmall,
                color = FwwText,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "Option: ${item.displayVariant} • ${formatPrice(item.product.price)}",
                style = MaterialTheme.typography.bodySmall,
                color = FwwMuted
            )
            Spacer(Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .border(1.dp, FwwBorder, RoundedCornerShape(6.dp))
                    .background(Color.White, RoundedCornerShape(6.dp))
            ) {
                IconButton(onClick = onDecrement) {
                    Icon(
                        imageVector = Icons.Filled.Remove,
                        contentDescription = "Decrease quantity",
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = "${item.qty}",
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                IconButton(onClick = onIncrement) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Increase quantity",
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Text(
            text = formatPrice(item.lineTotal),
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
            color = FwwText
        )
    }
}

@Composable
private fun CartSummaryLine(label: String, value: String, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = color)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = color
        )
    }
}
