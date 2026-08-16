package com.example.filmeapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.filmeapi.data.api.RetrofitInstance
import com.example.filmeapi.data.local.AppDatabase
import com.example.filmeapi.data.repository.FilmeRepository
import com.example.filmeapi.ui.theme.FilmeScreen
import com.example.filmeapi.viewmodel.FilmeViewModel
import com.example.filmeapi.viewmodel.FilmeViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Criando o banco Room
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "filmes.db"
        ).build()

        // Criando o Repository
        val repository = FilmeRepository(
            api = RetrofitInstance.api,
            dao = database.filmeDao(),
            apiKey = "ca78ea23"
        )

        // Factory do ViewModel
        val factory = FilmeViewModelFactory(repository)

        setContent {

            val viewModel: FilmeViewModel = viewModel(
                factory = factory
            )

            FilmeScreen(
                viewModel = viewModel
            )
        }
    }
}