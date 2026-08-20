package com.example.game.data.mapper

import com.example.game.data.remote.dto.GameDetailsDto
import com.example.game.data.remote.dto.GameDto
import com.example.game.domain.model.Game
import com.example.game.domain.model.GameDetails

fun GameDto.toDomain(): Game = Game(
    id = id,
    name = name,
    imageUrl = backgroundImage,
    rating = rating ?: 0.0,
    released = released
)

fun GameDetailsDto.toDomain(): GameDetails = GameDetails(
    id = id,
    name = name,
    imageUrl = backgroundImage,
    rating = rating ?: 0.0,
    released = released,
    description = descriptionRaw.orEmpty()
)
