package com.example.todoapp.domain

import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import com.example.todoapp.data.repository.TasksRepository
import javax.inject.Inject

interface UpdateTaskStateUseCase {
    suspend operator fun invoke(
        task: TaskEntity,
        taskStates: TaskState
    )
}

class UpdateTaskStateUseCaseImpl @Inject constructor(
    private val repository: TasksRepository,
): UpdateTaskStateUseCase {

    override suspend fun invoke(task: TaskEntity, taskStates:  TaskState) {
        repository.updateTaskState(
            taskEntity = task,
            taskState = taskStates
        )
    }

}