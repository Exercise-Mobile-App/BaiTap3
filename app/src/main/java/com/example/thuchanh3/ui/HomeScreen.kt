package com.example.thuchanh3.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { navController.navigate("text") }) { Text("Text Screen") }
        Spacer(Modifier.height(10.dp))
        Button(onClick = { navController.navigate("image") }) { Text("Image Screen") }
        Spacer(Modifier.height(10.dp))
        Button(onClick = { navController.navigate("input") }) { Text("Input Screen") }
        Spacer(Modifier.height(10.dp))
        Button(onClick = { navController.navigate("layout") }) { Text("Layout Screen") }
        Spacer(Modifier.height(10.dp))
        Button(onClick = { navController.navigate("components") }) { Text("Components Screen") }
    }
}
