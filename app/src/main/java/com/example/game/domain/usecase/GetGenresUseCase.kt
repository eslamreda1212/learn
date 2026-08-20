package com.example.game.domain.usecase

import com.example.game.domain.model.Genre
import com.example.game.domain.repository.GenresRepository
import javax.inject.Inject

class GetGenresUseCase @Inject constructor(
    private val repository: GenresRepository
) {
    suspend operator fun invoke(page: Int, pageSize: Int): List<Genre> {
        return repository.getGenres(page, pageSize)
    }
}
