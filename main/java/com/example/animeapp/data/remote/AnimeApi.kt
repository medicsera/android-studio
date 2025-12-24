package com.example.animeapp.data.remote

import com.example.animeapp.data.remote.dto.AnimeResponse
import com.example.animeapp.data.remote.dto.AnimeSingleResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface AnimeApi {
    @GET("top/anime")
    suspend fun getTopAnime(): AnimeResponse

    @GET("anime/{id}")
    suspend fun getAnimeById(@Path("id") id: Int): AnimeSingleResponse
}
