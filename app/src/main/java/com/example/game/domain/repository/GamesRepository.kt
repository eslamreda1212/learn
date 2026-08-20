package com.example.game.domain.repository

import com.example.game.domain.model.Game
import com.example.game.domain.model.GameDetails
import com.example.game.domain.model.GamesPage

interface GamesRepository {
    suspend fun getGamesByGenre(
        genreSlug: String,
        page: Int,
        pageSize: Int
    ): GamesPage

    suspend fun getGameDetails(id: Int): GameDetails
}
