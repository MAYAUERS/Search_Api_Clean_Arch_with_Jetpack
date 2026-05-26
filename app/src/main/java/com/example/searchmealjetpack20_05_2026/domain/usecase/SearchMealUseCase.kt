package com.example.searchmealjetpack20_05_2026.domain.usecase

import com.example.searchmealjetpack20_05_2026.domain.repository.SearchMealRepository
import javax.inject.Inject

class SearchMealUseCase @Inject constructor(private val searchMealRepository: SearchMealRepository) {

    suspend operator fun invoke(query: String) = searchMealRepository.fetchSearchMeal(query)
}