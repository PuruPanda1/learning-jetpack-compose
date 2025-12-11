package com.example.learningfirstapplication

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun StateHosting(modifier: Modifier = Modifier) {
    var text2 by remember { mutableStateOf("hey there") }

    ChildComposable(text = text2, onTextChange = {str ->
       text2 = str
    })
}

@Composable
fun ChildComposable(text:String, onTextChange:(String)->Unit) {
    TextField(
        label = { Text("Enter your name") },
        value = text,
        onValueChange = onTextChange
    )
}