package com.example.thuchanh3.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("text") { TextScreen(navController) }
        composable("image") { ImageScreen(navController) }
        composable("input") { InputScreen(navController) }
        composable("layout") { LayoutScreen(navController) }
        composable("components") { ComponentsScreen(navController) }
    }
}
