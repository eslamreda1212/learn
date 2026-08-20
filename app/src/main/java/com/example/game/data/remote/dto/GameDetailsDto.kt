package com.example.game.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class GameDetailsDto(
    @Json(name = "id") val id: Int,
    @Json(name = "name") val name: String,
    @Json(name = "background_image") val backgroundImage: String?,
    @Json(name = "rating") val rating: Double?,
    @Json(name = "released") val released: String?,
    @Json(name = "description_raw") val descriptionRaw: String?
)
