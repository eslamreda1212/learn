package com.example.game.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.game.data.local.dao.GameDetailsDao
import com.example.game.data.local.dao.GamesDao
import com.example.game.data.local.dao.GenresDao
import com.example.game.data.local.entity.GameDetailsEntity
import com.example.game.data.local.entity.GameEntity
import com.example.game.data.local.entity.GenreEntity

@Database(
    entities = [
        GenreEntity::class,
        GameEntity::class,
        GameDetailsEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun genresDao(): GenresDao
    abstract fun gamesDao(): GamesDao
    abstract fun gameDetailsDao(): GameDetailsDao
}
