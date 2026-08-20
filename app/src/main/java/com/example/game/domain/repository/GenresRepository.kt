package com.example.game.domain.repository

import com.example.game.domain.model.Genre

interface GenresRepository {
    suspend fun getGenres(page: Int, pageSize: Int): List<Genre>
}
