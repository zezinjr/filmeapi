package com.example.filmeapi.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "filmes")
data class FilmeEntity(

    @PrimaryKey
    val imdbID: String,

    val titulo: String,

    val ano: String,

    val tipo: String,

    val poster: String
)