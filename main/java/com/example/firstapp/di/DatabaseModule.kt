package com.example.firstapp.di

import android.content.Context
import com.example.firstapp.data.TaskDao
import com.example.firstapp.data.TasksDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideTasksDatabase(
        @ApplicationContext context: Context
    ): TasksDatabase {
        return TasksDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideTaskDao(
        database: TasksDatabase
    ): TaskDao = database.taskDao()
}
