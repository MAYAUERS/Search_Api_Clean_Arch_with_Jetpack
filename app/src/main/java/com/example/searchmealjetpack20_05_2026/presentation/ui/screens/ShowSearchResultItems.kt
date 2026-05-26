package com.example.searchmealjetpack20_05_2026.presentation.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.searchmealjetpack20_05_2026.domain.model.Meal

@Composable
fun ShowSearchResultItems(meal: Meal) {

    Card(modifier = Modifier.fillMaxSize().padding(8.dp),
        shape = CutCornerShape(topEnd = 24.dp),
    ) {
        Row() {
            AsyncImage(model = meal.strMealThumb,
                contentDescription = meal.idMeal,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(80.dp))
            Column(modifier = Modifier.padding(8.dp)) {
                Text(meal.idMeal,
                    style = MaterialTheme.typography.bodyMedium)
                Text(meal.strArea,style = MaterialTheme.typography.bodyMedium)
                Text(meal.strCategory,style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}