package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model

data class FoodLogItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val protein: Double,
    val calories: Double,
    val carbohydrates: Double?,
    val fat: Double?
)
