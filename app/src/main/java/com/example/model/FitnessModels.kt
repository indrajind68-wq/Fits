package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

enum class StoreCategory(val label: String, val subtitle: String, val key: String) {
    ALL("All Products", "Full Store", "all"),
    ACTIVEWEAR("Activewear", "Leggings, Shorts & Tees", "Activewear"),
    EQUIPMENT("Home Equipment", "Bands & Dumbbells", "Equipment"),
    ACCESSORIES("Lifting Gear", "Belts, Straps & Gloves", "Accessories"),
    NUTRITION("Shakers & Fuel", "Hydration & Protein", "Nutrition")
}

enum class ProductDepartment(val label: String) {
    ALL("All"),
    MENS("Mens"),
    WOMEN("Women")
}

enum class ProductSubCategory(val label: String, val department: ProductDepartment) {
    ALL("All", ProductDepartment.ALL),
    T_SHIRTS("T-Shirts", ProductDepartment.MENS),
    HOODIES("Hoodies", ProductDepartment.MENS),
    SHORTS("Shorts", ProductDepartment.MENS),
    TRACK_PANT("Track Pant", ProductDepartment.MENS),
    WOMEN_SHORTS("WomenShorts", ProductDepartment.WOMEN),
    LEGGINGS("Leggings", ProductDepartment.WOMEN),
    CROP_TOP_TEES("T-Shirts/CropTop", ProductDepartment.WOMEN)
}

enum class StoreSortOption(val label: String) {
    FEATURED("Featured First"),
    TOP_RATED("Top Rated"),
    PRICE_LOW_HIGH("Price: Low to High"),
    PRICE_HIGH_LOW("Price: High to Low")
}

sealed interface ProductImageSource {
    data class Asset(val assetPath: String, val caption: String = "") : ProductImageSource
    data class Remote(val url: String, val caption: String = "") : ProductImageSource
    data class LocalRes(@DrawableRes val resId: Int, val caption: String = "") : ProductImageSource
}

data class ProductColorOption(
    val name: String,
    val swatchColor: Color,
    val gallery: List<ProductImageSource>
)

data class Product(
    val id: Int,
    val name: String,
    val category: StoreCategory,
    val price: Int,
    val mrp: Int,
    val rating: Double,
    val badge: String,
    val variants: List<String>,
    val description: String,
    val gallery: List<ProductImageSource>,
    val colorOptions: List<ProductColorOption> = emptyList(),
    val highlights: List<String> = emptyList(),
    val department: ProductDepartment = ProductDepartment.ALL,
    val subCategory: ProductSubCategory = ProductSubCategory.ALL
) {
    val discountPercent: Int
        get() = if (mrp > price) (((mrp - price).toDouble() / mrp) * 100).toInt() else 0
}

data class CartItem(
    val product: Product,
    val variant: String,
    val colorName: String?,
    val qty: Int
) {
    val displayVariant: String
        get() = if (colorName.isNullOrBlank()) variant else "$colorName • $variant"

    val lineTotal: Int
        get() = product.price * qty
}

enum class FitnessGoal(val label: String) {
    LOSS("Fat Loss & Shred"),
    MAINTAIN("Stay Fit & Maintain"),
    GAIN("Muscle Gain & Bulk")
}

data class FitnessCalculationResult(
    val bmi: Double,
    val bmiCategory: String,
    val dailyCalories: Int,
    val dailyProteinGrams: Int,
    val advice: String
)

data class TrainingProgram(
    val id: String,
    val tag: String,
    val title: String,
    val summary: String,
    @DrawableRes val imageRes: Int,
    val schedule: List<String>,
    val coachingNote: String
)

data class AthleteReview(
    val id: String,
    val quote: String,
    val author: String,
    val city: String,
    val rating: Int = 5
)
