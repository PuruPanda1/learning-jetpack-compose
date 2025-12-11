package com.example.learningfirstapplication.state_management.repository

import com.example.learningfirstapplication.state_management.data.Task

fun getTasks(): List<Task> {
    return List(40) { i -> Task(id = i, title = "Task $i", count = 0)};
}