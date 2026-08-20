package com.example.game.data.mapper

import com.example.game.data.local.entity.GameDetailsEntity
import com.example.game.data.local.entity.GameEntity
import com.example.game.data.local.entity.GenreEntity
import com.example.game.domain.model.Game
import com.example.game.domain.model.GameDetails
import com.example.game.domain.model.Genre

fun GenreEntity.toDomain(): Genre = Genre(
    id = id,
    name = name,
    slug = slug
)

fun Genre.toEntity(): GenreEntity = GenreEntity(
    id = id,
    name = name,
    slug = slug
)

fun GameEntity.toDomain(): Game = Game(
    id = id,
    name = name,
    imageUrl = imageUrl,
    rating = rating,
    released = released
)

fun Game.toEntity(genreSlug: String): GameEntity = GameEntity(
    id = id,
    genreSlug = genreSlug,
    name = name,
    imageUrl = imageUrl,
    rating = rating,
    released = released
)

fun GameDetailsEntity.toDomain(): GameDetails = GameDetails(
    id = id,
    name = name,
    imageUrl = imageUrl,
    rating = rating,
    released = released,
    description = description
)

fun GameDetails.toEntity(): GameDetailsEntity = GameDetailsEntity(
    id = id,
    name = name,
    imageUrl = imageUrl,
    rating = rating,
    released = released,
    description = description
)
