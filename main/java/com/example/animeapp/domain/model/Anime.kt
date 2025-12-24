package com.example.animeapp.domain.model

data class Anime(
    val id: Int,
    val title: String,
    val imageUrl: String,
    val score: Double?,
    val synopsis: String?,
    val episodes: Int?
)
