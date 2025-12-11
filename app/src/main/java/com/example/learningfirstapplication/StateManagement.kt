package com.example.learningfirstapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun StateManagement(){
//    value is not stored after rotation
    var count by remember { mutableStateOf(0) }
//    rememberSaveable stores value even after restart
    var count2 by rememberSaveable {mutableStateOf(0)}
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("$count2", fontSize = 44.sp)
        Button(onClick = {
            count2++;
        }) {
            Text("Increment")
        }
    }
}