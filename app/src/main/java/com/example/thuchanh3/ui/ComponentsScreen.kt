package com.example.thuchanh3.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ComponentsScreen(navController: NavController) {
    var checked by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text("Checkbox is ${if (checked) "Checked" else "Unchecked"}")
        Spacer(Modifier.height(20.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}
