package com.example.firstapp.DI

import com.example.firstapp.data.remote.RickAndMortyApi
import com.example.firstapp.data.repository.CharactersRepository
import com.example.firstapp.data.repository.CharactersRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideCharactersRepository(
        api: RickAndMortyApi
    ): CharactersRepository = CharactersRepositoryImpl(api)
}