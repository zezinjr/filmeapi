package com.example.filmeapi.viewmodel

sealed class UiState<out T> {

    data object Loading : UiState<Nothing>()

    data class Success<T>(
        val data: T
    ) : UiState<T>()

    data class Error(
        val mensagem: String
    ) : UiState<Nothing>()
}