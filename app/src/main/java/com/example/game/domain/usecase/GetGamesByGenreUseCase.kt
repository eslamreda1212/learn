package com.example.game.domain.usecase

import com.example.game.domain.model.GamesPage
import com.example.game.domain.repository.GamesRepository
import javax.inject.Inject

class GetGamesByGenreUseCase @Inject constructor(
    private val repository: GamesRepository
) {
    suspend operator fun invoke(
        genreSlug: String,
        page: Int,
        pageSize: Int
    ): GamesPage = repository.getGamesByGenre(genreSlug, page, pageSize)
}
