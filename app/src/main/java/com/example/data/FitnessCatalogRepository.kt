package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.model.AthleteReview
import com.example.model.Product
import com.example.model.ProductColorOption
import com.example.model.ProductImageSource
import com.example.model.StoreCategory
import com.example.model.TrainingProgram

object FitnessCatalogRepository {

    private fun asset(fileName: String, caption: String): ProductImageSource.Asset =
        ProductImageSource.Asset("aistudio/$fileName", caption)

    val catalog: List<Product> = listOf(
        Product(
            id = 109,
            name = "FWW Women's 2-in-1 Dual Layer Athletic Shorts",
            category = StoreCategory.ACTIVEWEAR,
            price = 649,
            mrp = 1599,
            rating = 4.9,
            badge = "NEW",
            variants = listOf("S", "M", "L", "XL", "XXL"),
            description = "Featherlight 4-way stretch outer shorts paired with an inner compression liner for squat-proof coverage, moisture wicking, and chafe-free training.",
            highlights = listOf(
                "2-in-1 outer shell + compression inner liner",
                "4-way stretch & rapid-dry moisture-wicking fabric",
                "Adjustable elastic drawstring waistband"
            ),
            gallery = listOf(
                asset("IMG-20261230-WA0080_eb1db85f.jpg", "Athlete Fit • Heather Grey"),
                asset("IMG-20261230-WA0077_02844f69.jpg", "Front Close-Up • Heather Grey"),
                asset("IMG-20261230-WA0073_d3ac6fd5.jpg", "Back Fit • Heather Grey"),
                asset("IMG-20261230-WA0090_b507b9ff.jpg", "Squat Mobility Test"),
                asset("IMG-20261230-WA0074_d5821a92.jpg", "2-in-1 Dual Layer Features"),
                asset("IMG-20261230-WA0087_82008509.jpg", "Women's 2-in-1 Size Guide")
            ),
            colorOptions = listOf(
                ProductColorOption(
                    name = "Heather Grey",
                    swatchColor = Color(0xFF9CA3AF),
                    gallery = listOf(
                        asset("IMG-20261230-WA0080_eb1db85f.jpg", "Athlete Fit • Heather Grey"),
                        asset("IMG-20261230-WA0077_02844f69.jpg", "Front Close-Up • Heather Grey"),
                        asset("IMG-20261230-WA0073_d3ac6fd5.jpg", "Back Fit • Heather Grey"),
                        asset("IMG-20261230-WA0090_b507b9ff.jpg", "Squat Mobility Test"),
                        asset("IMG-20261230-WA0074_d5821a92.jpg", "2-in-1 Dual Layer Features"),
                        asset("IMG-20261230-WA0087_82008509.jpg", "Women's 2-in-1 Size Guide")
                    )
                ),
                ProductColorOption(
                    name = "Jet Black",
                    swatchColor = Color(0xFF18181B),
                    gallery = listOf(
                        asset("IMG-20261230-WA0076_2c03c5f6.jpg", "Athlete Fit • Jet Black"),
                        asset("IMG-20261230-WA0086_787e3ec3.jpg", "Front Close-Up • Jet Black"),
                        asset("IMG-20261230-WA0081_68cf6ae0.jpg", "Back Fit • Jet Black"),
                        asset("IMG-20261230-WA0083_975bbdcd.jpg", "Squat Mobility Test"),
                        asset("IMG-20261230-WA0078_4c38ea2e.jpg", "2-in-1 Dual Layer Features"),
                        asset("IMG-20261230-WA0079_e5a71d71.jpg", "Women's 2-in-1 Size Guide")
                    )
                ),
                ProductColorOption(
                    name = "Olive Green",
                    swatchColor = Color(0xFF4B5535),
                    gallery = listOf(
                        asset("IMG-20261230-WA0089_fce7e5a1.jpg", "Athlete Fit • Olive Green"),
                        asset("IMG-20261230-WA0075_9b41c07b.jpg", "Back Fit • Olive Green"),
                        asset("IMG-20261230-WA0085_2f51a6d0.jpg", "2-in-1 Dual Layer Features"),
                        asset("IMG-20261230-WA0088_66615d1f.jpg", "Plyo Box Jump • Fabric Matrix"),
                        asset("IMG-20261230-WA0087_82008509.jpg", "Women's 2-in-1 Size Guide")
                    )
                )
            )
        ),
        Product(
            id = 110,
            name = "FWW Men's 2-in-1 Dual Layer Workout Shorts",
            category = StoreCategory.ACTIVEWEAR,
            price = 699,
            mrp = 1699,
            rating = 4.9,
            badge = "HOT",
            variants = listOf("S", "M", "L", "XL", "XXL"),
            description = "Engineered for heavy leg days, HIIT, and sprints. Features a breathable split-hem outer shell, supportive compression liner, and bounce-free inner phone pocket.",
            highlights = listOf(
                "Dedicated inner compression phone pocket",
                "Split-hem outer layer for full squat & lunge range",
                "Quick-dry, 4-way stretch breathable knit"
            ),
            gallery = listOf(
                asset("IMG-20261230-WA0062_d1d5384f.jpg", "Built For More • Charcoal Grey"),
                asset("IMG-20261230-WA0060_858b62c1.jpg", "Hidden Inner Phone Pocket"),
                asset("IMG-20261230-WA0061_7684806c.jpg", "Elite Athlete • Detail Callouts"),
                asset("IMG-20261230-WA0058_c86c0a15.jpg", "Knit Liner Technology"),
                asset("IMG-20261230-WA0059_bfaef105.jpg", "Split-Hem Design • Charcoal"),
                asset("IMG-20261230-WA0064_490c7106.jpg", "Lunge Performance Test"),
                asset("IMG-20261230-WA0057_ee5f4314.jpg", "Move Freely • Premium Comfort"),
                asset("IMG-20261230-WA0056_639ccbf7.jpg", "Back Fit • Charcoal Grey"),
                asset("IMG-20261230-WA0063_b25b7c90.jpg", "Men's Shorts Size Chart & Measure Guide")
            ),
            colorOptions = listOf(
                ProductColorOption(
                    name = "Charcoal Grey",
                    swatchColor = Color(0xFF4B5563),
                    gallery = listOf(
                        asset("IMG-20261230-WA0062_d1d5384f.jpg", "Built For More • Charcoal Grey"),
                        asset("IMG-20261230-WA0060_858b62c1.jpg", "Hidden Inner Phone Pocket"),
                        asset("IMG-20261230-WA0061_7684806c.jpg", "Elite Athlete • Detail Callouts"),
                        asset("IMG-20261230-WA0058_c86c0a15.jpg", "Knit Liner Technology"),
                        asset("IMG-20261230-WA0059_bfaef105.jpg", "Split-Hem Design • Charcoal"),
                        asset("IMG-20261230-WA0064_490c7106.jpg", "Lunge Performance Test"),
                        asset("IMG-20261230-WA0057_ee5f4314.jpg", "Move Freely • Premium Comfort"),
                        asset("IMG-20261230-WA0056_639ccbf7.jpg", "Back Fit • Charcoal Grey"),
                        asset("IMG-20261230-WA0063_b25b7c90.jpg", "Men's Shorts Size Chart & Measure Guide")
                    )
                ),
                ProductColorOption(
                    name = "Jet Black",
                    swatchColor = Color(0xFF111827),
                    gallery = listOf(
                        asset("IMG-20261230-WA0051_d9b7e6ac.jpg", "Dual Layer • Jet Black"),
                        asset("IMG-20261230-WA0060_858b62c1.jpg", "Hidden Inner Phone Pocket"),
                        asset("IMG-20261230-WA0063_b25b7c90.jpg", "Men's Shorts Size Chart & Measure Guide")
                    )
                ),
                ProductColorOption(
                    name = "Olive Green",
                    swatchColor = Color(0xFF3F4A2C),
                    gallery = listOf(
                        asset("IMG-20261230-WA0065_ed227fc4.jpg", "Phone Pocket • Olive Green"),
                        asset("IMG-20261230-WA0063_b25b7c90.jpg", "Men's Shorts Size Chart & Measure Guide")
                    )
                )
            )
        ),
        Product(
            id = 102,
            name = "FWW Sculpt High-Waist Squat-Proof Leggings",
            category = StoreCategory.ACTIVEWEAR,
            price = 699,
            mrp = 1799,
            rating = 4.9,
            badge = "BEST",
            variants = listOf("S", "M", "L", "XL", "XXL"),
            description = "Zero-transparency high-rise maroon leggings crafted from a buttery-soft polyester-spandex blend with 4-way stretch, core support, and quick-dry comfort.",
            highlights = listOf(
                "High-waist tummy & core support waistband",
                "4-way stretch polyester + spandex blend",
                "Breathable, squat-proof & lightweight"
            ),
            gallery = listOf(
                asset("IMG-20261230-WA0072_269eb2b3.jpg", "Front Fit • Maroon"),
                asset("IMG-20261230-WA0067_7fd09e39.jpg", "Back Fit • Maroon"),
                asset("IMG-20261230-WA0066_b294674a.jpg", "Move Freely • Key Benefits"),
                asset("IMG-20261230-WA0068_b8e01e38.jpg", "Performance Fabric Breakdown"),
                asset("IMG-20261230-WA0070_17246989.jpg", "Mobility & Hip Flexor Stretch"),
                asset("IMG-20261230-WA0069_fd860592.jpg", "Gym Lifestyle • Strong Today"),
                asset("IMG-20261230-WA0071_2421ee6f.jpg", "Women's Leggings Size Chart")
            ),
            colorOptions = listOf(
                ProductColorOption(
                    name = "Deep Maroon",
                    swatchColor = Color(0xFF6B0F26),
                    gallery = listOf(
                        asset("IMG-20261230-WA0072_269eb2b3.jpg", "Front Fit • Maroon"),
                        asset("IMG-20261230-WA0067_7fd09e39.jpg", "Back Fit • Maroon"),
                        asset("IMG-20261230-WA0066_b294674a.jpg", "Move Freely • Key Benefits"),
                        asset("IMG-20261230-WA0068_b8e01e38.jpg", "Performance Fabric Breakdown"),
                        asset("IMG-20261230-WA0070_17246989.jpg", "Mobility & Hip Flexor Stretch"),
                        asset("IMG-20261230-WA0069_fd860592.jpg", "Gym Lifestyle • Strong Today"),
                        asset("IMG-20261230-WA0071_2421ee6f.jpg", "Women's Leggings Size Chart")
                    )
                )
            )
        ),
        Product(
            id = 101,
            name = "FWW Pro Compression Dry-Fit T-Shirt",
            category = StoreCategory.ACTIVEWEAR,
            price = 599,
            mrp = 1499,
            rating = 4.9,
            badge = "HOT",
            variants = listOf("S", "M", "L", "XL"),
            description = "4-way stretch moisture-wicking compression tee built for intense lifting and cardio.",
            gallery = listOf(
                ProductImageSource.Remote(
                    "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&w=700&q=80",
                    "Compression Fit"
                )
            )
        ),
        Product(
            id = 103,
            name = "Heavy-Duty Resistance Band Set (5 Levels)",
            category = StoreCategory.EQUIPMENT,
            price = 799,
            mrp = 1999,
            rating = 4.9,
            badge = "SALE",
            variants = listOf("Standard Set", "Pro + Anchors"),
            description = "Natural latex resistance tubes up to 150 lbs tension with foam handles and door anchor.",
            gallery = listOf(
                ProductImageSource.Remote(
                    "https://images.unsplash.com/photo-1598289431512-b97b0917affc?auto=format&fit=crop&w=700&q=80",
                    "5-Level Latex Resistance Kit"
                )
            )
        ),
        Product(
            id = 104,
            name = "Pro Padded Leather Weightlifting Belt",
            category = StoreCategory.ACCESSORIES,
            price = 949,
            mrp = 2299,
            rating = 4.8,
            badge = "PRO",
            variants = listOf("M (28-32)", "L (33-36)", "XL (37-42)"),
            description = "Contoured lumbar support belt with double-prong steel buckle for squats and deadlifts.",
            gallery = listOf(
                ProductImageSource.Remote(
                    "https://images.unsplash.com/photo-1583454110551-21f2fa2afe61?auto=format&fit=crop&w=700&q=80",
                    "Contoured Lumbar Support"
                )
            )
        ),
        Product(
            id = 105,
            name = "Matte Black Insulated Steel Shaker (750ml)",
            category = StoreCategory.NUTRITION,
            price = 499,
            mrp = 1199,
            rating = 4.7,
            badge = "NEW",
            variants = listOf("750ml Black", "750ml Crimson"),
            description = "Leak-proof stainless steel protein shaker with silent vortex mixer ball.",
            gallery = listOf(
                ProductImageSource.Remote(
                    "https://images.unsplash.com/photo-1593095948071-474c5cc2989d?auto=format&fit=crop&w=700&q=80",
                    "Double-Wall Insulated Shaker"
                )
            )
        ),
        Product(
            id = 106,
            name = "FWW Tapered Athletic Track Pants",
            category = StoreCategory.ACTIVEWEAR,
            price = 649,
            mrp = 1699,
            rating = 4.7,
            badge = "SALE",
            variants = listOf("M", "L", "XL"),
            description = "Breathable slim-taper joggers with zippered pockets for phone & keys.",
            gallery = listOf(
                ProductImageSource.Remote(
                    "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?auto=format&fit=crop&w=700&q=80",
                    "Slim-Taper Athletic Joggers"
                )
            )
        ),
        Product(
            id = 107,
            name = "Hex Rubber Coated Dumbbells (Pair)",
            category = StoreCategory.EQUIPMENT,
            price = 1499,
            mrp = 2999,
            rating = 4.9,
            badge = "HOT",
            variants = listOf("5 kg Pair", "7.5 kg Pair", "10 kg Pair"),
            description = "Anti-roll hex heads with knurled chrome grip handles for home strength workouts.",
            gallery = listOf(
                ProductImageSource.Remote(
                    "https://images.unsplash.com/photo-1586401100295-7a8096fd231a?auto=format&fit=crop&w=700&q=80",
                    "Anti-Roll Rubber Coated Hex Pair"
                )
            )
        ),
        Product(
            id = 108,
            name = "Cotton Heavy-Lift Wrist Wraps & Straps Combo",
            category = StoreCategory.ACCESSORIES,
            price = 399,
            mrp = 999,
            rating = 4.8,
            badge = "VALUE",
            variants = listOf("Free Size"),
            description = "Extra-thick neoprene padded lifting straps and wrist support wraps for max pull days.",
            gallery = listOf(
                ProductImageSource.Remote(
                    "https://images.unsplash.com/photo-1571019614242-c5c5dee9f50b?auto=format&fit=crop&w=700&q=80",
                    "Neoprene Padded Lifting Straps"
                )
            )
        )
    )

