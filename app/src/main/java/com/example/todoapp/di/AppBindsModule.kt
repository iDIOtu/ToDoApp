package com.example.todoapp.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.todoapp.data.db.TasksDAO
import com.example.todoapp.data.db.TasksDatabase
import com.example.todoapp.data.repository.TasksRepository
import com.example.todoapp.data.repository.TasksRepositoryImpl
import com.example.todoapp.domain.CreateTaskUseCase
import com.example.todoapp.domain.CreateTaskUseCaseImpl
import com.example.todoapp.domain.GetTaskByIdUseCase
import com.example.todoapp.domain.GetTaskByIdUseCaseImpl
import com.example.todoapp.domain.GetTaskUseCase
import com.example.todoapp.domain.GetTaskUseCaseImpl
import com.example.todoapp.domain.UpdateTaskStateUseCase
import com.example.todoapp.domain.UpdateTaskStateUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
interface AppBindsModule {

    @Binds
    @Singleton
    fun binTaskRepository(impl: TasksRepositoryImpl): TasksRepository

    @Binds
    @Singleton
    fun bindGetTaskUseCase(impl: GetTaskUseCaseImpl): GetTaskUseCase

    @Binds
    @Singleton
    fun bindUpdateTaskStateUseCase(impl: UpdateTaskStateUseCaseImpl): UpdateTaskStateUseCase

    @Binds
    @Singleton
    fun bindCreateTaskUseCase(impl: CreateTaskUseCaseImpl): CreateTaskUseCase

    @Binds
    @Singleton
    fun bindGetTaskByIdUseCase(impl: GetTaskByIdUseCaseImpl): GetTaskByIdUseCase

    companion object {
        @Provides
        fun provideContext(
            app: Application,
        ): Context =
            app.applicationContext

        @Provides
        @Singleton
        fun provideDB(
            context: Context,
        ): TasksDatabase =
            Room.databaseBuilder(
                context,
                TasksDatabase::class.java,
                "tasks.db"
            ).build()

        @Provides
        @Singleton
        fun provideDao(
            db: TasksDatabase
        ): TasksDAO = db.tasksDao
    }
}