package com.example.searchmealjetpack20_05_2026.presentation.ui.screens

import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable

@Composable
fun SearchTextBar(text: String, onValueChange:(String)-> Unit) {
    OutlinedTextField(value = text, onValueChange = onValueChange)
}