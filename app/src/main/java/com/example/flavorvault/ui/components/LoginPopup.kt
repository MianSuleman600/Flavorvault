package com.example.flavorvault.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun LoginPopup(
    navController: NavController,
    onDismiss: () -> Unit
) {
    // This is the functional component
    Button(onClick = {
        onDismiss()
        navController.navigate("auth")
    }) {
        Text("Login / Signup")
    }
}