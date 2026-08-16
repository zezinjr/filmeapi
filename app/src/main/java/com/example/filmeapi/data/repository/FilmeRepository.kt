package com.example.filmeapi.data.repository

import com.example.filmeapi.data.api.OmdbApiService
import com.example.filmeapi.data.local.FilmeDao
import com.example.filmeapi.data.local.FilmeEntity
import kotlinx.coroutines.flow.Flow

class FilmeRepository(
    private val api: OmdbApiService,
    private val dao: FilmeDao,
    private val apiKey: String
) {

    fun observarFilmes(): Flow<List<FilmeEntity>> {
        return dao.observarFilmes()
    }

    suspend fun pesquisarFilmes(
        titulo: String
    ) {

        val resposta = api.buscarFilmes(
            apiKey = apiKey,
            titulo = titulo
        )

        if (resposta.Response == "False") {
            throw Exception(
                resposta.Error ?: "Erro na API"
            )
        }

        val filmes = resposta.Search
            .orEmpty()
            .map { filme ->

                FilmeEntity(
                    imdbID = filme.imdbID,
                    titulo = filme.Title,
                    ano = filme.Year,
                    tipo = filme.Type,
                    poster = filme.Poster
                )
            }

        dao.limparFilmes()

        dao.inserirFilmes(filmes)
    }
}