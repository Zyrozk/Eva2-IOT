package com.example.myapplication.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.Composables.BottomBar
import com.example.myapplication.EstadoViewModel

@Composable
fun PrincipalScreen(parentNavController: androidx.navigation.NavController) {
    val navController = rememberNavController()
    val estadoViewModel: EstadoViewModel = viewModel()

    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "control",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("control") { ControlScreen(estadoViewModel, parentNavController) }
            composable("config") { ConfigScreen(estadoViewModel, parentNavController) }
            composable("historial") { HistorialScreen(estadoViewModel, parentNavController) }
        }
    }
}
