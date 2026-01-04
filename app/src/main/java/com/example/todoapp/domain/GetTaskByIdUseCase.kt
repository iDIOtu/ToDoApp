package com.example.todoapp.domain

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TasksRepository
import javax.inject.Inject

interface GetTaskByIdUseCase {
    suspend operator fun invoke(id: Int): TaskEntity
}

class GetTaskByIdUseCaseImpl @Inject constructor(
    private val repository: TasksRepository
): GetTaskByIdUseCase {

    override suspend fun invoke(id: Int): TaskEntity {
        return repository.getTaskById(id)
    }
}