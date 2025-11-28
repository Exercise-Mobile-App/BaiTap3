package com.example.thuchanh3.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.thuchanh3.R

@Composable
fun ImageScreen(navController: NavController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Image(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription = null)
        Spacer(Modifier.height(20.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}
