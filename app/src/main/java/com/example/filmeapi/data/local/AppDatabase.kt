package com.example.filmeapi.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [FilmeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun filmeDao(): FilmeDao
}