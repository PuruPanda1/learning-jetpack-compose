package com.example.learningfirstapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.learningfirstapplication.state_management.screens.StatefulTaskScreen
import com.example.learningfirstapplication.ui.theme.LearningFirstApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningFirstApplicationTheme {
//                HomePage()
//                    NewsList()
//                StateManagement();
//                ToggleExample();
//                StateHosting();
                StatefulTaskScreen()
            }
        }
    }
}

