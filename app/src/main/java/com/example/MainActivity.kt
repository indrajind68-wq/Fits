package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.ProductDepartment
import com.example.model.ProductSubCategory
import com.example.model.StoreCategory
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
import com.example.ui.theme.FwwBorder
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText
import kotlinx.coroutines.launch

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
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val shopListState = rememberLazyListState()

    fun navigateToMenuFilter(
        department: ProductDepartment,
        subCategory: ProductSubCategory,
        categoryOverride: StoreCategory? = null
    ) {
        viewModel.selectMenuFilter(department, subCategory, categoryOverride)
        currentDestination = AppDestination.SHOP
        scope.launch {
            drawerState.close()
            shopListState.animateScrollToItem(4)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.snackbarEvents.collect { msg ->
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    if (drawerState.isOpen) {
        BackHandler {
            scope.launch { drawerState.close() }
        }
    } else if (currentDestination != AppDestination.SHOP) {
        BackHandler {
            currentDestination = AppDestination.SHOP
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color.White,
                modifier = Modifier.testTag("navigation_drawer_sheet")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BrandLogoMark()
                        IconButton(
                            onClick = { scope.launch { drawerState.close() } },
                            modifier = Modifier.testTag("drawer_close_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = stringResource(R.string.cd_close),
                                tint = FwwDark
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    HorizontalDivider(color = FwwBorder)
                    Spacer(Modifier.height(8.dp))

                    NavigationDrawerItem(
                        label = { Text("Home", fontWeight = FontWeight.Bold) },
                        selected = currentDestination == AppDestination.SHOP &&
                            uiState.selectedCategory == StoreCategory.ALL &&
                            uiState.selectedDepartment == ProductDepartment.ALL,
                        onClick = {
                            viewModel.resetFilters()
                            currentDestination = AppDestination.SHOP
                            scope.launch {
                                drawerState.close()
                                shopListState.animateScrollToItem(0)
                            }
                        },
                        icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                        colors = NavigationDrawerItemDefaults.colors(
                            selectedContainerColor = FwwAccentSoft,
                            selectedIconColor = FwwAccent,
                            selectedTextColor = FwwAccent
                        ),
                        modifier = Modifier.testTag("menu_home")
                    )

                    Spacer(Modifier.height(8.dp))
                    HorizontalDivider(color = FwwBorder)
                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable {
                                navigateToMenuFilter(
                                    ProductDepartment.ALL,
                                    ProductSubCategory.ALL,
                                    StoreCategory.ALL
                                )
                            }
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                            .testTag("menu_product_all"),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "PRODUCTS",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Black),
                            color = FwwDark
                        )
                        Text(
                            text = "All →",
                            style = MaterialTheme.typography.labelMedium,
                            color = FwwAccent
                        )
                    }

                    // Mens section
                    DrawerDepartmentHeader(
                        title = "Mens",
                        selected = uiState.selectedDepartment == ProductDepartment.MENS &&
                            uiState.selectedSubCategory == ProductSubCategory.ALL,
                        onClick = {
                            navigateToMenuFilter(ProductDepartment.MENS, ProductSubCategory.ALL)
                        },
                        testTag = "menu_mens"
                    )
                    listOf(
                        ProductSubCategory.T_SHIRTS,
                        ProductSubCategory.HOODIES,
                        ProductSubCategory.SHORTS,
                        ProductSubCategory.TRACK_PANT
                    ).forEach { subCat ->
                        DrawerSubMenuItem(
                            label = subCat.label,
                            selected = uiState.selectedSubCategory == subCat,
                            onClick = { navigateToMenuFilter(ProductDepartment.MENS, subCat) },
                            testTag = "menu_mens_${subCat.name.lowercase()}"
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    // Women section
                    DrawerDepartmentHeader(
                        title = "Women",
                        selected = uiState.selectedDepartment == ProductDepartment.WOMEN &&
                            uiState.selectedSubCategory == ProductSubCategory.ALL,
                        onClick = {
                            navigateToMenuFilter(ProductDepartment.WOMEN, ProductSubCategory.ALL)
                        },
                        testTag = "menu_women"
                    )
                    listOf(
                        ProductSubCategory.WOMEN_SHORTS,
                        ProductSubCategory.LEGGINGS,
                        ProductSubCategory.CROP_TOP_TEES
                    ).forEach { subCat ->
                        DrawerSubMenuItem(
                            label = subCat.label,
                            selected = uiState.selectedSubCategory == subCat,
                            onClick = { navigateToMenuFilter(ProductDepartment.WOMEN, subCat) },
                            testTag = "menu_women_${subCat.name.lowercase()}"
                        )
                    }

                    Spacer(Modifier.height(10.dp))
                    HorizontalDivider(color = FwwBorder)
                    Spacer(Modifier.height(8.dp))

                    AppDestination.entries.filter { it != AppDestination.SHOP }.forEach { dest ->
                        val icon = when (dest) {
                            AppDestination.CALCULATOR -> Icons.Outlined.Calculate
                            AppDestination.PROGRAMS -> Icons.Outlined.FitnessCenter
                            AppDestination.WISHLIST -> Icons.Outlined.FavoriteBorder
                            AppDestination.SHOP -> Icons.Outlined.Storefront
                        }
                        NavigationDrawerItem(
                            label = { Text(dest.label, fontWeight = FontWeight.SemiBold) },
                            selected = currentDestination == dest,
                            onClick = {
                                currentDestination = dest
                                scope.launch { drawerState.close() }
                            },
                            icon = { Icon(icon, contentDescription = null) },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = FwwAccentSoft,
                                selectedIconColor = FwwAccent,
                                selectedTextColor = FwwAccent
                            ),
                            modifier = Modifier.testTag("menu_${dest.name.lowercase()}")
                        )
                    }
                }
            }
        }
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isExpandedWidth = maxWidth >= 720.dp

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = FwwBackground,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    TopAppBar(
                        navigationIcon = {
                            IconButton(
                                onClick = { scope.launch { drawerState.open() } },
                                modifier = Modifier.testTag("menu_open_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Menu,
                                    contentDescription = stringResource(R.string.cd_menu),
                                    tint = FwwDark
                                )
                            }
                        },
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
                                viewModel.emitMessage("Coupon FW25 copied! 25% OFF applied automatically in cart.")
                            },
                            onSearchChange = viewModel::updateSearchQuery,
                            onSelectCategory = viewModel::selectCategory,
                            onSelectMenuFilter = viewModel::selectMenuFilter,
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
                                    viewModel.emitMessage("Welcome to Fitness Works! Check your inbox for FW25.")
                                }
                            },
                            listState = shopListState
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

@Composable
private fun DrawerDepartmentHeader(
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) FwwAccentSoft else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .testTag(testTag),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
            color = FwwAccent
        )
        Text(
            text = "View all",
            style = MaterialTheme.typography.labelSmall,
            color = FwwMuted
        )
    }
}

@Composable
private fun DrawerSubMenuItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 14.dp)
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) FwwSurface else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .testTag(testTag),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            ),
            color = if (selected) FwwAccent else FwwText
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = if (selected) FwwAccent else FwwMuted
        )
    }
}
