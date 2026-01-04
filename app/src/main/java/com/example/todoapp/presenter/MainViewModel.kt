package com.example.todoapp.presenter

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import com.example.todoapp.domain.GetTaskUseCase
import com.example.todoapp.domain.UpdateTaskStateUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel @Inject constructor(
    private val getTaskUseCase: GetTaskUseCase,
    private val updateTaskStateUseCase: UpdateTaskStateUseCase,
): ViewModel() {

    private val _tasks = MutableLiveData<List<TaskEntity>>()
    val tasks: LiveData<List<TaskEntity>>
        get() = _tasks

    init {
        viewModelScope.launch(Dispatchers.IO) {
            getTaskUseCase().collect {
                _tasks.postValue(it)
            }
        }
    }

    fun changeTaskState(task: TaskEntity, taskState: TaskState) {
        viewModelScope.launch(Dispatchers.IO) {
            updateTaskStateUseCase(
                task = task,
                taskStates = taskState
            )
        }
    }
}