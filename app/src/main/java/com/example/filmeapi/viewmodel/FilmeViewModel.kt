package com.example.filmeapi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.filmeapi.data.local.FilmeEntity
import com.example.filmeapi.data.repository.FilmeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FilmeViewModel(
    private val repository: FilmeRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<List<FilmeEntity>>>(
            UiState.Loading
        )

    val uiState: StateFlow<UiState<List<FilmeEntity>>> =
        _uiState.asStateFlow()

    init {
        observarBanco()
    }

    private fun observarBanco() {

        viewModelScope.launch {

            repository.observarFilmes()
                .collect { filmes ->

                    _uiState.value =
                        UiState.Success(filmes)
                }
        }
    }

    fun pesquisar(titulo: String) {

        viewModelScope.launch {

            _uiState.value = UiState.Loading

            try {

                repository.pesquisarFilmes(titulo)

            } catch (e: Exception) {

                _uiState.value =
                    UiState.Error(
                        e.message ?: "Erro desconhecido"
                    )
            }
        }
    }
}