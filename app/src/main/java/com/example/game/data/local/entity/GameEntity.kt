package com.example.game.data.local.entity

import androidx.room.Entity

@Entity(
    tableName = "games",
    primaryKeys = ["id", "genreSlug"]
)
data class GameEntity(
    val id: Int,
    val genreSlug: String,
    val name: String,
    val imageUrl: String?,
    val rating: Double,
    val released: String?
)
