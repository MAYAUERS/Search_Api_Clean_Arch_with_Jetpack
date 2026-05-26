package com.example.searchmealjetpack20_05_2026.presentation.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.searchmealjetpack20_05_2026.presentation.ui.uiState.UiStates
import com.example.searchmealjetpack20_05_2026.presentation.viewmodel.SearchMealViewModel

@Composable
fun MainScreen(vm: SearchMealViewModel = hiltViewModel()) {

    val uiState by vm.uiState.collectAsStateWithLifecycle(UiStates.Loading)
    val searchText by vm.searchQuery.collectAsStateWithLifecycle()

    Column() {
        SearchTextBar(text = searchText, onValueChange = {vm.searchMealQuery(it)})

        when(val state = uiState){
            is UiStates.Loading->{
                CircularProgressIndicator()
            }
            is UiStates.Empty->{
                Text("No Data")
            }
            is UiStates.Error->{
                Text("${state.throwable}")
            }
            is UiStates.Success->{
                val list = state.data
                ShowSearchResult(list)
            }
        }
    }
}

