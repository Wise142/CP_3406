package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model

data class NutritionItem(
    val name: String,
    val servingSize: String?,
    val calories: Double,
    val protein: Double,
    val carbohydrates: Double?,
    val fat: Double?
)
