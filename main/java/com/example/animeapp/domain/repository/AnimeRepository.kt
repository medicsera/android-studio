package com.example.animeapp.domain.repository

import com.example.animeapp.domain.model.Anime
import com.example.animeapp.domain.model.Result
import kotlinx.coroutines.flow.Flow

interface AnimeRepository {
    // Получить список (сначала кэш, потом сеть)
    fun getTopAnime(forceRefresh: Boolean): Flow<Result<List<Anime>>>

    // Получить детали (сначала кэш, потом сеть)
    fun getAnimeById(id: Int): Flow<Result<Anime>>
}
