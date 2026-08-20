package com.example.game.di

import android.content.Context
import androidx.room.Room
import com.example.game.data.local.AppDatabase
import com.example.game.data.local.dao.GameDetailsDao
import com.example.game.data.local.dao.GamesDao
import com.example.game.data.local.dao.GenresDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DB_NAME = "rawg_cache.db"

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, DB_NAME)
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideGenresDao(db: AppDatabase): GenresDao = db.genresDao()

    @Provides
    fun provideGamesDao(db: AppDatabase): GamesDao = db.gamesDao()

    @Provides
    fun provideGameDetailsDao(db: AppDatabase): GameDetailsDao = db.gameDetailsDao()
}
