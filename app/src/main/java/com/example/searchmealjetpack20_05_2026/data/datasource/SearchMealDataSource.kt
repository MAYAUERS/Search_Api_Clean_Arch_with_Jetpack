package com.example.searchmealjetpack20_05_2026.data.datasource

import com.example.searchmealjetpack20_05_2026.data.dto.SearchMealDto

interface SearchMealDataSource {
    suspend fun fetchSearchMeal(query:String): SearchMealDto
}