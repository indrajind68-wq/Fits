package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.Product
import com.example.ui.components.ProductCard
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwBackground
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText

@Composable
fun WishlistScreen(
    wishlistProducts: List<Product>,
    isExpandedWidth: Boolean,
    formatPrice: (Int) -> String,
    onToggleWishlist: (Int) -> Unit,
    onQuickView: (Product) -> Unit,
    onAddToCart: (Product, String, String?) -> Unit,
    onExploreShop: () -> Unit,
    modifier: Modifier = Modifier
) {
    val columns = if (isExpandedWidth) 3 else 2
    val rows = remember(wishlistProducts, columns) { wishlistProducts.chunked(columns) }

    if (wishlistProducts.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(FwwBackground)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = FwwSurface
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Outlined.FavoriteBorder,
                        contentDescription = null,
                        tint = FwwAccent,
                        modifier = Modifier.size(44.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Your Wishlist is Empty",
                        style = MaterialTheme.typography.titleLarge,
                        color = FwwText,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Tap the heart icon on any FitnessWorks gear or activewear to save it for later.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FwwMuted,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(18.dp))
                    Button(
                        onClick = onExploreShop,
                        colors = ButtonDefaults.buttonColors(containerColor = FwwAccent),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text("EXPLORE GEAR")
                    }
                }
            }
        }
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(FwwBackground),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "SAVED WISHLIST (${wishlistProducts.size})",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                        color = FwwText
                    )
                    Text(
                        text = "Your favorite activewear & training gear ready to add to cart",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FwwMuted
                    )
                }
            }

            items(rows) { rowProducts ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowProducts.forEach { product ->
                        ProductCard(
                            product = product,
                            isWishlisted = true,
                            formatPrice = formatPrice,
                            onToggleWishlist = { onToggleWishlist(product.id) },
                            onQuickView = { onQuickView(product) },
                            onAddToCart = { variant, colorName ->
                                onAddToCart(product, variant, colorName)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(columns - rowProducts.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
