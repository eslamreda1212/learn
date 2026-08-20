package com.example.game.data.repository

import com.example.game.data.local.dao.GameDetailsDao
import com.example.game.data.local.dao.GamesDao
import com.example.game.data.mapper.toDomain
import com.example.game.data.mapper.toEntity
import com.example.game.data.remote.RawgApiService
import com.example.game.domain.model.GameDetails
import com.example.game.domain.model.GamesPage
import com.example.game.domain.repository.GamesRepository
import javax.inject.Inject

class GamesRepositoryImpl @Inject constructor(
    private val api: RawgApiService,
    private val gamesDao: GamesDao,
    private val gameDetailsDao: GameDetailsDao
) : GamesRepository {

    override suspend fun getGamesByGenre(
        genreSlug: String,
        page: Int,
        pageSize: Int
    ): GamesPage {
        return runCatching {
            val response = api.getGames(
                genreSlug = genreSlug,
                page = page,
                pageSize = pageSize
            )

            val items = response.results.map { it.toDomain() }
            if (page == 1) {
                gamesDao.deleteByGenre(genreSlug)
            }
            gamesDao.upsertAll(items.map { it.toEntity(genreSlug) })

            GamesPage(
                items = items,
                endReached = response.next == null
            )
        }.getOrElse {
            val cached = gamesDao.getByGenre(genreSlug).map { it.toDomain() }
            GamesPage(
                items = cached,
                endReached = true
            )
        }
    }

    override suspend fun getGameDetails(id: Int): GameDetails {
        return runCatching {
            val details = api.getGameDetails(id).toDomain()
            gameDetailsDao.upsert(details.toEntity())
            details
        }.getOrElse {
            val cached = gameDetailsDao.getById(id)
            if (cached != null) cached.toDomain() else throw it
        }
    }
}
