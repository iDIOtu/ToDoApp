package com.example.todoapp.presenter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.databinding.ItemTaskBinding
import java.text.SimpleDateFormat
import java.util.Locale

class TasksAdapter(
    private val onTaskChangeClick: (TaskEntity) -> Unit,
    private val onTaskEditClick: (TaskEntity) -> Unit
): ListAdapter<TaskEntity, TasksAdapter.TaskViewHolder>(TasksDiffUtil()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        val context = parent.context
        val inflater = LayoutInflater.from(context)
        val binding = ItemTaskBinding.inflate(inflater, parent, false)
        return TaskViewHolder(
            onTaskChangeClick,
            onTaskEditClick,
            binding
        )
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    class TaskViewHolder(
        private val onTaskChangeClick: (TaskEntity) -> Unit,
        private val onTaskEditClick: (TaskEntity) -> Unit,
        private val binding: ItemTaskBinding,
    ): RecyclerView.ViewHolder(binding.root) {

        fun bind(task: TaskEntity) = with(binding) {
            val formater = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

            itemTaskTitle.text = task.title
            itemTaskDescription.text = task.description
            itemTaskStatus.text = task.state.name
            itemTaskStatus.setOnClickListener {
                onTaskChangeClick(task)
            }
            itemView.setOnClickListener {
                onTaskEditClick(task)
            }

            itemTaskStartTime.text = formater.format(task.startTime)
            itemTaskEndTime.text = formater.format(task.endTime)
        }
    }

    private class TasksDiffUtil: DiffUtil.ItemCallback<TaskEntity> () {
        override fun areItemsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean =
            oldItem == newItem

        override fun areContentsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean =
            oldItem == newItem
    }
}