package com.example.todoapp.data.repository

import com.example.todoapp.data.db.TasksDAO
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface TasksRepository {
    fun getAllTAsks(): Flow<List<TaskEntity>>

    suspend fun updateTaskState(taskEntity: TaskEntity, taskState: TaskState)
    suspend fun createTask(taskEntity: TaskEntity)

    suspend fun getTaskById(id: Int): TaskEntity
}

class TasksRepositoryImpl @Inject constructor(private val dao: TasksDAO): TasksRepository {

    override fun getAllTAsks(): Flow<List<TaskEntity>> = dao.getAllTasks()


    override suspend fun updateTaskState(taskEntity: TaskEntity, taskState: TaskState) {
        dao.upsertTask(
            taskEntity.copy(
                state = taskState
            )
        )
    }

    override suspend fun createTask(taskEntity: TaskEntity) {
        dao.upsertTask(
            taskEntity
        )
    }

    override suspend fun getTaskById(id: Int): TaskEntity = dao.getTaskById(id)
}