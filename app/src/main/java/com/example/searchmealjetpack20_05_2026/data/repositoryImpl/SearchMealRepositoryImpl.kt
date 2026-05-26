package com.example.searchmealjetpack20_05_2026.data.repositoryImpl

import com.example.searchmealjetpack20_05_2026.data.datasource.SearchMealDataSource
import com.example.searchmealjetpack20_05_2026.domain.model.Meal
import com.example.searchmealjetpack20_05_2026.domain.model.toDomain
import com.example.searchmealjetpack20_05_2026.domain.repository.SearchMealRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class SearchMealRepositoryImpl @Inject constructor(private val searchMealDataSource: SearchMealDataSource):
    SearchMealRepository {
    override suspend fun fetchSearchMeal(query: String): Flow<List<Meal>> = flow{
       val data = searchMealDataSource.fetchSearchMeal(query)
        val response = data.meals.map { it.toDomain() }
        emit(response)
    }.flowOn(Dispatchers.IO)
}