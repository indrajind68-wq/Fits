package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.FitnessCatalogRepository
import com.example.model.AthleteReview
import com.example.model.Product
import com.example.model.ProductDepartment
import com.example.model.ProductImageSource
import com.example.model.ProductSubCategory
import com.example.model.StoreCategory
import com.example.model.StoreSortOption
import com.example.ui.StoreUiState
import com.example.ui.components.ProductCard
import com.example.ui.components.ProductPhoto
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwAccentCoral
import com.example.ui.theme.FwwBackground
import com.example.ui.theme.FwwBorder
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwDarkCard
import com.example.ui.theme.FwwGold
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSlateLight
import com.example.ui.theme.FwwSlateMid
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText

@Composable
fun ShopScreen(
    uiState: StoreUiState,
    isExpandedWidth: Boolean,
    formatPrice: (Int) -> String,
    onCopyCoupon: () -> Unit,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (StoreCategory) -> Unit,
    onSelectMenuFilter: (ProductDepartment, ProductSubCategory, StoreCategory?) -> Unit,
    onSelectSort: (StoreSortOption) -> Unit,
    onResetFilters: () -> Unit,
    onToggleWishlist: (Int) -> Unit,
    onQuickView: (Product) -> Unit,
    onAddToCart: (Product, String, String?) -> Unit,
    onOpenCalculatorTab: () -> Unit,
    onOpenProgramsTab: () -> Unit,
    onSubscribeNewsletter: (String) -> Unit,
    listState: LazyListState = rememberLazyListState(),
    modifier: Modifier = Modifier
) {
    val clipboard = LocalClipboardManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    var newsletterEmail by remember { mutableStateOf("") }
    var sortMenuExpanded by remember { mutableStateOf(false) }

    val columns = if (isExpandedWidth) 3 else 2
    val productRows = remember(uiState.products, columns) {
        uiState.products.chunked(columns)
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .background(FwwBackground),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Top Promo Strip
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = FwwDark
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.promo_banner_text),
                        color = Color(0xFFF8FAFC),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    Surface(
                        onClick = {
                            clipboard.setText(AnnotatedString("FW25"))
                            onCopyCoupon()
                        },
                        shape = RoundedCornerShape(99.dp),
                        color = Color.White.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        modifier = Modifier.testTag("promo_copy_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ContentCopy,
                                contentDescription = null,
                                tint = FwwAccentCoral,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = "CODE: FW25",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }

        // Expandable Search Bar
        item {
            AnimatedVisibility(visible = uiState.isSearchVisible) {
                Surface(
                    color = FwwSurface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = {
                            Text(
                                "Search leggings, 2-in-1 shorts, dumbbells, shakers...",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = FwwMuted)
                        },
                        trailingIcon = {
                            if (uiState.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { keyboard?.hide() }),
                        shape = RoundedCornerShape(10.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = FwwDark,
                            unfocusedBorderColor = FwwBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                            .testTag("search_input")
                    )
                }
            }
        }

        // Hero Section
        item {
            HeroBannerSection(
                isExpandedWidth = isExpandedWidth,
                onShopClick = { onSelectCategory(StoreCategory.ACTIVEWEAR) },
                onBmiClick = onOpenCalculatorTab
            )
        }

        // Trust Features Strip
        item {
            TrustFeaturesRow()
        }

        // Shop Header + Category Tiles
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 12.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = "TRENDING FITNESS GEAR & ACTIVEWEAR",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                        color = FwwText
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Engineered for heavy lifts, cardio sessions, and everyday athletic comfort",
                        style = MaterialTheme.typography.bodyMedium,
                        color = FwwMuted
                    )
                }

                Spacer(Modifier.height(16.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(StoreCategory.entries) { category ->
                        CategoryTileCard(
                            category = category,
                            selected = uiState.selectedCategory == category,
                            onClick = { onSelectCategory(category) }
                        )
                    }
                }
            }
        }

        // Filter Pills & Sort Toolbar
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(12.dp),
                color = FwwSurface,
                border = BorderStroke(1.dp, FwwBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        StoreCategory.entries.forEach { cat ->
                            val selected = uiState.selectedCategory == cat
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectCategory(cat) },
                                label = {
                                    Text(
                                        text = if (cat == StoreCategory.ALL) "All" else cat.label,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = FwwDark,
                                    selectedLabelColor = Color.White,
                                    containerColor = Color.White,
                                    labelColor = FwwText
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = FwwBorder,
                                    selectedBorderColor = FwwDark
                                )
                            )
                        }
                    }

                    Spacer(Modifier.width(8.dp))

                    Box {
                        OutlinedButton(
                            onClick = { sortMenuExpanded = true },
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, FwwBorder),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White,
                                contentColor = FwwText
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("sort_dropdown_button"),
                            contentPadding = PaddingValues(horizontal = 12.dp)
                        ) {
                            Text(
                                text = uiState.sortOption.label,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
                        }
                        DropdownMenu(
                            expanded = sortMenuExpanded,
                            onDismissRequest = { sortMenuExpanded = false }
                        ) {
                            StoreSortOption.entries.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option.label) },
                                    onClick = {
                                        onSelectSort(option)
                                        sortMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Mens & Women Sub-Category Filter Strip
        item {
            val menuOptions = remember {
                listOf(
                    Triple("All", ProductDepartment.ALL, ProductSubCategory.ALL),
                    Triple("Mens", ProductDepartment.MENS, ProductSubCategory.ALL),
                    Triple("T-Shirts", ProductDepartment.MENS, ProductSubCategory.T_SHIRTS),
                    Triple("Hoodies", ProductDepartment.MENS, ProductSubCategory.HOODIES),
                    Triple("Shorts", ProductDepartment.MENS, ProductSubCategory.SHORTS),
                    Triple("Track Pant", ProductDepartment.MENS, ProductSubCategory.TRACK_PANT),
                    Triple("Women", ProductDepartment.WOMEN, ProductSubCategory.ALL),
                    Triple("WomenShorts", ProductDepartment.WOMEN, ProductSubCategory.WOMEN_SHORTS),
                    Triple("Leggings", ProductDepartment.WOMEN, ProductSubCategory.LEGGINGS),
                    Triple("T-Shirts/CropTop", ProductDepartment.WOMEN, ProductSubCategory.CROP_TOP_TEES)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                menuOptions.forEach { (label, dept, subCat) ->
                    val selected = if (dept == ProductDepartment.ALL && subCat == ProductSubCategory.ALL) {
                        uiState.selectedCategory == StoreCategory.ALL &&
                            uiState.selectedDepartment == ProductDepartment.ALL &&
                            uiState.selectedSubCategory == ProductSubCategory.ALL
                    } else {
                        uiState.selectedDepartment == dept && uiState.selectedSubCategory == subCat
                    }
                    FilterChip(
                        selected = selected,
                        onClick = {
                            val override = if (dept == ProductDepartment.ALL) StoreCategory.ALL else null
                            onSelectMenuFilter(dept, subCat, override)
                        },
                        label = {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = FwwAccent,
                            selectedLabelColor = Color.White,
                            containerColor = Color.White,
                            labelColor = FwwText
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = FwwBorder,
                            selectedBorderColor = FwwAccent
                        ),
                        modifier = Modifier.testTag("subfilter_${label.lowercase().replace(" ", "_").replace("/", "_")}")
                    )
                }
            }
        }

        // Empty State or Product Grid
        if (productRows.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = FwwSurface
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No matching fitness gear found",
                            style = MaterialTheme.typography.titleLarge,
                            color = FwwText
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Try clearing your search or choosing another category.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = FwwMuted
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = onResetFilters,
                            colors = ButtonDefaults.buttonColors(containerColor = FwwAccent),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Text("Reset Store")
                        }
                    }
                }
            }
        } else {
            items(productRows) { rowProducts ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 7.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowProducts.forEach { product ->
                        ProductCard(
                            product = product,
                            isWishlisted = uiState.wishlistIds.contains(product.id),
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

        // Studio Lookbook Gallery (All 53 Real Photos)
        item {
            StudioLookbookSection(
                onProductClick = onQuickView
            )
        }

        // Athlete Reviews Section
        item {
            ReviewsSection(reviews = uiState.reviews)
        }

        // Brand Footer & Newsletter
        item {
            FooterSection(
                emailValue = newsletterEmail,
                onEmailChange = { newsletterEmail = it },
                onSubscribe = {
                    if (newsletterEmail.isNotBlank() && newsletterEmail.contains("@")) {
                        onSubscribeNewsletter(newsletterEmail)
                        newsletterEmail = ""
                    } else {
                        onSubscribeNewsletter("")
                    }
                },
                onOpenBmi = onOpenCalculatorTab,
                onOpenPrograms = onOpenProgramsTab,
                onCopyCoupon = {
                    clipboard.setText(AnnotatedString("FW25"))
                    onCopyCoupon()
                }
            )
        }
    }
}

@Composable
private fun HeroBannerSection(
    isExpandedWidth: Boolean,
    onShopClick: () -> Unit,
    onBmiClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF090C11), Color(0xFF141A24))
                )
            )
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 1100.dp)
                .align(Alignment.Center)
        ) {
            if (isExpandedWidth) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(28.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HeroCopyColumn(
                        onShopClick = onShopClick,
                        onBmiClick = onBmiClick,
                        modifier = Modifier.weight(1.15f)
                    )
                    HeroImageShowcase(modifier = Modifier.weight(0.85f))
                }
            } else {
                HeroCopyColumn(
                    onShopClick = onShopClick,
                    onBmiClick = onBmiClick,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(22.dp))
                HeroImageShowcase(modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun HeroCopyColumn(
    onShopClick: () -> Unit,
    onBmiClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Surface(
            shape = RoundedCornerShape(99.dp),
            color = FwwAccent.copy(alpha = 0.14f),
            border = BorderStroke(1.dp, FwwAccent.copy(alpha = 0.4f))
        ) {
            Text(
                text = "INDIA'S COMPLETE FITNESS ECOSYSTEM",
                color = FwwAccentCoral,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }

        Spacer(Modifier.height(14.dp))

        Text(
            text = buildAnnotatedString {
                append("UNLEASH YOUR\n")
                withStyle(SpanStyle(color = FwwAccent)) {
                    append("STRONGEST ")
                }
                append("SELF.")
            },
            style = MaterialTheme.typography.displayLarge,
            color = Color.White
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = stringResource(R.string.hero_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = FwwSlateLight
        )

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onShopClick,
                shape = RoundedCornerShape(9.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = FwwAccent,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("hero_shop_cta")
            ) {
                Text("SHOP ACTIVEWEAR", style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }

            OutlinedButton(
                onClick = onBmiClick,
                shape = RoundedCornerShape(9.dp),
                border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.35f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("hero_bmi_cta")
            ) {
                Text("BMI & DIET TOOL", style = MaterialTheme.typography.labelLarge)
            }
        }

        Spacer(Modifier.height(22.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.White.copy(alpha = 0.12f))
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            HeroMetricItem("15,000+", "Athletes Equipped")
            HeroMetricItem("4.9 ★", "Verified Rating")
            HeroMetricItem("24 Hr", "Express Dispatch")
        }
    }
}

@Composable
private fun HeroMetricItem(value: String, label: String) {
    Column {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
            color = Color.White
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = FwwSlateMid
        )
    }
}

@Composable
private fun HeroImageShowcase(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .aspectRatio(1.15f)
            .clip(RoundedCornerShape(18.dp))
            .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(18.dp))
            .background(FwwDarkCard)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_banner_1798717128637),
            contentDescription = stringResource(R.string.cd_hero_banner),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(12.dp),
            shape = RoundedCornerShape(12.dp),
            color = FwwDark.copy(alpha = 0.88f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Pro Performance Drop",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color.White
                    )
                    Text(
                        text = "2-in-1 Shorts • Leggings • Gear",
                        style = MaterialTheme.typography.bodySmall,
                        color = FwwSlateMid
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(7.dp))
                        .background(FwwAccent)
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "Up to 65% OFF",
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}

