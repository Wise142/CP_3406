package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data

import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.ApiNutritionItem
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface NutritionApiService {
    @GET("v1/nutrition")
    suspend fun getNutrition(
        @Header("X-Api-Key") apiKey: String,
        @Query("query") query: String
    ): List<ApiNutritionItem>
}
