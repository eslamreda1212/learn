package com.example.game.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.game.data.local.entity.GenreEntity

@Dao
interface GenresDao {
    @Query("SELECT * FROM genres ORDER BY name ASC")
    suspend fun getAll(): List<GenreEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<GenreEntity>)

    @Query("DELETE FROM genres")
    suspend fun clear()
}
