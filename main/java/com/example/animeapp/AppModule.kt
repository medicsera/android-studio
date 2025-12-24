package com.example.animeapp

import android.app.Application
import androidx.room.Room
import com.example.animeapp.data.local.AnimeDao
import com.example.animeapp.data.local.AnimeDatabase
import com.example.animeapp.data.remote.AnimeApi
import com.example.animeapp.data.repository.AnimeRepositoryImpl
import com.example.animeapp.domain.repository.AnimeRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAnimeDatabase(app: Application): AnimeDatabase {
        return Room.databaseBuilder(
            app,
            AnimeDatabase::class.java,
            "anime_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideAnimeDao(db: AnimeDatabase): AnimeDao = db.animeDao()

    @Provides
    @Singleton
    fun provideAnimeApi(): AnimeApi {
        val json = Json { ignoreUnknownKeys = true }
        return Retrofit.Builder()
            .baseUrl("https://api.jikan.moe/v4/")
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(AnimeApi::class.java)
    }

    @Provides
    @Singleton
    fun provideAnimeRepository(api: AnimeApi, dao: AnimeDao): AnimeRepository {
        return AnimeRepositoryImpl(api, dao)
    }
}
