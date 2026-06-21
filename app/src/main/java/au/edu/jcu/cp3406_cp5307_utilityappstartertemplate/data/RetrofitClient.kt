package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient

object RetrofitClient {
    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .header("User-Agent", "ProteinTrackerApp/1.0 (contact: support@jcu.edu.au)")
                .build()
            chain.proceed(request)
        }
        .build()

    private val usdaRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.nal.usda.gov/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val openFoodFactsRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://world.openfoodfacts.org/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val usdaApiService: UsdaApiService by lazy {
        usdaRetrofit.create(UsdaApiService::class.java)
    }

    val openFoodFactsApiService: OpenFoodFactsApiService by lazy {
        openFoodFactsRetrofit.create(OpenFoodFactsApiService::class.java)
    }
}
