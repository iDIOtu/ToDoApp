package com.example.todoapp.domain

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TasksRepository
import javax.inject.Inject

interface CreateTaskUseCase {
    suspend operator fun invoke(task: TaskEntity)
}

class CreateTaskUseCaseImpl @Inject constructor(
    private val repository: TasksRepository
): CreateTaskUseCase {

    override suspend fun invoke(task: TaskEntity) {
        repository.createTask(task)
    }
}