package com.example.searchmealjetpack20_05_2026.domain.repository

import com.example.searchmealjetpack20_05_2026.data.dto.SearchMealDto
import com.example.searchmealjetpack20_05_2026.domain.model.Meal
import kotlinx.coroutines.flow.Flow

interface SearchMealRepository {
    suspend fun fetchSearchMeal(query:String): Flow<List<Meal>>
}