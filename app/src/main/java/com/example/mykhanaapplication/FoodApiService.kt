package com.example.mykhanaapplication

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface FoodApiService {
    @GET("api/json/v1/1/search.php")
    suspend fun searchMeals(@Query("s") query: String = ""): MealResponse
}

object RetrofitInstance {
    private const val BASE_URL = "https://www.themealdb.com/"

    val api: FoodApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FoodApiService::class.java)
    }
}
