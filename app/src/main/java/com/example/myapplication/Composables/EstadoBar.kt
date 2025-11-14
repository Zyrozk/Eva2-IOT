package com.example.myapplication.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.EstadoViewModel

@Composable
fun EstadoBar(viewModel: EstadoViewModel) {
    val lucesEncendidas by viewModel.lucesEncendidas.collectAsState()
    val portonAbierto by viewModel.portonAbierto.collectAsState()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "Luces: ${if (lucesEncendidas) "Encendidas" else "Apagadas"}",
            color = if (lucesEncendidas) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
        Text(
            "Portón: ${if (portonAbierto) "Abierto" else "Cerrado"}",
            color = if (portonAbierto) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    }
}
