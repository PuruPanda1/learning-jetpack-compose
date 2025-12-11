package com.example.learningfirstapplication.state_management.state

import android.util.Log
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import com.example.learningfirstapplication.state_management.data.Task
import com.example.learningfirstapplication.state_management.repository.getTasks

class TaskViewModel : ViewModel(){
    private val _tasks = getTasks().toMutableStateList()
    val tasks: List<Task> // Accessible but not modifiable from outside
        get() = _tasks

    fun remove(item: Task){
        _tasks.remove(item)
    }

    fun toggleCheck(task: Task, checked: Boolean) {
        Log.d("CHECKEDSTATE", "toggleCheck: ${task.isChecked}  and checked = $checked ")
        _tasks.find { it -> it.id == task.id }?.let { item ->
            item.isChecked.value = checked
        }
    }
}