@Composable
private fun TrustFeaturesRow() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = FwwSurface,
        border = BorderStroke(1.dp, FwwBorder)
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                TrustFeatureItem(
                    icon = Icons.Filled.LocalShipping,
                    title = "Free Pan-India Shipping",
                    subtitle = "On all orders above ₹999"
                )
            }
            item {
                TrustFeatureItem(
                    icon = Icons.Filled.Shield,
                    title = "Gym-Tested Quality",
                    subtitle = "Heavy-duty stitching & grips"
                )
            }
            item {
                TrustFeatureItem(
                    icon = Icons.Filled.SupportAgent,
                    title = "WhatsApp Instant Order",
                    subtitle = "Quick COD & UPI support"
                )
            }
            item {
                TrustFeatureItem(
                    icon = Icons.Filled.Autorenew,
                    title = "7-Day Easy Exchange",
                    subtitle = "Zero hassle size replacement"
                )
            }
        }
    }
}

@Composable
private fun TrustFeatureItem(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .border(1.dp, FwwBorder, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = FwwAccent,
                modifier = Modifier.size(20.dp)
            )
        }
        Column {
            Text(text = title, style = MaterialTheme.typography.titleSmall, color = FwwText)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = FwwMuted)
        }
    }
}

@Composable
private fun CategoryTileCard(
    category: StoreCategory,
    selected: Boolean,
    onClick: () -> Unit
) {
    val icon = when (category) {
        StoreCategory.ALL -> Icons.Filled.Storefront
        StoreCategory.ACTIVEWEAR -> Icons.Filled.Checkroom
        StoreCategory.EQUIPMENT -> Icons.Filled.FitnessCenter
        StoreCategory.ACCESSORIES -> Icons.Filled.SportsGymnastics
        StoreCategory.NUTRITION -> Icons.Filled.LocalDrink
    }
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = if (selected) FwwDark else FwwSurface,
        border = BorderStroke(1.5.dp, if (selected) FwwDark else FwwBorder),
        modifier = Modifier
            .width(142.dp)
            .testTag("category_tile_${category.key}")
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) FwwAccent else FwwDark,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = category.label,
                style = MaterialTheme.typography.titleSmall,
                color = if (selected) Color.White else FwwText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = category.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = if (selected) FwwSlateLight else FwwMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun StudioLookbookSection(
    onProductClick: (Product) -> Unit
) {
    var selectedFilter by remember { mutableStateOf("All") }
    val allEntries = remember {
        val seen = HashSet<String>()
        buildList {
            FitnessCatalogRepository.catalog.forEach { product ->
                val filterKey = when (product.id) {
                    109, 113 -> "WomenShorts"
                    110 -> "Men's Shorts"
                    102, 114 -> "Leggings"
                    101, 112, 115 -> "T-Shirts & Tops"
                    else -> "Other"
                }
                val sources = if (product.colorOptions.isNotEmpty()) {
                    product.colorOptions.flatMap { color ->
                        color.gallery.filterIsInstance<ProductImageSource.Asset>().map { color.name to it }
                    }
                } else {
                    product.gallery.filterIsInstance<ProductImageSource.Asset>().map { "" to it }
                }
                sources.forEach { (colorName, asset) ->
                    if (seen.add(asset.assetPath)) {
                        add(Triple(product, colorName, asset) to filterKey)
                    }
                }
            }
        }
    }

    val filtered = remember(selectedFilter, allEntries) {
        if (selectedFilter == "All") allEntries
        else allEntries.filter { it.second == selectedFilter }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
            .background(FwwSurface)
            .padding(vertical = 22.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = "FITNESS WORKS GALLERY (${allEntries.size} PHOTOS)",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                color = FwwText
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "All colors, fit angles, feature callouts & size guides",
                style = MaterialTheme.typography.bodyMedium,
                color = FwwMuted
            )
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("All", "WomenShorts", "Men's Shorts", "Leggings", "T-Shirts & Tops").forEach { tab ->
                val selected = tab == selectedFilter
                FilterChip(
                    selected = selected,
                    onClick = { selectedFilter = tab },
                    label = { Text(tab, style = MaterialTheme.typography.labelMedium) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = FwwDark,
                        selectedLabelColor = Color.White,
                        containerColor = Color.White,
                        labelColor = FwwText
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = FwwBorder,
                        selectedBorderColor = FwwDark
                    )
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered, key = { it.first.third.assetPath }) { (triple, _) ->
                val (product, colorName, asset) = triple
                Surface(
                    onClick = { onProductClick(product) },
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, FwwBorder),
                    modifier = Modifier.width(190.dp)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.92f)
                                .background(Color.White)
                                .padding(6.dp)
                        ) {
                            ProductPhoto(
                                source = asset,
                                contentDescription = asset.caption,
                                contentScale = ContentScale.Fit,
                                alignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(FwwSurface)
                                .padding(10.dp)
                        ) {
                            if (colorName.isNotBlank()) {
                                Text(
                                    text = colorName.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = FwwAccent,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Text(
                                text = asset.caption,
                                style = MaterialTheme.typography.titleSmall,
                                color = FwwText,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewsSection(reviews: List<AthleteReview>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 28.dp, bottom = 24.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = "ATHLETE REVIEWS",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                color = FwwText
            )
            Text(
                text = "Real feedback from the Fitness Works community across India",
                style = MaterialTheme.typography.bodyMedium,
                color = FwwMuted
            )
        }
        Spacer(Modifier.height(14.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(reviews) { review ->
                Surface(
                    modifier = Modifier.width(290.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = FwwSurface,
                    border = BorderStroke(1.dp, FwwBorder)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                            repeat(review.rating) {
                                Icon(
                                    imageVector = Icons.Filled.Star,
                                    contentDescription = null,
                                    tint = FwwGold,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = review.quote,
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                            color = FwwText
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = buildAnnotatedString {
                                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = FwwText)) {
                                    append(review.author)
                                }
                                withStyle(SpanStyle(color = FwwMuted)) {
                                    append(" • ${review.city}")
                                }
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FooterSection(
    emailValue: String,
    onEmailChange: (String) -> Unit,
    onSubscribe: () -> Unit,
    onOpenBmi: () -> Unit,
    onOpenPrograms: () -> Unit,
    onCopyCoupon: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF07090D)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 28.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.White)
                        .padding(3.dp)
                ) {
                    ProductPhoto(
                        source = ProductImageSource.Asset(
                            assetPath = "aistudio/IMG-20261230-WA0011_965e149e.jpg",
                            caption = "Fitness Works Logo"
                        ),
                        contentDescription = "Fitness Works Logo",
                        contentScale = ContentScale.Fit,
                        alignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Text(
                    text = "FITNESS WORKS",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                    color = Color.White
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Your all-in-one fitness ecosystem for performance activewear, home gym gear, lifting accessories, and science-backed training tools.",
                style = MaterialTheme.typography.bodyMedium,
                color = FwwSlateMid
            )

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = emailValue,
                    onValueChange = onEmailChange,
                    placeholder = { Text("Enter email for 25% OFF", color = FwwSlateMid) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.White.copy(alpha = 0.06f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.06f),
                        focusedBorderColor = FwwAccent,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.16f)
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = onSubscribe,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = FwwAccent),
                    modifier = Modifier.height(52.dp)
                ) {
                    Text("JOIN", style = MaterialTheme.typography.labelLarge)
                }
            }

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("TOOLS", style = MaterialTheme.typography.labelLarge, color = Color.White)
                    Text(
                        text = "BMI & Calorie Tool",
                        style = MaterialTheme.typography.bodySmall,
                        color = FwwSlateMid,
                        modifier = Modifier.clickable(onClick = onOpenBmi).padding(vertical = 4.dp)
                    )
                    Text(
                        text = "Free Workout Plans",
                        style = MaterialTheme.typography.bodySmall,
                        color = FwwSlateMid,
                        modifier = Modifier.clickable(onClick = onOpenPrograms).padding(vertical = 4.dp)
                    )
                    Text(
                        text = "Copy Coupon FW25",
                        style = MaterialTheme.typography.bodySmall,
                        color = FwwAccentCoral,
                        modifier = Modifier.clickable(onClick = onCopyCoupon).padding(vertical = 4.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("CONTACT US", style = MaterialTheme.typography.labelLarge, color = Color.White)
                    Text(stringResource(R.string.support_email), style = MaterialTheme.typography.bodySmall, color = FwwSlateMid)
                    Text(stringResource(R.string.support_phone), style = MaterialTheme.typography.bodySmall, color = FwwSlateMid)
                    Text(stringResource(R.string.support_address), style = MaterialTheme.typography.bodySmall, color = FwwSlateMid)
                }
            }

            Spacer(Modifier.height(20.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Color.White.copy(alpha = 0.1f))
            )
            Spacer(Modifier.height(14.dp))
            Text(
                text = "© 2026 Fitness Works. Built for Strength, Discipline & Everyday Fitness.",
                style = MaterialTheme.typography.bodySmall,
                color = FwwSlateMid
            )
        }
    }
}
