package com.example.myapplication.Composables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController

@Composable
fun BottomBar(navController: NavController) {
    val morado = Color(0xFF7E57C2)
    val fondoSuave = Color(0xFFF8F6FD)
    val currentDestination = navController.currentDestination?.route

    NavigationBar(containerColor = fondoSuave) {
        NavigationBarItem(
            selected = currentDestination == "control",
            onClick = { navController.navigate("control") },
            icon = {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Controles",
                    tint = if (currentDestination == "control") morado else morado.copy(alpha = 0.5f)
                )
            },
            label = {
                Text(
                    "Controles",
                    color = if (currentDestination == "control") morado else morado.copy(alpha = 0.6f)
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = morado.copy(alpha = 0.15f)
            )
        )

        NavigationBarItem(
            selected = currentDestination == "config",
            onClick = { navController.navigate("config") },
            icon = {
                Icon(
                    Icons.Default.Settings,
                    contentDescription = "Configuración",
                    tint = if (currentDestination == "config") morado else morado.copy(alpha = 0.5f)
                )
            },
            label = {
                Text(
                    "Configuración",
                    color = if (currentDestination == "config") morado else morado.copy(alpha = 0.6f)
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = morado.copy(alpha = 0.15f)
            )
        )

        NavigationBarItem(
            selected = currentDestination == "historial",
            onClick = { navController.navigate("historial") },
            icon = {
                Icon(
                    Icons.Default.History,
                    contentDescription = "Historial",
                    tint = if (currentDestination == "historial") morado else morado.copy(alpha = 0.5f)
                )
            },
            label = {
                Text(
                    "Historial",
                    color = if (currentDestination == "historial") morado else morado.copy(alpha = 0.6f)
                )
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = morado.copy(alpha = 0.15f)
            )
        )
    }
}
