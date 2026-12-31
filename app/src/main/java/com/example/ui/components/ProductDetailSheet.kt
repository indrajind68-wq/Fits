package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.Product
import com.example.model.ProductImageSource
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwBorder
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSuccess
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailSheet(
    product: Product,
    isWishlisted: Boolean,
    formatPrice: (Int) -> String,
    onToggleWishlist: () -> Unit,
    onAddToCart: (variant: String, colorName: String?) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    var selectedColorIdx by remember(product.id) { mutableIntStateOf(0) }
    var selectedVariant by remember(product.id) { mutableStateOf(product.variants.first()) }
    var fullscreenImage by remember { mutableStateOf<ProductImageSource?>(null) }

    val activeColor = product.colorOptions.getOrNull(selectedColorIdx)
    val activeGallery = activeColor?.gallery ?: product.gallery
    val pagerState = rememberPagerState(pageCount = { activeGallery.size.coerceAtLeast(1) })

    LaunchedEffect(selectedColorIdx) {
        pagerState.scrollToPage(0)
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(bottom = 20.dp)
        ) {
            // Swipeable Gallery Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.02f)
                    .background(FwwSurface)
            ) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    val img = activeGallery[page]
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { fullscreenImage = img }
                    ) {
                        ProductPhoto(
                            source = img,
                            contentDescription = product.name,
                            contentScale = ContentScale.Fit,
                            alignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                // Close Button (48dp touch target)
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .testTag("qv_close_button")
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.92f))
                            .border(1.dp, FwwBorder, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Close product details",
                            tint = FwwDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Wishlist Button
                IconButton(
                    onClick = onToggleWishlist,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.92f))
                            .border(1.dp, FwwBorder, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isWishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Toggle wishlist",
                            tint = if (isWishlisted) FwwAccent else FwwDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Caption & Zoom badge
                val currentImg = activeGallery.getOrNull(pagerState.currentPage)
                val caption = when (currentImg) {
                    is ProductImageSource.Asset -> currentImg.caption
                    is ProductImageSource.Remote -> currentImg.caption
                    is ProductImageSource.LocalRes -> currentImg.caption
                    null -> ""
                }
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (caption.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = FwwDark.copy(alpha = 0.85f)
                        ) {
                            Text(
                                text = "${pagerState.currentPage + 1}/${activeGallery.size} • $caption",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    } else {
                        Spacer(Modifier.width(1.dp))
                    }

                    Surface(
                        onClick = { currentImg?.let { fullscreenImage = it } },
                        shape = RoundedCornerShape(8.dp),
                        color = Color.White.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, FwwBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ZoomIn,
                                contentDescription = "Zoom image",
                                tint = FwwDark,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "Zoom",
                                color = FwwDark,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }

            // Thumbnail Strip
            if (activeGallery.size > 1) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(activeGallery) { idx, thumb ->
                        val isSelected = idx == pagerState.currentPage
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) FwwAccent else FwwBorder,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .background(FwwSurface)
                                .clickable {
                                    scope.launch { pagerState.animateScrollToPage(idx) }
                                }
                        ) {
                            ProductPhoto(
                                source = thumb,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                alignment = Alignment.TopCenter,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }

            // Product Details
            Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)) {
                Text(
                    text = product.category.label.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = FwwMuted
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = FwwText
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = formatPrice(product.price),
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                        color = FwwAccent
                    )
                    Text(
                        text = formatPrice(product.mrp),
                        style = MaterialTheme.typography.bodyLarge.copy(textDecoration = TextDecoration.LineThrough),
                        color = FwwMuted
                    )
                    if (product.discountPercent > 0) {
                        Text(
                            text = "${product.discountPercent}% OFF",
                            style = MaterialTheme.typography.labelMedium,
                            color = FwwSuccess
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = FwwMuted
                )

                if (product.highlights.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        product.highlights.forEach { bullet ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = null,
                                    tint = FwwSuccess,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = bullet,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = FwwText
                                )
                            }
                        }
                    }
                }

                // Color Options
                if (product.colorOptions.isNotEmpty()) {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "COLOR: ${activeColor?.name?.uppercase() ?: ""}",
                        style = MaterialTheme.typography.labelMedium,
                        color = FwwText
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        product.colorOptions.forEachIndexed { idx, option ->
                            val selected = idx == selectedColorIdx
                            Surface(
                                onClick = { selectedColorIdx = idx },
                                shape = RoundedCornerShape(8.dp),
                                color = if (selected) FwwDark else Color.White,
                                border = BorderStroke(1.dp, if (selected) FwwDark else FwwBorder),
                                modifier = Modifier.height(48.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clip(CircleShape)
                                            .background(option.swatchColor)
                                            .border(1.dp, Color.White.copy(alpha = 0.6f), CircleShape)
                                    )
                                    Text(
                                        text = option.name,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (selected) Color.White else FwwText
                                    )
                                }
                            }
                        }
                    }
                }

                // Size / Option Selector
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "CHOOSE OPTION / SIZE:",
                    style = MaterialTheme.typography.labelMedium,
                    color = FwwText
                )
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    itemsIndexed(product.variants) { _, variant ->
                        val selected = variant == selectedVariant
                        Surface(
                            onClick = { selectedVariant = variant },
                            shape = RoundedCornerShape(8.dp),
                            color = if (selected) FwwDark else Color.White,
                            border = BorderStroke(1.dp, if (selected) FwwDark else FwwBorder),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Box(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = variant,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) Color.White else FwwText
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {
                        onAddToCart(selectedVariant, activeColor?.name)
                        onDismiss()
                    },
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FwwAccent,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("qv_add_to_cart_button")
                ) {
                    Text(
                        text = "ADD TO CART • ${formatPrice(product.price)}",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }

    // Fullscreen Zoom Lightbox
    fullscreenImage?.let { img ->
        FullscreenImageDialog(
            source = img,
            onDismiss = { fullscreenImage = null }
        )
    }
}

@Composable
private fun FullscreenImageDialog(
    source: ProductImageSource,
    onDismiss: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.94f))
                .pointerInput(Unit) {
                    detectTransformGestures { _, _, zoom, _ ->
                        scale = (scale * zoom).coerceIn(1f, 3.5f)
                    }
                }
        ) {
            ProductPhoto(
                source = source,
                contentDescription = "Zoomed product view",
                contentScale = ContentScale.Fit,
                alignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale
                    )
            )
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close zoom",
                        tint = FwwDark
                    )
                }
            }
        }
    }
}
