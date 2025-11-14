package com.example.myapplication.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ControlUI(
    nombreUsuario: String,
    lucesEncendidas: Boolean,
    portonAbierto: Boolean,
    moradoOscuro: Color,
    moradoClaro: Color,
    fondoSuave: Color,

    onSalir: () -> Unit,
    onIrUsuarioInfo: () -> Unit,

    onEncenderLuces: () -> Unit,
    onApagarLuces: () -> Unit,

    onAbrirPorton: () -> Unit,
    onCerrarPorton: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoSuave)
            .padding(12.dp)
    ) {

        // HEADER/Encabezado
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Perfil",
                    tint = moradoOscuro,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable { onIrUsuarioInfo() }
                )
                Spacer(Modifier.width(8.dp))
                Column {
                    Text("Control del Hogar", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(
                        "Bienvenid@, ${if (nombreUsuario.isNotBlank()) nombreUsuario else "cargando…"}",
                        color = Color.Gray, fontSize = 14.sp
                    )
                }
            }

            Button(
                onClick = onSalir,
                colors = ButtonDefaults.buttonColors(containerColor = moradoOscuro),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Salir", color = Color.White)
            }
        }

        Spacer(Modifier.height(12.dp))

        // ESTADOS GENERALES
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    tint = if (lucesEncendidas) moradoOscuro else Color.Gray,
                    contentDescription = null
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Luces: ${if (lucesEncendidas) "Encendidas" else "Apagadas"}",
                    fontWeight = FontWeight.Medium
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.MeetingRoom,
                    tint = if (portonAbierto) moradoOscuro else Color.Gray,
                    contentDescription = null
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "Portón: ${if (portonAbierto) "Abierto" else "Cerrado"}",
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        // TARJETA LUCES
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("💡 Luces", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(
                    if (lucesEncendidas) "Encendidas" else "Apagadas",
                    color = if (lucesEncendidas) moradoOscuro else Color.Gray
                )

                Spacer(Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = onEncenderLuces,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = moradoOscuro)
                    ) { Text("Encender", color = Color.White) }

                    Button(
                        onClick = onApagarLuces,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = moradoClaro)
                    ) { Text("Apagar", color = Color.White) }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // TARJETA PORTÓN
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("🚪 Portón", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(
                    if (portonAbierto) "Abierto" else "Cerrado",
                    color = if (portonAbierto) moradoOscuro else Color.Gray
                )

                Spacer(Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = onAbrirPorton,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = moradoOscuro)
                    ) { Text("Abrir", color = Color.White) }

                    Button(
                        onClick = onCerrarPorton,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = moradoClaro)
                    ) { Text("Cerrar", color = Color.White) }
                }
            }
        }
    }
}
