package com.example.learningfirstapplication.state_management.data

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

data class Task(val id: Int, val title: String, val count: Int, val isChecked: MutableState<Boolean> = mutableStateOf(false))