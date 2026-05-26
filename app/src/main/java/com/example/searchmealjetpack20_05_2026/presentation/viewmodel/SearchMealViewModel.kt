package com.example.searchmealjetpack20_05_2026.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.searchmealjetpack20_05_2026.domain.model.Meal
import com.example.searchmealjetpack20_05_2026.domain.usecase.SearchMealUseCase
import com.example.searchmealjetpack20_05_2026.presentation.ui.uiState.UiStates
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class SearchMealViewModel @Inject constructor(private val searchMealUseCase: SearchMealUseCase) : ViewModel() {

    val _searchQuery = MutableStateFlow("")
    var searchQuery = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val uiState: Flow<UiStates<List<Meal>>> = searchQuery
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query->
            (if (query.isEmpty()){
               flowOf(UiStates.Empty)
            }else{
                searchMealUseCase(query).map { data->
                    if (data.isEmpty()){
                        UiStates.Empty
                    }else {
                        UiStates.Success(data)
                    }
                }.onStart { emit(UiStates.Loading) }.catch { e->
                    emit(UiStates.Error(e))
                }.stateIn(viewModelScope, initialValue = UiStates.Loading,
                    started = SharingStarted.WhileSubscribed(5000))
            }) as Flow<UiStates<List<Meal>>>
        }

    fun searchMealQuery(query: String){
        _searchQuery.value = query
    }
}