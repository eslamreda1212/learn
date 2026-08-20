package com.example.game.di

import com.example.game.BuildConfig
import com.example.game.data.remote.ApiKeyInterceptor
import com.example.game.data.remote.RawgApiService
import com.example.game.data.local.dao.GameDetailsDao
import com.example.game.data.local.dao.GamesDao
import com.example.game.data.local.dao.GenresDao
import com.example.game.data.repository.GamesRepositoryImpl
import com.example.game.data.repository.GenresRepositoryImpl
import com.example.game.domain.repository.GamesRepository
import com.example.game.domain.repository.GenresRepository
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://api.rawg.io/api/"

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BASIC
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }

        return OkHttpClient.Builder()
            .addInterceptor(ApiKeyInterceptor(BuildConfig.RAWG_API_KEY))
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        moshi: Moshi
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Provides
    @Singleton
    fun provideRawgApiService(retrofit: Retrofit): RawgApiService {
        return retrofit.create(RawgApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideGamesRepository(
        api: RawgApiService,
        gamesDao: GamesDao,
        gameDetailsDao: GameDetailsDao
    ): GamesRepository {
        return GamesRepositoryImpl(api, gamesDao, gameDetailsDao)
    }

    @Provides
    @Singleton
    fun provideGenresRepository(
        api: RawgApiService,
        genresDao: GenresDao
    ): GenresRepository {
        return GenresRepositoryImpl(api, genresDao)
    }
}
