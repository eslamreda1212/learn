package com.example.game.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.game.data.local.entity.GameEntity

@Dao
interface GamesDao {
    @Query("SELECT * FROM games WHERE genreSlug = :genreSlug ORDER BY name ASC")
    suspend fun getByGenre(genreSlug: String): List<GameEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<GameEntity>)

    @Query("DELETE FROM games WHERE genreSlug = :genreSlug")
    suspend fun deleteByGenre(genreSlug: String)
}
