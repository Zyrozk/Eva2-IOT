package com.example.myapplication.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ConfigUI(
    lucesEncendidas: Boolean,
    portonAbierto: Boolean
) {
    val moradoOscuro = Color(0xFF7E57C2)
    val fondoSuave = Color(0xFFF8F6FD)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoSuave)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(Modifier.height(24.dp))

        // ---------- ESTADO GENERAL ----------
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Estado luces",
                    tint = if (lucesEncendidas) moradoOscuro else Color.Gray,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Luces: ${if (lucesEncendidas) "Encendidas" else "Apagadas"}",
                    fontWeight = FontWeight.Medium,
                    color = if (lucesEncendidas) moradoOscuro else Color.Gray
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.MeetingRoom,
                    contentDescription = "Estado portón",
                    tint = if (portonAbierto) moradoOscuro else Color.Gray,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Portón: ${if (portonAbierto) "Abierto" else "Cerrado"}",
                    fontWeight = FontWeight.Medium,
                    color = if (portonAbierto) moradoOscuro else Color.Gray
                )
            }
        }

        Spacer(Modifier.height(80.dp))

        // ---------- CONTENIDO PRINCIPAL ----------
        Icon(
            imageVector = Icons.Default.Settings, // ✅ ahora usa la tuerquita
            contentDescription = "Configuración",
            tint = moradoOscuro,
            modifier = Modifier.size(64.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Configuración",
            color = moradoOscuro,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Spacer(Modifier.height(4.dp))
        Text(
            "Próximamente...",
            color = Color.Gray,
            fontSize = 14.sp
        )
    }
}
