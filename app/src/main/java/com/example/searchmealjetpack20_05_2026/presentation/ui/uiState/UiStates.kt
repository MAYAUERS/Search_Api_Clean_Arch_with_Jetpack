package com.example.searchmealjetpack20_05_2026.presentation.ui.uiState

sealed class UiStates<out T> {

    object Loading : UiStates<Nothing>()
    object Empty : UiStates<Nothing>()

    class Success<T>(val data: T) : UiStates<T>()
    class Error<T>(val throwable: Throwable) : UiStates<T>()

}