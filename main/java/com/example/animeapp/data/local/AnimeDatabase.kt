package com.example.animeapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.animeapp.data.local.AnimeEntity

@Database(entities = [AnimeEntity::class], version = 1)
abstract class AnimeDatabase : RoomDatabase() {
    abstract fun animeDao(): AnimeDao
}
