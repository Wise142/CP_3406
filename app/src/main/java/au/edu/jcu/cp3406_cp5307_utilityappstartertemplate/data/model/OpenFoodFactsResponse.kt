package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model

import com.google.gson.annotations.SerializedName

data class OpenFoodFactsResponse(
    val code: String?,
    val status: String?,
    val product: OFFProduct?
)

data class OFFProduct(
    @SerializedName("product_name") val productName: String?,
    @SerializedName("serving_size") val servingSize: String?,
    val nutriments: OFFNutriments?
)

data class OFFNutriments(
    @SerializedName("energy-kcal") val energyKcal: Double?,
    @SerializedName("energy-kcal_100g") val energyKcal100g: Double?,
    @SerializedName("energy-kcal_serving") val energyKcalServing: Double?,
    
    @SerializedName("proteins") val proteins: Double?,
    @SerializedName("proteins_100g") val proteins100g: Double?,
    @SerializedName("proteins_serving") val proteinsServing: Double?,
    
    @SerializedName("carbohydrates") val carbohydrates: Double?,
    @SerializedName("carbohydrates_100g") val carbohydrates100g: Double?,
    @SerializedName("carbohydrates_serving") val carbohydratesServing: Double?,
    
    @SerializedName("fat") val fat: Double?,
    @SerializedName("fat_100g") val fat100g: Double?,
    @SerializedName("fat_serving") val fatServing: Double?
)
