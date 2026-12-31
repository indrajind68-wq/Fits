package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FitnessCatalogRepository
import com.example.data.PersistedCartEntry
import com.example.data.StorePreferencesRepository
import com.example.model.AthleteReview
import com.example.model.CartItem
import com.example.model.FitnessCalculationResult
import com.example.model.FitnessGoal
import com.example.model.Product
import com.example.model.ProductDepartment
import com.example.model.ProductSubCategory
import com.example.model.StoreCategory
import com.example.model.StoreSortOption
import com.example.model.TrainingProgram
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToInt

enum class AppDestination(val label: String) {
    SHOP("Shop"),
    CALCULATOR("BMI & Diet"),
    PROGRAMS("Programs"),
    WISHLIST("Saved")
}

data class StoreUiState(
    val selectedCategory: StoreCategory = StoreCategory.ALL,
    val selectedDepartment: ProductDepartment = ProductDepartment.ALL,
    val selectedSubCategory: ProductSubCategory = ProductSubCategory.ALL,
    val sortOption: StoreSortOption = StoreSortOption.FEATURED,
    val searchQuery: String = "",
    val isSearchVisible: Boolean = false,
    val products: List<Product> = FitnessCatalogRepository.catalog,
    val wishlistIds: Set<Int> = emptySet(),
    val cartItems: List<CartItem> = emptyList(),
    val programs: List<TrainingProgram> = FitnessCatalogRepository.programs,
    val reviews: List<AthleteReview> = FitnessCatalogRepository.reviews,
    val quickViewProduct: Product? = null,
    val selectedProgramGuide: TrainingProgram? = null,
    val isCartOpen: Boolean = false,
    val confirmedOrderTotal: Int? = null,
    val heightInput: String = "175",
    val weightInput: String = "72",
    val ageInput: String = "25",
    val selectedGoal: FitnessGoal = FitnessGoal.LOSS,
    val calculatorError: String? = null,
    val calculationResult: FitnessCalculationResult? = null
) {
    val cartCount: Int get() = cartItems.sumOf { it.qty }
    val wishlistCount: Int get() = wishlistIds.size
    val subtotal: Int get() = cartItems.sumOf { it.lineTotal }
    val discountAmount: Int get() = (subtotal * 0.25).roundToInt()
    val totalPayable: Int get() = (subtotal - discountAmount).coerceAtLeast(0)
    val wishlistProducts: List<Product>
        get() = FitnessCatalogRepository.catalog.filter { wishlistIds.contains(it.id) }
}

class FitnessViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = StorePreferencesRepository(application)

    private val _selectedCategory = MutableStateFlow(StoreCategory.ALL)
    private val _selectedDepartment = MutableStateFlow(ProductDepartment.ALL)
    private val _selectedSubCategory = MutableStateFlow(ProductSubCategory.ALL)
    private val _sortOption = MutableStateFlow(StoreSortOption.FEATURED)
    private val _searchQuery = MutableStateFlow("")
    private val _isSearchVisible = MutableStateFlow(false)
    private val _quickViewProduct = MutableStateFlow<Product?>(null)
    private val _selectedProgramGuide = MutableStateFlow<TrainingProgram?>(null)
    private val _isCartOpen = MutableStateFlow(false)
    private val _confirmedOrderTotal = MutableStateFlow<Int?>(null)

    private val _heightInput = MutableStateFlow("175")
    private val _weightInput = MutableStateFlow("72")
    private val _ageInput = MutableStateFlow("25")
    private val _selectedGoal = MutableStateFlow(FitnessGoal.LOSS)
    private val _calculatorError = MutableStateFlow<String?>(null)
    private val _calculationResult = MutableStateFlow<FitnessCalculationResult?>(null)

    private val _snackbarEvents = MutableSharedFlow<String>(extraBufferCapacity = 8)
    val snackbarEvents = _snackbarEvents.asSharedFlow()

    private val cartItemsFlow = prefsRepo.cartEntriesFlow.map { entries ->
        entries.mapNotNull { entry ->
            val product = FitnessCatalogRepository.catalog.find { it.id == entry.productId }
            product?.let {
                CartItem(
                    product = it,
                    variant = entry.variant,
                    colorName = entry.colorName,
                    qty = entry.qty
                )
            }
        }
    }

    private val filteredProductsFlow = combine(
        _selectedCategory,
        _selectedDepartment,
        _selectedSubCategory,
        _sortOption,
        _searchQuery
    ) { category, department, subCategory, sort, query ->
        val trimmed = query.trim().lowercase()
        var list = FitnessCatalogRepository.catalog
        if (category != StoreCategory.ALL) {
            list = list.filter { it.category == category }
        }
        if (department != ProductDepartment.ALL) {
            list = list.filter { it.department == department }
        }
        if (subCategory != ProductSubCategory.ALL) {
            list = list.filter { it.subCategory == subCategory }
        }
        if (trimmed.isNotEmpty()) {
            list = list.filter {
                it.name.lowercase().contains(trimmed) ||
                    it.category.label.lowercase().contains(trimmed) ||
                    it.department.label.lowercase().contains(trimmed) ||
                    it.subCategory.label.lowercase().contains(trimmed) ||
                    it.description.lowercase().contains(trimmed)
            }
        }
        when (sort) {
            StoreSortOption.FEATURED -> list
            StoreSortOption.TOP_RATED -> list.sortedByDescending { it.rating }
            StoreSortOption.PRICE_LOW_HIGH -> list.sortedBy { it.price }
            StoreSortOption.PRICE_HIGH_LOW -> list.sortedByDescending { it.price }
        }
    }

    private val calculatorStateFlow = combine(
        _heightInput,
        _weightInput,
        _ageInput,
        _selectedGoal,
        _calculatorError,
        _calculationResult
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        CalculatorInputsState(
            height = values[0] as String,
            weight = values[1] as String,
            age = values[2] as String,
            goal = values[3] as FitnessGoal,
            error = values[4] as String?,
            result = values[5] as FitnessCalculationResult?
        )
    }

    private val menuSelectionFlow = combine(
        _selectedCategory,
        _selectedDepartment,
        _selectedSubCategory
    ) { category, department, subCategory ->
        Triple(category, department, subCategory)
    }

    val uiState: StateFlow<StoreUiState> = combine(
        menuSelectionFlow,
        _sortOption,
        _searchQuery,
        _isSearchVisible,
        filteredProductsFlow,
        prefsRepo.wishlistIdsFlow,
        cartItemsFlow,
        _quickViewProduct,
        _selectedProgramGuide,
        _isCartOpen,
        _confirmedOrderTotal,
        calculatorStateFlow
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val menuSel = values[0] as Triple<StoreCategory, ProductDepartment, ProductSubCategory>
        val calc = values[11] as CalculatorInputsState
        StoreUiState(
            selectedCategory = menuSel.first,
            selectedDepartment = menuSel.second,
            selectedSubCategory = menuSel.third,
            sortOption = values[1] as StoreSortOption,
            searchQuery = values[2] as String,
            isSearchVisible = values[3] as Boolean,
            products = values[4] as List<Product>,
            wishlistIds = values[5] as Set<Int>,
            cartItems = values[6] as List<CartItem>,
            quickViewProduct = values[7] as Product?,
            selectedProgramGuide = values[8] as TrainingProgram?,
            isCartOpen = values[9] as Boolean,
            confirmedOrderTotal = values[10] as Int?,
            heightInput = calc.height,
            weightInput = calc.weight,
            ageInput = calc.age,
            selectedGoal = calc.goal,
            calculatorError = calc.error,
            calculationResult = calc.result
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StoreUiState()
    )

    fun selectCategory(category: StoreCategory) {
        _selectedCategory.value = category
        _selectedDepartment.value = ProductDepartment.ALL
        _selectedSubCategory.value = ProductSubCategory.ALL
    }

    fun selectMenuFilter(
        department: ProductDepartment = ProductDepartment.ALL,
        subCategory: ProductSubCategory = ProductSubCategory.ALL,
        categoryOverride: StoreCategory? = null
    ) {
        _selectedDepartment.value = department
        _selectedSubCategory.value = subCategory
        _selectedCategory.value = categoryOverride ?: if (
            department == ProductDepartment.ALL && subCategory == ProductSubCategory.ALL
        ) {
            StoreCategory.ALL
        } else {
            StoreCategory.ACTIVEWEAR
        }
        _searchQuery.value = ""
    }

    fun selectSort(option: StoreSortOption) {
        _sortOption.value = option
    }

    fun toggleSearchVisibility() {
        _isSearchVisible.value = !_isSearchVisible.value
        if (!_isSearchVisible.value) {
            _searchQuery.value = ""
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun resetFilters() {
        _selectedCategory.value = StoreCategory.ALL
        _selectedDepartment.value = ProductDepartment.ALL
        _selectedSubCategory.value = ProductSubCategory.ALL
        _searchQuery.value = ""
        _sortOption.value = StoreSortOption.FEATURED
    }

    fun openQuickView(product: Product) {
        _quickViewProduct.value = product
    }

    fun closeQuickView() {
        _quickViewProduct.value = null
    }

    fun openProgramGuide(program: TrainingProgram) {
        _selectedProgramGuide.value = program
        emitMessage("Program blueprint unlocked: ${program.title}")
    }

    fun closeProgramGuide() {
        _selectedProgramGuide.value = null
    }

    fun setCartOpen(open: Boolean) {
        _isCartOpen.value = open
    }

    fun dismissOrderConfirmation() {
        _confirmedOrderTotal.value = null
    }

    fun addToCart(product: Product, variant: String, colorName: String? = product.colorOptions.firstOrNull()?.name) {
        viewModelScope.launch {
            val current = uiState.value.cartItems.toMutableList()
            val idx = current.indexOfFirst {
                it.product.id == product.id && it.variant == variant && it.colorName == colorName
            }
            if (idx >= 0) {
                val existing = current[idx]
                current[idx] = existing.copy(qty = existing.qty + 1)
            } else {
                current.add(CartItem(product, variant, colorName, 1))
            }
            persistCart(current)
            val shortName = if (product.name.length > 26) product.name.take(26) + "..." else product.name
            val label = if (colorName.isNullOrBlank()) variant else "$colorName, $variant"
            emitMessage("Added \"$shortName\" ($label)")
            _isCartOpen.value = true
        }
    }

    fun updateCartQty(item: CartItem, delta: Int) {
        viewModelScope.launch {
            val current = uiState.value.cartItems.toMutableList()
            val idx = current.indexOfFirst {
                it.product.id == item.product.id && it.variant == item.variant && it.colorName == item.colorName
            }
            if (idx >= 0) {
                val updatedQty = current[idx].qty + delta
                if (updatedQty <= 0) {
                    current.removeAt(idx)
                } else {
                    current[idx] = current[idx].copy(qty = updatedQty)
                }
                persistCart(current)
            }
        }
    }

    fun placeOrder() {
        val currentState = uiState.value
        if (currentState.cartItems.isEmpty()) {
            emitMessage("Cart is empty!")
            return
        }
        val payable = currentState.totalPayable
        viewModelScope.launch {
            persistCart(emptyList())
            _isCartOpen.value = false
            _confirmedOrderTotal.value = payable
        }
    }

    fun toggleWishlist(productId: Int) {
        viewModelScope.launch {
            val current = uiState.value.wishlistIds.toMutableSet()
            val added = if (current.contains(productId)) {
                current.remove(productId)
                false
            } else {
                current.add(productId)
                true
            }
            prefsRepo.saveWishlist(current)
            emitMessage(if (added) "Saved to Wishlist" else "Removed from Wishlist")
        }
    }

    fun updateHeight(value: String) {
        _heightInput.value = value.filter { it.isDigit() || it == '.' }
        _calculatorError.value = null
    }

    fun updateWeight(value: String) {
        _weightInput.value = value.filter { it.isDigit() || it == '.' }
        _calculatorError.value = null
    }

    fun updateAge(value: String) {
        _ageInput.value = value.filter { it.isDigit() }
        _calculatorError.value = null
    }

    fun selectGoal(goal: FitnessGoal) {
        _selectedGoal.value = goal
    }

    fun calculateFitnessPlan() {
        val h = _heightInput.value.toDoubleOrNull()
        val w = _weightInput.value.toDoubleOrNull()
        val age = _ageInput.value.toDoubleOrNull()

        if (h == null || h < 100 || h > 240) {
            _calculatorError.value = "Enter a valid height between 100 and 240 cm."
            return
        }
        if (w == null || w < 30 || w > 200) {
            _calculatorError.value = "Enter a valid weight between 30 and 200 kg."
            return
        }
        if (age == null || age < 14 || age > 85) {
            _calculatorError.value = "Enter a valid age between 14 and 85 years."
            return
        }

        val hMeters = h / 100.0
        val rawBmi = w / (hMeters * hMeters)
        val bmi = (rawBmi * 10.0).roundToInt() / 10.0
        val bmiCategory = when {
            bmi < 18.5 -> "Underweight"
            bmi < 25.0 -> "Healthy Weight"
            bmi < 30.0 -> "Overweight"
            else -> "Obese"
        }

        val bmr = (10.0 * w) + (6.25 * h) - (5.0 * age) + 5.0
        var tdee = (bmr * 1.45).roundToInt()
        var protein = (w * 1.8).roundToInt()
        var advice = "Balanced strength & cardio 4x/week."

        when (_selectedGoal.value) {
            FitnessGoal.LOSS -> {
                tdee -= 450
                protein = (w * 2.0).roundToInt()
                advice = "Calorie Deficit Plan: Pair 4x Lifting + 8k Daily Steps."
            }
            FitnessGoal.GAIN -> {
                tdee += 350
                protein = (w * 2.0).roundToInt()
                advice = "Lean Bulk Plan: Progressive Overload 5x/week."
            }
            FitnessGoal.MAINTAIN -> Unit
        }

        _calculatorError.value = null
        _calculationResult.value = FitnessCalculationResult(
            bmi = bmi,
            bmiCategory = bmiCategory,
            dailyCalories = tdee,
            dailyProteinGrams = protein,
            advice = advice
        )
    }

    fun emitMessage(message: String) {
        _snackbarEvents.tryEmit(message)
    }

    fun formatInr(amount: Int): String {
        val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
        return "₹${formatter.format(amount)}"
    }

    private suspend fun persistCart(items: List<CartItem>) {
        prefsRepo.saveCart(
            items.map {
                PersistedCartEntry(
                    productId = it.product.id,
                    variant = it.variant,
                    colorName = it.colorName,
                    qty = it.qty
                )
            }
        )
    }

    private data class CalculatorInputsState(
        val height: String,
        val weight: String,
        val age: String,
        val goal: FitnessGoal,
        val error: String?,
        val result: FitnessCalculationResult?
    )
}
