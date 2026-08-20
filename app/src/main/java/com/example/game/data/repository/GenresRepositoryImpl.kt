package com.example.game.data.repository

import com.example.game.data.local.dao.GenresDao
import com.example.game.data.mapper.toDomain
import com.example.game.data.mapper.toEntity
import com.example.game.data.remote.RawgApiService
import com.example.game.domain.model.Genre
import com.example.game.domain.repository.GenresRepository
import javax.inject.Inject

class GenresRepositoryImpl @Inject constructor(
    private val api: RawgApiService,
    private val genresDao: GenresDao
) : GenresRepository {

    override suspend fun getGenres(page: Int, pageSize: Int): List<Genre> {
        return runCatching {
            val remote = api.getGenres(page = page, pageSize = pageSize).results.map { it.toDomain() }
            if (page == 1) {
                genresDao.clear()
            }
            genresDao.upsertAll(remote.map { it.toEntity() })
            remote
        }.getOrElse {
            genresDao.getAll().map { it.toDomain() }
        }
    }
}
