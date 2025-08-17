package com.example.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigation.ui.theme.NavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "firstScreen", modifier = modifier){
        composable(route = "firstScreen"){
            FirstScreen(modifier = Modifier, onNavigateNext = { name ->
                navController.navigate("secondScreen/$name")
            })
        }
        composable(route = "secondScreen/{name}"){
            val name = it.arguments?.getString("name") ?: "Guest"
            SecondScreen(modifier = Modifier, name = name, onNavigateBack = {
                navController.navigateUp()
            })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyAppPreview(){
    MyApp(modifier = Modifier)
}