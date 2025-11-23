package com.example.firstapp.data.repository

import com.example.firstapp.data.model.CharacterDto
import com.example.firstapp.data.model.CharactersResponseDto
import com.example.firstapp.data.model.EpisodeDto

interface CharactersRepository {
    suspend fun getCharactersPage(page: Int): CharactersResponseDto
    suspend fun getCharacter(id: Int): CharacterDto
    suspend fun getEpisodesByUrls(urls: List<String>): List<EpisodeDto>
}