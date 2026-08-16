package com.example.filmeapi.data.api

import com.example.filmeapi.data.model.BuscaFilmesResponse
import com.example.filmeapi.data.model.FilmeDetalheApi
import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApiService {

    @GET("/")
    suspend fun buscarFilmes(
        @Query("apikey") apiKey: String,
        @Query("s") titulo: String,
        @Query("type") tipo: String = "movie",
        @Query("page") pagina: Int = 1
    ): BuscaFilmesResponse

    @GET("/")
    suspend fun buscarDetalhe(
        @Query("apikey") apiKey: String,
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "full"
    ): FilmeDetalheApi
}