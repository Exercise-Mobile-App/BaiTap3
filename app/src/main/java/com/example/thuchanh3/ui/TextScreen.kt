package com.example.thuchanh3.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun TextScreen(navController: NavController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hello, this is the Text Screen!", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}
