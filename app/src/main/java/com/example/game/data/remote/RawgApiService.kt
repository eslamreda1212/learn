package com.example.game.data.remote

import com.example.game.data.remote.dto.GameDetailsDto
import com.example.game.data.remote.dto.GamesResponseDto
import com.example.game.data.remote.dto.GenresResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RawgApiService {

    @GET("games")
    suspend fun getGames(
        @Query("genres") genreSlug: String,
        @Query("page") page: Int,
        @Query("page_size") pageSize: Int
    ): GamesResponseDto

    @GET("games/{id}")
    suspend fun getGameDetails(
        @Path("id") id: Int
    ): GameDetailsDto

    @GET("genres")
    suspend fun getGenres(
        @Query("page") page: Int,
        @Query("page_size") pageSize: Int
    ): GenresResponseDto
}
