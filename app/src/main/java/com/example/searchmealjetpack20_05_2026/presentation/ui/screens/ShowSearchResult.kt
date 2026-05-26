package com.example.searchmealjetpack20_05_2026.presentation.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.searchmealjetpack20_05_2026.domain.model.Meal

@Composable
fun ShowSearchResult(meal: List<Meal>) {

    LazyColumn() {
        items(items = meal, key = {it.idMeal}){mealList->
            ShowSearchResultItems(mealList)
        }
    }
}