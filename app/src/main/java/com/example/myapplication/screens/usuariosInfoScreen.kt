package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

@Composable
fun UsuarioInfoScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val userId = auth.currentUser?.uid
    val database = FirebaseDatabase.getInstance().getReference("usuarios")

    // Estados para los datos del usuario
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }

    // Cargar los datos del usuario autenticado desde Firebase
    LaunchedEffect(userId) {
        if (userId != null) {
            database.child(userId).get().addOnSuccessListener { snapshot ->
                nombre = snapshot.child("nombre").value?.toString() ?: ""
                apellido = snapshot.child("apellido").value?.toString() ?: ""
                correo = snapshot.child("correo").value?.toString() ?: ""
                telefono = snapshot.child("telefono").value?.toString() ?: ""
            }.addOnFailureListener {
                nombre = "Error al cargar datos"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Información del Usuario", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        // Mostrar datos obtenidos de Firebase
        Text(text = "Nombre: $nombre $apellido")
        Text(text = "Correo: $correo")
        Text(text = "Teléfono: $telefono")


        Spacer(Modifier.height(24.dp))

        Button(onClick = { navController.navigate("principal") }) {
            Text(text = "Volver al menú principal")
        }
    }
}
