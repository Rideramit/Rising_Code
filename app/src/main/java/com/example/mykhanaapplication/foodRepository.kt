package com.example.mykhanaapplication

class FoodRepository {
    suspend fun getMeals(query: String = ""): Result<List<Meal>> {
        return try {
            val response = RetrofitInstance.api.searchMeals(query)
            Result.success(response.meals ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
