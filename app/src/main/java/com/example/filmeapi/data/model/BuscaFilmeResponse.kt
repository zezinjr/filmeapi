package com.example.filmeapi.data.model

data class BuscaFilmesResponse(
    val Search: List<FilmeApi>?,
    val totalResults: String?,
    val Response: String,
    val Error: String?
)