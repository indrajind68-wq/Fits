package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppDestination
import com.example.ui.FitnessViewModel
import com.example.ui.components.BrandLogoMark
import com.example.ui.components.CartBottomSheet
import com.example.ui.components.OrderConfirmedDialog
import com.example.ui.components.ProductDetailSheet
import com.example.ui.components.ProgramGuideDialog
import com.example.ui.screens.CalculatorScreen
import com.example.ui.screens.ProgramsScreen
import com.example.ui.screens.ShopScreen
import com.example.ui.screens.WishlistScreen
import com.example.ui.theme.FitnessWorksWorldTheme
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwAccentSoft
import com.example.ui.theme.FwwBackground
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSurface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessWorksWorldTheme {
                FitnessWorksApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitnessWorksApp(
    viewModel: FitnessViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var currentDestination by rememberSaveable { mutableStateOf(AppDestination.SHOP) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.snackbarEvents.collect { msg ->
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    if (currentDestination != AppDestination.SHOP) {
        BackHandler {
            currentDestination = AppDestination.SHOP
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isExpandedWidth = maxWidth >= 720.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = FwwBackground,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = { BrandLogoMark() },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White.copy(alpha = 0.96f),
                        titleContentColor = FwwDark
                    ),
                    actions = {
                        IconButton(
                            onClick = {
                                currentDestination = AppDestination.SHOP
                                viewModel.toggleSearchVisibility()
                            },
                            modifier = Modifier.testTag("search_toggle_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = stringResource(R.string.cd_search),
                                tint = FwwDark
                            )
                        }

                        IconButton(
                            onClick = { currentDestination = AppDestination.WISHLIST },
                            modifier = Modifier.testTag("wishlist_nav_button")
                        ) {
                            BadgedBox(
                                badge = {
                                    if (uiState.wishlistCount > 0) {
                                        Badge(containerColor = FwwAccent, contentColor = Color.White) {
                                            Text("${uiState.wishlistCount}")
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = if (uiState.wishlistCount > 0) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = stringResource(R.string.cd_wishlist),
                                    tint = if (uiState.wishlistCount > 0) FwwAccent else FwwDark
                                )
                            }
                        }

                        IconButton(
                            onClick = { viewModel.setCartOpen(true) },
                            modifier = Modifier.testTag("cart_open_button")
                        ) {
                            BadgedBox(
                                badge = {
                                    if (uiState.cartCount > 0) {
                                        Badge(containerColor = FwwAccent, contentColor = Color.White) {
                                            Text("${uiState.cartCount}")
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ShoppingBag,
                                    contentDescription = stringResource(R.string.cd_cart),
                                    tint = FwwDark
                                )
                            }
                        }
                    }
                )
            },
            bottomBar = {
                if (!isExpandedWidth) {
                    NavigationBar(
                        containerColor = Color.White,
                        tonalElevation = 4.dp
                    ) {
                        AppDestination.entries.forEach { dest ->
                            val selected = currentDestination == dest
                            NavigationBarItem(
                                selected = selected,
                                onClick = { currentDestination = dest },
                                icon = {
                                    val icon = when (dest) {
                                        AppDestination.SHOP -> if (selected) Icons.Filled.Storefront else Icons.Outlined.Storefront
                                        AppDestination.CALCULATOR -> if (selected) Icons.Filled.Calculate else Icons.Outlined.Calculate
                                        AppDestination.PROGRAMS -> if (selected) Icons.Filled.FitnessCenter else Icons.Outlined.FitnessCenter
                                        AppDestination.WISHLIST -> if (selected) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder
                                    }
                                    Icon(imageVector = icon, contentDescription = dest.label)
                                },
                                label = {
                                    Text(
                                        text = dest.label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = FwwAccent,
                                    selectedTextColor = FwwAccent,
                                    indicatorColor = FwwAccentSoft,
                                    unselectedIconColor = FwwMuted,
                                    unselectedTextColor = FwwMuted
                                ),
                                modifier = Modifier.testTag("nav_${dest.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isExpandedWidth) {
                    NavigationRail(
                        containerColor = FwwSurface
                    ) {
                        AppDestination.entries.forEach { dest ->
                            val selected = currentDestination == dest
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentDestination = dest },
                                icon = {
                                    val icon = when (dest) {
                                        AppDestination.SHOP -> if (selected) Icons.Filled.Storefront else Icons.Outlined.Storefront
                                        AppDestination.CALCULATOR -> if (selected) Icons.Filled.Calculate else Icons.Outlined.Calculate
                                        AppDestination.PROGRAMS -> if (selected) Icons.Filled.FitnessCenter else Icons.Outlined.FitnessCenter
                                        AppDestination.WISHLIST -> if (selected) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder
                                    }
                                    Icon(imageVector = icon, contentDescription = dest.label)
                                },
                                label = { Text(dest.label) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (currentDestination) {
                        AppDestination.SHOP -> ShopScreen(
                            uiState = uiState,
                            isExpandedWidth = isExpandedWidth,
                            formatPrice = viewModel::formatInr,
                            onCopyCoupon = {
                                viewModel.emitMessage("Coupon FWW25 copied! 25% OFF applied automatically in cart.")
                            },
                            onSearchChange = viewModel::updateSearchQuery,
                            onSelectCategory = viewModel::selectCategory,
                            onSelectSort = viewModel::selectSort,
                            onResetFilters = viewModel::resetFilters,
                            onToggleWishlist = viewModel::toggleWishlist,
                            onQuickView = viewModel::openQuickView,
                            onAddToCart = { product, variant, colorName ->
                                viewModel.addToCart(product, variant, colorName)
                            },
                            onOpenCalculatorTab = { currentDestination = AppDestination.CALCULATOR },
                            onOpenProgramsTab = { currentDestination = AppDestination.PROGRAMS },
                            onSubscribeNewsletter = { email ->
                                if (email.isBlank()) {
                                    viewModel.emitMessage("Please enter a valid email address.")
                                } else {
                                    viewModel.emitMessage("Welcome to FitnessWorksWorld! Check your inbox for FWW25.")
                                }
                            }
                        )
                        AppDestination.CALCULATOR -> CalculatorScreen(
                            uiState = uiState,
                            onHeightChange = viewModel::updateHeight,
                            onWeightChange = viewModel::updateWeight,
                            onAgeChange = viewModel::updateAge,
                            onGoalSelect = viewModel::selectGoal,
                            onCalculate = viewModel::calculateFitnessPlan
                        )
                        AppDestination.PROGRAMS -> ProgramsScreen(
                            programs = uiState.programs,
                            onOpenGuide = viewModel::openProgramGuide
                        )
                        AppDestination.WISHLIST -> WishlistScreen(
                            wishlistProducts = uiState.wishlistProducts,
                            isExpandedWidth = isExpandedWidth,
                            formatPrice = viewModel::formatInr,
                            onToggleWishlist = viewModel::toggleWishlist,
                            onQuickView = viewModel::openQuickView,
                            onAddToCart = { product, variant, colorName ->
                                viewModel.addToCart(product, variant, colorName)
                            },
                            onExploreShop = { currentDestination = AppDestination.SHOP }
                        )
                    }
                }
            }
        }
    }

    // Quick View Product Gallery Modal
    uiState.quickViewProduct?.let { product ->
        ProductDetailSheet(
            product = product,
            isWishlisted = uiState.wishlistIds.contains(product.id),
            formatPrice = viewModel::formatInr,
            onToggleWishlist = { viewModel.toggleWishlist(product.id) },
            onAddToCart = { variant, colorName ->
                viewModel.addToCart(product, variant, colorName)
            },
            onDismiss = viewModel::closeQuickView
        )
    }

    // Shopping Cart Bottom Sheet
    if (uiState.isCartOpen) {
        CartBottomSheet(
            uiState = uiState,
            formatPrice = viewModel::formatInr,
            onUpdateQty = viewModel::updateCartQty,
            onPlaceOrder = viewModel::placeOrder,
            onNoItemsMessage = viewModel::emitMessage,
            onDismiss = { viewModel.setCartOpen(false) }
        )
    }

    // Training Blueprint Modal
    uiState.selectedProgramGuide?.let { program ->
        ProgramGuideDialog(
            program = program,
            onDismiss = viewModel::closeProgramGuide
        )
    }

    // Order Confirmed Dialog
    uiState.confirmedOrderTotal?.let { total ->
        OrderConfirmedDialog(
            totalFormatted = viewModel.formatInr(total),
            onDismiss = viewModel::dismissOrderConfirmation
        )
    }
}
