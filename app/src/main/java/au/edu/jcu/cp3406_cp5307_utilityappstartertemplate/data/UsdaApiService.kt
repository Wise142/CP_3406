package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data

import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.UsdaResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface UsdaApiService {
    @GET("fdc/v1/foods/search")
    suspend fun searchFoods(
        @Query("query") query: String,
        @Query("api_key") apiKey: String
    ): UsdaResponse
}
