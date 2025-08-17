package com.example.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SecondScreen(modifier: Modifier, name: String, onNavigateBack: () -> Unit){
    Column(modifier = modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(text = "Second Screen")
        Spacer(modifier = modifier.height(16.dp))

        Text("Hello $name")
        Spacer(modifier = modifier.height(16.dp))
        Button(onClick = {onNavigateBack()}) {
            Text(text = "Go To Previous Page")
        }
    }
}
