package com.example.learningfirstapplication

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun NewsList(){ // Alternative to recycler view
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(count = 40){ item ->
//            Ui design to repeat
            Text("Item No. $item", modifier = Modifier.padding(horizontal = 0.dp, vertical = 10.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsListPreview(){
    NewsList()
}