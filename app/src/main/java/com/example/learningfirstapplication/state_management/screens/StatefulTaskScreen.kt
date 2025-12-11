package com.example.learningfirstapplication.state_management.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.learningfirstapplication.state_management.data.Task
import com.example.learningfirstapplication.state_management.state.TaskViewModel

@Composable
fun StatefulTaskScreen(
    modifier: Modifier = Modifier,
    taskViewModel: TaskViewModel = viewModel()
) {
    val tasks = taskViewModel.tasks
    val onClose:(Task) -> Unit = { task -> taskViewModel.remove(task) }
    val onCheck:(Task, Boolean) -> Unit = { task, checked -> taskViewModel.toggleCheck(task,checked) }
    StatelessTaskScreen(modifier, tasks, onClose, onCheck)

}

@Composable
fun StatelessTaskScreen(
    modifier: Modifier = Modifier,
    tasks: List<Task>,
    onClose: (Task) -> Unit,
    onCheck: (Task, Boolean) -> Unit
) {
    LazyColumn() {
        items(items = tasks, key = {task -> task.id}){task ->
            StatelessTaskItem(modifier,
                task,
                task.isChecked.value,
                {isChecked -> onCheck(task, isChecked) },
                onClose)
        }
    }
}

// stateful item as it contains isChecked state
//@Composable
//fun StatefulTaskItem(
//    modifier: Modifier = Modifier,
//    task: Task,
//    onCLose: (Task) -> Unit,
//    onCheck: (Task) -> Boolean
//) {
//    StatelessTaskItem(modifier, task, onCheck, onCLose)
//}

@Composable
fun StatelessTaskItem(
    modifier: Modifier = Modifier,
    task: Task,
    isChecked: Boolean,
    onCheck: (Boolean) -> Unit,
    onClose: (Task) -> Unit
) {
    Row() {
        Text("${task.title} has been done ${task.count} times")
        Checkbox(
            checked = isChecked,
            onCheckedChange = onCheck
        )
        IconButton(onClick = {onClose(task)}) {
            Icon(Icons.Filled.Close, contentDescription = "Close")
        }

    }
}