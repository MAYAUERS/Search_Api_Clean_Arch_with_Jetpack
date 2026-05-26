package com.example.searchmealjetpack20_05_2026.data.datasourceImpl

import com.example.searchmealjetpack20_05_2026.data.datasource.SearchMealDataSource
import com.example.searchmealjetpack20_05_2026.data.dto.SearchMealDto
import com.example.searchmealjetpack20_05_2026.data.remote.ApiService
import javax.inject.Inject

class SearchMealDataSourceImpl @Inject constructor(private val apiService: ApiService):
    SearchMealDataSource {
    override suspend fun fetchSearchMeal(query:String): SearchMealDto = apiService.fetchSearchMeal(query)
}