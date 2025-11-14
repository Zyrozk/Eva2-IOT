package com.example.myapplication.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavController
import com.example.myapplication.EstadoViewModel
import com.example.myapplication.ui.theme.ConfigUI

@Composable
fun ConfigScreen(
    viewModel: EstadoViewModel,
    navController: NavController
) {
    val lucesEncendidas = viewModel.lucesEncendidas.collectAsState()
    val portonAbierto = viewModel.portonAbierto.collectAsState()

    // llamada a la ui (diseño)
    ConfigUI(
        lucesEncendidas = lucesEncendidas.value,
        portonAbierto = portonAbierto.value
    )
}
