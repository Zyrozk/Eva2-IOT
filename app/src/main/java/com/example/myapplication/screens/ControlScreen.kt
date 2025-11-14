package com.example.myapplication.screens

import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.myapplication.EstadoViewModel
import com.example.myapplication.data.IoTService
import com.example.myapplication.ui.theme.ControlUI
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ControlScreen(
    viewModel: EstadoViewModel,
    navController: NavController
) {
    val auth = FirebaseAuth.getInstance()
    val userId = auth.currentUser?.uid

    val usuariosRef = FirebaseDatabase.getInstance().getReference("usuarios")
    val historialRef = FirebaseDatabase.getInstance().getReference("historial")

    val moradoOscuro = Color(0xFF7E57C2)
    val moradoClaro = Color(0xFFB388FF)
    val fondoSuave = Color(0xFFF8F6FD)

    // Estados del ViewModel
    val lucesEncendidas by viewModel.lucesEncendidas.collectAsState()
    val portonAbierto by viewModel.portonAbierto.collectAsState()

    // Nombre del usuario desde Firebase
    val nombreUsuario by produceState(initialValue = "", key1 = userId) {
        if (userId == null) value = ""
        else {
            try {
                val snap = usuariosRef.child(userId).get().await()
                val nombre = snap.child("nombre").value?.toString().orEmpty()
                val apellido = snap.child("apellido").value?.toString().orEmpty()
                value = "$nombre $apellido".trim()
            } catch (_: Exception) {
                value = "Usuario"
            }
        }
    }

    // llamada a la ui (diseño)
    ControlUI(
        nombreUsuario = nombreUsuario,
        lucesEncendidas = lucesEncendidas,
        portonAbierto = portonAbierto,
        moradoOscuro = moradoOscuro,
        moradoClaro = moradoClaro,
        fondoSuave = fondoSuave,

        onSalir = {
            auth.signOut()
            navController.navigate("login") {
                popUpTo("principal") { inclusive = true }
            }
        },

        onIrUsuarioInfo = {
            navController.navigate("usuarioInfo")
        },

        onEncenderLuces = {
            viewModel.cambiarEstadoLuz(true)
            if (userId != null) IoTService.actualizarEstadoLuz(userId, true)
            guardarAccion(historialRef, userId, nombreUsuario, "Luces encendidas")
        },

        onApagarLuces = {
            viewModel.cambiarEstadoLuz(false)
            if (userId != null) IoTService.actualizarEstadoLuz(userId, false)
            guardarAccion(historialRef, userId, nombreUsuario, "Luces apagadas")
        },

        onAbrirPorton = {
            viewModel.cambiarEstadoPorton(true)
            if (userId != null) IoTService.actualizarEstadoPorton(userId, true)
            guardarAccion(historialRef, userId, nombreUsuario, "Portón abierto")
        },

        onCerrarPorton = {
            viewModel.cambiarEstadoPorton(false)
            if (userId != null) IoTService.actualizarEstadoPorton(userId, false)
            guardarAccion(historialRef, userId, nombreUsuario, "Portón cerrado")
        }
    )
}




// funcion para guardar acciones
fun guardarAccion(
    historialRoot: com.google.firebase.database.DatabaseReference,
    uid: String?,
    usuario: String,
    accion: String
) {
    val fecha = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())
    val data = mapOf(
        "uid" to (uid ?: ""),
        "usuario" to usuario,
        "accion" to accion,
        "fecha" to fecha
    )

    if (uid != null) historialRoot.child(uid).push().setValue(data)
    else historialRoot.push().setValue(data)
}
