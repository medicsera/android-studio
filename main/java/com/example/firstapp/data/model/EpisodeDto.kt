package com.example.firstapp.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class EpisodeDto(
    val id: Int,
    val name: String,
    val air_date: String,
    val episode: String
)