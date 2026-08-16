package com.example.filmeapi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FilmeDao {

    @Query("SELECT * FROM filmes")
    fun observarFilmes(): Flow<List<FilmeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirFilmes(
        filmes: List<FilmeEntity>
    )

    @Query("DELETE FROM filmes")
    suspend fun limparFilmes()

    @Query("SELECT * FROM filmes WHERE imdbID = :imdbID")
    suspend fun buscarFilme(
        imdbID: String
    ): FilmeEntity?
}