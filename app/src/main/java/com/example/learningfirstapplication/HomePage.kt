package com.example.learningfirstapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learningfirstapplication.ui.theme.LearningFirstApplicationTheme

@Composable
fun HomePage(){
    var count = remember { mutableIntStateOf(0) };
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceAround) {
        Text(text = "HomePage", fontSize = 36.sp)
        Image(painter = painterResource(
            R.drawable.sample_image),
            contentDescription = "Sample Image",
            Modifier
                .height(500.dp)
                .width(500.dp)
        )
        Text("${count.value}", fontSize = 36.sp)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(
                onClick = {
                    count.value = count.intValue + 1;
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Green
                )
            ) {
                Text("Increment", fontSize = 24.sp)
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    count.value = 0;
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {
                Text("Reset", fontSize = 24.sp)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomePagePreview() {
    LearningFirstApplicationTheme() {
        HomePage()
    }
}