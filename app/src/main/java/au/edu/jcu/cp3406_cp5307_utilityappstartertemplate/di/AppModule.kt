package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.di

import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.NutritionApiService
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.NutritionRepository
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.NutritionRepositoryImpl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppModule {
    private const val BASE_URL = "https://api.api-ninjas.com/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val nutritionApiService: NutritionApiService by lazy {
        retrofit.create(NutritionApiService::class.java)
    }

    val nutritionRepository: NutritionRepository by lazy {
        NutritionRepositoryImpl(nutritionApiService)
    }
}
