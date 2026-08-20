package com.example.game.data.mapper

import com.example.game.data.remote.dto.GenreDto
import com.example.game.domain.model.Genre

fun GenreDto.toDomain(): Genre = Genre(
    id = id,
    name = name,
    slug = slug
)
