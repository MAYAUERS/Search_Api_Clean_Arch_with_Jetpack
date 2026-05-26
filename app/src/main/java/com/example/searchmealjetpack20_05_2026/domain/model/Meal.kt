package com.example.searchmealjetpack20_05_2026.domain.model

import com.example.searchmealjetpack20_05_2026.data.dto.MealDto
import kotlin.String


data class Meal(
    val idMeal: String,
    val strArea: String,
    val strCategory: String,
    val strMealThumb: String,
)

fun MealDto.toDomain(): Meal = Meal(
    idMeal = idMeal,
    strArea = strArea,
    strCategory = strCategory,
    strMealThumb = strMealThumb,
)
