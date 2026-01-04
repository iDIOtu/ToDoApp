package com.example.todoapp.presenter

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.R
import com.example.todoapp.appComponent
import com.example.todoapp.data.model.TaskEntity
import com.example.todoapp.data.model.TaskState
import com.example.todoapp.databinding.FragmentMainBinding
import com.example.todoapp.di.viewModel.ViewModelFactory
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import dev.androidbroadcast.vbpd.viewBinding
import javax.inject.Inject

class MainFragment: Fragment(R.layout.fragment_main) {
    private val binding: FragmentMainBinding by viewBinding(FragmentMainBinding::bind)
    private val adapter = TasksAdapter(
        onTaskChangeClick = { task ->
            onTaskStateChangeClick(task)
        },
        onTaskEditClick = { task ->
            val action = MainFragmentDirections.actionMainFragmentToCreateTaskFragment(task.id)
            findNavController().navigate(action)
        }
    )
    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    private val viewModel: MainViewModel by viewModels{ viewModelFactory }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with( binding.tasksRecycler) {
            adapter = this@MainFragment.adapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        viewModel.tasks.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        binding.buttonCreateTask.setOnClickListener {
            val directions = MainFragmentDirections.actionMainFragmentToCreateTaskFragment()
            findNavController().navigate(directions)
        }
    }

    private fun onTaskStateChangeClick(task: TaskEntity) {
        val states = TaskState.entries.map { it.name }.toTypedArray()
        var index = states.indexOf(task.state.name)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Выберите состояние")
            .setNeutralButton("Отмена") {_, _ ->}
            .setPositiveButton("Сохранить") {dialog, newState ->
                val taskState = TaskState.entries.get(index)
                viewModel.changeTaskState(task, taskState)
            }
            .setSingleChoiceItems(states, index) {dialog, newState ->
                index = newState
            }
            .show()

    }

    override fun onAttach(context: Context) {
        context.appComponent.inject(this)
        super.onAttach(context)
    }
}