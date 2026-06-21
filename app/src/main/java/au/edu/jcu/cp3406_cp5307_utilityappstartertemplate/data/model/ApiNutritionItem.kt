package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model

import com.google.gson.annotations.SerializedName

data class ApiNutritionItem(
    val name: String,
    @SerializedName("serving_size_g") val servingSizeG: Double,
    val calories: Double,
    @SerializedName("protein_g") val proteinG: Double,
    @SerializedName("carbohydrates_total_g") val carbohydratesTotalG: Double?,
    @SerializedName("fat_total_g") val fatTotalG: Double?
)
