package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data

import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.NutritionItem

interface NutritionRepository {
    suspend fun getNutritionInfo(query: String): Result<NutritionItem?>
}

// Replace this with your own API key before running the app.
const val API_KEY = "YOUR_USDA_API_KEY"

class NutritionRepositoryImpl(private val apiService: NutritionApiService) : NutritionRepository {

    private val mockData = mapOf(
        "egg" to NutritionItem("Egg", "50g", 78.0, 6.0, 0.6, 5.0),
        "chicken" to NutritionItem("Chicken Breast", "100g", 165.0, 31.0, 0.0, 3.6),
        "chicken breast" to NutritionItem("Chicken Breast", "100g", 165.0, 31.0, 0.0, 3.6),
        "milk" to NutritionItem("Milk", "244g", 120.0, 8.0, 12.0, 5.0),
        "tuna" to NutritionItem("Tuna", "150g", 132.0, 25.0, 0.0, 1.0),
        "greek yogurt" to NutritionItem("Greek Yogurt", "100g", 100.0, 10.0, 4.0, 0.0),
        "yogurt" to NutritionItem("Greek Yogurt", "100g", 100.0, 10.0, 4.0, 0.0),
        "apple" to NutritionItem("Apple", "182g", 95.0, 0.5, 25.0, 0.3),
        "banana" to NutritionItem("Banana", "118g", 105.0, 1.3, 27.0, 0.4)
    )

    private fun isBarcode(query: String): Boolean {
        return query.all { it.isDigit() } && query.length >= 8
    }

    override suspend fun getNutritionInfo(query: String): Result<NutritionItem?> {
        val normalized = query.lowercase().trim()
        if (normalized.isEmpty()) {
            return Result.failure(Exception("Please enter a food name."))
        }

        // Handle Barcode Lookup via Open Food Facts API
        if (isBarcode(normalized)) {
            return try {
                val response = RetrofitClient.openFoodFactsApiService.getProduct(normalized)
                val product = response.product
                if (product != null) {
                    val nutriments = product.nutriments
                    val nutritionItem = NutritionItem(
                        name = product.productName ?: "Unknown Barcode Product",
                        servingSize = product.servingSize ?: "100g",
                        calories = nutriments?.energyKcalServing ?: nutriments?.energyKcal100g ?: nutriments?.energyKcal ?: 0.0,
                        protein = nutriments?.proteinsServing ?: nutriments?.proteins100g ?: nutriments?.proteins ?: 0.0,
                        carbohydrates = nutriments?.carbohydratesServing ?: nutriments?.carbohydrates100g ?: nutriments?.carbohydrates ?: 0.0,
                        fat = nutriments?.fatServing ?: nutriments?.fat100g ?: nutriments?.fat ?: 0.0
                    )
                    Result.success(nutritionItem)
                } else {
                    val fallback = getMockFallback(normalized)
                    if (fallback != null) {
                        Result.success(fallback)
                    } else {
                        Result.failure(Exception("Product not found for barcode '$query'."))
                    }
                }
            } catch (e: Exception) {
                val fallback = getMockFallback(normalized)
                if (fallback != null) {
                    Result.success(fallback)
                } else {
                    Result.failure(Exception("Could not load barcode product data. ${e.message}"))
                }
            }
        }

        // Handle Food Search via USDA API
        val isUsingDemoKey = (API_KEY == "YOUR_USDA_API_KEY" || API_KEY.isBlank())
        val apiKeyToUse = if (isUsingDemoKey) "DEMO_KEY" else API_KEY

        return try {
            val response = RetrofitClient.usdaApiService.searchFoods(normalized, apiKeyToUse)
            val foods = response.foods
            if (!foods.isNullOrEmpty()) {
                val apiItem = foods[0]
                val foodNutrients = apiItem.foodNutrients ?: emptyList()
                
                // Find per 100g values
                val proteinPer100g = foodNutrients.find { it.nutrientId == 1003 || it.nutrientName?.contains("Protein", ignoreCase = true) == true }?.value ?: 0.0
                val caloriesPer100g = foodNutrients.find { (it.nutrientId == 1008 || it.nutrientName?.contains("Energy", ignoreCase = true) == true) && it.unitName?.lowercase() == "kcal" }?.value
                    ?: foodNutrients.find { it.nutrientId == 1008 || it.nutrientName?.contains("Energy", ignoreCase = true) == true }?.value
                    ?: 0.0
                val carbsPer100g = foodNutrients.find { it.nutrientId == 1005 || it.nutrientName?.contains("Carbohydrate", ignoreCase = true) == true }?.value ?: 0.0
                val fatPer100g = foodNutrients.find { it.nutrientId == 1004 || it.nutrientName?.contains("Total lipid", ignoreCase = true) == true }?.value ?: 0.0

                val servingSizeVal = apiItem.servingSize ?: 100.0
                val unit = apiItem.servingSizeUnit ?: "g"
                val factor = servingSizeVal / 100.0

                val nutritionItem = NutritionItem(
                    name = apiItem.description.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() },
                    servingSize = "${servingSizeVal.toInt()} $unit",
                    calories = caloriesPer100g * factor,
                    protein = proteinPer100g * factor,
                    carbohydrates = carbsPer100g * factor,
                    fat = fatPer100g * factor
                )
                Result.success(nutritionItem)
            } else {
                val fallback = getMockFallback(normalized)
                if (fallback != null) {
                    Result.success(fallback)
                } else {
                    Result.failure(Exception("No food found for '$query'. Try another food name."))
                }
            }
        } catch (e: Exception) {
            val fallback = getMockFallback(normalized)
            if (fallback != null) {
                Result.success(fallback)
            } else {
                val errorMsg = if (isUsingDemoKey) {
                    "Could not load nutrition data. The USDA demo key limit may have been reached or you are offline. Please set up a USDA API key or check your connection."
                } else {
                    "Could not load nutrition data. Please verify your connection or your USDA API key. Error: ${e.message}"
                }
                Result.failure(Exception(errorMsg))
            }
        }
    }

    private fun getMockFallback(normalizedQuery: String): NutritionItem? {
        mockData[normalizedQuery]?.let { return it }
        for ((key, value) in mockData) {
            if (normalizedQuery.contains(key) || key.contains(normalizedQuery)) {
                return value
            }
        }
        return null
    }
}
