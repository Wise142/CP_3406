package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model

import com.google.gson.annotations.SerializedName

data class UsdaResponse(
    val totalHits: Int?,
    val currentPage: Int?,
    val totalPages: Int?,
    val foods: List<UsdaFoodItem>?
)

data class UsdaFoodItem(
    val fdcId: Int,
    val description: String,
    val servingSize: Double?,
    val servingSizeUnit: String?,
    val foodNutrients: List<UsdaFoodNutrient>?
)

data class UsdaFoodNutrient(
    val nutrientId: Int?,
    val nutrientName: String?,
    val nutrientNumber: String?,
    val unitName: String?,
    val value: Double?
)
