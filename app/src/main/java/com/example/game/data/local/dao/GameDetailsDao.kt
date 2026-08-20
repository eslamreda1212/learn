package com.example.game.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.game.data.local.entity.GameDetailsEntity

@Dao
interface GameDetailsDao {
    @Query("SELECT * FROM game_details WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): GameDetailsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: GameDetailsEntity)
}
