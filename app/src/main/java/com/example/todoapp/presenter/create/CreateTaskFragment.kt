package com.example.todoapp.presenter.create

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.todoapp.R
import com.example.todoapp.appComponent
import androidx.core.util.Pair
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.todoapp.databinding.FragmentCreateTaskBinding
import com.example.todoapp.di.viewModel.ViewModelFactory
import com.google.android.material.datepicker.MaterialDatePicker
import dev.androidbroadcast.vbpd.viewBinding
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

class CreateTaskFragment: Fragment(R.layout.fragment_create_task) {
    private val binding: FragmentCreateTaskBinding by viewBinding(FragmentCreateTaskBinding::bind)

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    private val viewModel: CreateViewModel by viewModels { viewModelFactory }

    private val dateRangePicker = MaterialDatePicker.Builder.dateRangePicker()
        .setTitleText("Выберите дату")
        .setSelection(
            Pair(
                MaterialDatePicker.todayInUtcMilliseconds(),
                MaterialDatePicker.todayInUtcMilliseconds() + 7 * 86400 * 1000
            )
        )
        .build()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args: CreateTaskFragmentArgs by navArgs()
        viewModel.loadTask(args.taskId)

        viewModel.taskLoaded.observe(viewLifecycleOwner) { task ->
            binding.newTaskTitle.editText?.setText(task.title)
            binding.newTaskDescription.editText?.setText(task.description)
            val sdf = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
            binding.newTaskDateInterval.editText?.setText("${sdf.format(task.startTime)} - ${sdf.format(task.endTime)}")
        }

        binding.newTaskToolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }

        binding.newTaskButtonPickDate.setOnClickListener {
            dateRangePicker.show(childFragmentManager,null)
        }

        dateRangePicker.addOnPositiveButtonClickListener {
            viewModel.saveDates(
                start = it.first,
                end = it.second,
            )

            val sdf = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
            binding.newTaskDateInterval.editText?.setText("${sdf.format(it.first)} - ${sdf.format(it.second)}")
        }

        binding.newTaskToolbar.setOnMenuItemClickListener {
            val title = binding.newTaskTitle.editText?.text.toString()
            val description = binding.newTaskDescription.editText?.text.toString()
            val date = binding.newTaskDateInterval.editText?.text.toString()

            binding.newTaskTitle.error = if (title.isBlank()) "ЗАПОЛНИ ЭТО ПОЛЕ" else null
            binding.newTaskDescription.error = if (description.isBlank()) "ЗАПОЛНИ ЭТО ПОЛЕ" else null
            binding.newTaskDateInterval.error = if (date.isBlank()) "ЗАПОЛНИ ЭТО ПОЛЕ" else null

            if (!title.isBlank() && !description.isBlank() && !date.isBlank()) {

                val isSuccess = viewModel.createTask(title, binding.newTaskDescription.editText?.text.toString())

                if (!isSuccess) {
                    binding.newTaskDateInterval.error = "НУЖНО ВЫБРАТЬ ДАТУ"
                } else {
                    binding.newTaskDateInterval.error = null
                    findNavController().popBackStack()
                }
            }
            true
        }
    }

    override fun onAttach(context: Context) {
        context.appComponent.inject(this)
        super.onAttach(context)
    }
}