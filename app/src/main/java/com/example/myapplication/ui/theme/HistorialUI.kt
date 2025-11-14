package com.example.myapplication.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.screens.Accion

@Composable
fun HistorialUI(
    listaAcciones: List<Accion>,
    lucesEncendidas: Boolean,
    portonAbierto: Boolean,
    onPickStart: () -> Unit,
    onPickEnd: () -> Unit,
    startLabel: String,
    endLabel: String
) {
    val moradoOscuro = Color(0xFF7E57C2)
    val fondoSuave = Color(0xFFF8F6FD)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoSuave)
            .padding(16.dp)
    ) {
        // ---------- ESTADO GENERAL ----------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Luces",
                    tint = if (lucesEncendidas) moradoOscuro else Color.Gray,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Luces: ${if (lucesEncendidas) "Encendidas" else "Apagadas"}",
                    color = if (lucesEncendidas) moradoOscuro else Color.Gray,
                    fontWeight = FontWeight.Medium
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.MeetingRoom,
                    contentDescription = "Portón",
                    tint = if (portonAbierto) moradoOscuro else Color.Gray,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Portón: ${if (portonAbierto) "Abierto" else "Cerrado"}",
                    color = if (portonAbierto) moradoOscuro else Color.Gray,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Titulo
        Text(
            text = "Historial de Acciones",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Color.Black
        )

        Spacer(Modifier.height(12.dp))

        // Filtros
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = onPickStart,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = moradoOscuro)
            ) {
                Icon(Icons.Default.CalendarToday, contentDescription = "Inicio", tint = moradoOscuro)
                Spacer(Modifier.width(8.dp))
                Text(startLabel)
            }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(
                onClick = onPickEnd,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = moradoOscuro)
            ) {
                Icon(Icons.Default.CalendarToday, contentDescription = "Fin", tint = moradoOscuro)
                Spacer(Modifier.width(8.dp))
                Text(endLabel)
            }
        }

        Spacer(Modifier.height(16.dp))

        // Lista de acciones
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(listaAcciones) { accion ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(3.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val icono = if (accion.accion.contains("Luz", true))
                                Icons.Default.Lightbulb else Icons.Default.MeetingRoom
                            Icon(
                                imageVector = icono,
                                contentDescription = "Acción",
                                tint = moradoOscuro,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                accion.accion,
                                fontWeight = FontWeight.Medium,
                                color = moradoOscuro
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            accion.fecha,
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}
