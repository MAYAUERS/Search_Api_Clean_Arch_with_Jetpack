package com.example.searchmealjetpack20_05_2026.data.remote

import com.example.searchmealjetpack20_05_2026.data.dto.SearchMealDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("search.php")
    suspend fun fetchSearchMeal(@Query("f") query: String): SearchMealDto
}