    val programs: List<TrainingProgram> = listOf(
        TrainingProgram(
            id = "ppl",
            tag = "12 Weeks • Muscle Gain",
            title = "Push-Pull-Legs Hypertrophy",
            summary = "6-day progressive overload split focused on compound strength and aesthetic muscle growth.",
            imageRes = R.drawable.img_program_ppl_1798695624904,
            schedule = listOf(
                "Mon & Thu — Push (Bench Press 4x6-8, Overhead Press 3x8, Lateral Raises 4x12-15)",
                "Tue & Fri — Pull (Deadlifts 3x5, Weighted Pull-Ups 4x8, Barbell Rows 4x10)",
                "Wed & Sat — Legs & Core (Back Squat 4x6-8, Romanian Deadlift 3x10, Calf Raises 4x15)",
                "Sun — Active Recovery (8,000-10,000 Steps + Mobility Flow)"
            ),
            coachingNote = "Add 2.5 kg or 1 rep each week when top-end rep targets are achieved with clean form."
        ),
        TrainingProgram(
            id = "hiit",
            tag = "8 Weeks • Fat Shred",
            title = "Metabolic Conditioning & Core",
            summary = "High-tempo kettlebell, dumbbell, and HIIT circuits to torch stubborn fat while keeping strength.",
            imageRes = R.drawable.img_program_hiit_1798695625896,
            schedule = listOf(
                "Day 1 — Full-Body Dumbbell EMOM (40s Work / 20s Rest x 5 Rounds)",
                "Day 2 — Upper Strength + Core Tabata Circuit",
                "Day 3 — Zone 2 Steady Cardio (35 mins) + Stretching",
                "Day 4 — Lower Power Circuit (Goblet Squats, Lunges, Box Jumps)",
                "Day 5 — Sprint Intervals & Conditioning Finisher"
            ),
            coachingNote = "Pair with a 450 kcal daily deficit and 2.0g/kg protein intake using our BMI & Diet Calculator."
        ),
        TrainingProgram(
            id = "bands",
            tag = "6 Weeks • Home Fitness",
            title = "Resistance Band Full-Body Flow",
            summary = "Zero-gym home routine using resistance bands and bodyweight for flexibility and lean tone.",
            imageRes = R.drawable.img_program_bands_1798695625140,
            schedule = listOf(
                "Mon & Thu — Upper Push/Pull (Band Chest Press, Seated Row, Face Pulls 3x15)",
                "Tue & Fri — Lower Sculpt (Banded Squats, Glute Bridges, Lateral Walks 4x15)",
                "Wed & Sat — Core Stability & Mobility (Dead Bugs, Plank Pull-Throughs, Hip Openers)"
            ),
            coachingNote = "Control the eccentric (lowering) phase for 3 full seconds on every rep to maximize tension."
        )
    )

    val reviews: List<AthleteReview> = listOf(
        AthleteReview(
            id = "r1",
            quote = "\"The dual-layer 2-in-1 shorts and lifting straps are crazy good for the price. Phone stays locked in the inner pocket during sprints!\"",
            author = "Rohan Verma",
            city = "Delhi NCR"
        ),
        AthleteReview(
            id = "r2",
            quote = "\"Ordered the maroon high-waist gym leggings and women's 2-in-1 shorts. Zero transparency on heavy squats and delivered in just 2 days.\"",
            author = "Ananya Sharma",
            city = "Bengaluru"
        ),
        AthleteReview(
            id = "r3",
            quote = "\"Loved the free BMI & protein calculator in the app! Bought the steel shaker and leather belt—solid build quality.\"",
            author = "Kabir Patel",
            city = "Mumbai"
        )
    )
}
