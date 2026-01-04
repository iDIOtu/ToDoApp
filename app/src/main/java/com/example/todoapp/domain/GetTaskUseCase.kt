package com.example.todoapp.domain

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.repository.TasksRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetTaskUseCase {
    operator fun invoke(): Flow<List<TaskEntity>>
}

class GetTaskUseCaseImpl @Inject constructor(
    private val repository: TasksRepository,
): GetTaskUseCase {

    override fun invoke(): Flow<List<TaskEntity>> =
        repository.getAllTAsks()
}