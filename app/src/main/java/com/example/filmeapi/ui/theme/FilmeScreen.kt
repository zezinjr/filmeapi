package com.example.filmeapi.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.filmeapi.data.local.FilmeEntity
import com.example.filmeapi.viewmodel.FilmeViewModel
import com.example.filmeapi.viewmodel.UiState

@Composable
fun FilmeScreen(
    viewModel: FilmeViewModel
) {

    val uiState by viewModel.uiState.collectAsState()

    var pesquisa by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Filmes OMDb",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            OutlinedTextField(
                value = pesquisa,
                onValueChange = {
                    pesquisa = it
                },
                label = {
                    Text("Digite o nome do filme")
                },
                modifier = Modifier.weight(1f),
                singleLine = true
            )

            Button(
                onClick = {
                    if (pesquisa.isNotBlank()) {
                        viewModel.pesquisar(pesquisa)
                    }
                }
            ) {
                Text("Buscar")
            }
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        when (val state = uiState) {

            is UiState.Loading -> {

                CircularProgressIndicator()
            }

            is UiState.Success -> {

                ListaFilmes(
                    filmes = state.data
                )
            }

            is UiState.Error -> {

                Text(
                    text = state.mensagem,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
private fun ListaFilmes(
    filmes: List<FilmeEntity>
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {

        items(
            items = filmes,
            key = { filme ->
                filme.imdbID
            }
        ) { filme ->

            FilmeItem(filme)
        }
    }
}

@Composable
private fun FilmeItem(
    filme: FilmeEntity
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {

        Text(
            text = filme.titulo,
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Ano: ${filme.ano}",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Tipo: ${filme.tipo}",
            style = MaterialTheme.typography.bodySmall
        )
    }
}