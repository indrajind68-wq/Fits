package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.model.Product
import com.example.model.ProductDepartment
import com.example.model.ProductImageSource
import com.example.model.ProductSubCategory
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwBorder
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwDarkCard
import com.example.ui.theme.FwwGold
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText

@Composable
fun BrandLogoMark(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .border(1.dp, FwwBorder, RoundedCornerShape(10.dp))
                .padding(2.dp),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("file:///android_asset/aistudio/IMG-20261230-WA0011_965e149e.jpg")
                    .crossfade(true)
                    .build(),
                contentDescription = "Fitness Works Logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
        }
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = FwwText, fontWeight = FontWeight.Black)) {
                    append("FITNESS ")
                }
                withStyle(SpanStyle(color = FwwAccent, fontWeight = FontWeight.Black)) {
                    append("WORKS")
                }
            },
            style = MaterialTheme.typography.titleMedium.copy(
                fontFamily = MaterialTheme.typography.displayLarge.fontFamily,
                letterSpacing = (-0.4).sp
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun ProductPhoto(
    source: ProductImageSource,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.TopCenter
) {
    val context = LocalContext.current
    when (source) {
        is ProductImageSource.Asset -> {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data("file:///android_asset/${source.assetPath}")
                    .crossfade(true)
                    .build(),
                contentDescription = contentDescription,
                contentScale = contentScale,
                alignment = alignment,
                modifier = modifier
            )
        }
        is ProductImageSource.Remote -> {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(source.url)
                    .crossfade(true)
                    .build(),
                contentDescription = contentDescription,
                contentScale = contentScale,
                alignment = alignment,
                modifier = modifier
            )
        }
        is ProductImageSource.LocalRes -> {
            Image(
                painter = painterResource(id = source.resId),
                contentDescription = contentDescription,
                contentScale = contentScale,
                alignment = alignment,
                modifier = modifier
            )
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    isWishlisted: Boolean,
    formatPrice: (Int) -> String,
    onToggleWishlist: () -> Unit,
    onQuickView: () -> Unit,
    onAddToCart: (variant: String, colorName: String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedColorIdx by remember(product.id) { mutableIntStateOf(0) }
    var selectedImageIdx by remember(product.id) { mutableIntStateOf(0) }
    val activeColor = product.colorOptions.getOrNull(selectedColorIdx)
    val activeGallery = activeColor?.gallery ?: product.gallery
    val safeImageIdx = selectedImageIdx.coerceIn(0, (activeGallery.size - 1).coerceAtLeast(0))
    val primaryImage = activeGallery.getOrNull(safeImageIdx)
    val isStudioAsset = primaryImage is ProductImageSource.Asset

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("product_card_${product.id}"),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, FwwBorder),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.92f)
                    .background(if (isStudioAsset) Color.White else FwwSurface)
                    .clickable(onClick = onQuickView)
            ) {
                if (primaryImage != null) {
                    ProductPhoto(
                        source = primaryImage,
                        contentDescription = product.name,
                        contentScale = if (isStudioAsset) ContentScale.Fit else ContentScale.Crop,
                        alignment = if (isStudioAsset) Alignment.Center else Alignment.TopCenter,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(if (isStudioAsset) 4.dp else 0.dp)
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(FwwDarkCard),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "FW",
                            color = Color.White,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }

                // Top-left badges
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(5.dp))
                            .background(FwwAccent)
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = product.badge,
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                    if (product.discountPercent > 0) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(5.dp))
                                .background(FwwDark)
                                .padding(horizontal = 7.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "-${product.discountPercent}%",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }

                // Wishlist heart button (48dp touch target)
                IconButton(
                    onClick = onToggleWishlist,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(2.dp)
                        .testTag("wish_button_${product.id}")
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.92f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isWishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = if (isWishlisted) "Remove ${product.name} from wishlist" else "Add ${product.name} to wishlist",
                            tint = if (isWishlisted) FwwAccent else FwwDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Gallery count badge
                if (activeGallery.size > 1) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(8.dp),
                        shape = RoundedCornerShape(6.dp),
                        color = FwwDark.copy(alpha = 0.85f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PhotoLibrary,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = "${safeImageIdx + 1}/${activeGallery.size} Photos",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }

            if (activeGallery.size > 1) {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(FwwSurface),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    itemsIndexed(activeGallery) { idx, img ->
                        val isThumbSelected = idx == safeImageIdx
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .border(
                                    width = if (isThumbSelected) 2.dp else 1.dp,
                                    color = if (isThumbSelected) FwwAccent else FwwBorder,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .background(Color.White)
                                .clickable { selectedImageIdx = idx }
                                .padding(2.dp)
                        ) {
                            ProductPhoto(
                                source = img,
                                contentDescription = null,
                                contentScale = ContentScale.Fit,
                                alignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = if (product.department != ProductDepartment.ALL && product.subCategory != ProductSubCategory.ALL) {
                        "${product.department.label} • ${product.subCategory.label}".uppercase()
                    } else {
                        product.category.label.uppercase()
                    },
                    color = FwwMuted,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = product.name,
                    color = FwwText,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    minLines = 2,
                    modifier = Modifier.clickable(onClick = onQuickView)
                )
                Spacer(Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = FwwGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${product.rating}",
                        color = FwwText,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        text = "/ 5.0",
                        color = FwwMuted,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                if (product.colorOptions.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        product.colorOptions.forEachIndexed { idx, colorOption ->
                            val selected = idx == selectedColorIdx
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .border(
                                        width = if (selected) 2.dp else 1.dp,
                                        color = if (selected) FwwAccent else FwwBorder,
                                        shape = CircleShape
                                    )
                                    .padding(2.dp)
                                    .clip(CircleShape)
                                    .background(colorOption.swatchColor)
                                    .clickable {
                                        selectedColorIdx = idx
                                        selectedImageIdx = 0
                                    }
                            )
                        }
                        activeColor?.let {
                            Text(
                                text = it.name,
                                style = MaterialTheme.typography.bodySmall,
                                color = FwwMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = formatPrice(product.price),
                        color = FwwText,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold)
                    )
                    Text(
                        text = formatPrice(product.mrp),
                        color = FwwMuted,
                        style = MaterialTheme.typography.bodySmall.copy(
                            textDecoration = TextDecoration.LineThrough
                        )
                    )
                }

                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { onAddToCart(product.variants.first(), activeColor?.name) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("add_cart_${product.id}"),
                        shape = RoundedCornerShape(9.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FwwDark,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp)
                    ) {
                        Text(
                            text = "ADD TO CART",
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
