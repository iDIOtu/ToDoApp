package com.example.todoapp.presenter.create

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import com.example.todoapp.domain.CreateTaskUseCase
import com.example.todoapp.domain.GetTaskByIdUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

class CreateViewModel @Inject constructor(
    private val createTaskUseCase: CreateTaskUseCase,
    private val getTaskByIdUseCase: GetTaskByIdUseCase
): ViewModel() {
    private var startDate: Long? = null
    private var endDate: Long? = null
    private var existingTask: TaskEntity? = null

    private val _taskLoaded = MutableLiveData<TaskEntity>()
    val taskLoaded: LiveData<TaskEntity>
        get() = _taskLoaded

    fun loadTask(id: Int) {
        if (id == -1) return
        viewModelScope.launch(Dispatchers.IO) {
            getTaskByIdUseCase(id).let {
                existingTask = it
                startDate = it.startTime
                endDate = it.endTime
                _taskLoaded.postValue(it)
            }
        }
    }

    fun createTask(
        title: String?,
        description: String?
    ) : Boolean {

        if (startDate == null || endDate == null) return false

        viewModelScope.launch(Dispatchers.IO) {
            val task = existingTask?.copy(
                title = title!!,
                description = description!!,
                startTime = startDate!!,
                endTime = endDate!!
            ) ?: TaskEntity(
                title = title!!,
                description = description!!,
                startTime = startDate!!,
                endTime = endDate!!,
                state = TaskState.TODO
            )

            createTaskUseCase(task)
        }

        return true
    }

    fun saveDates(start: Long?, end: Long?) {
        startDate = start
        endDate = end
    }
}