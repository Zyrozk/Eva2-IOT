package com.example.myapplication.screens

import androidx.compose.runtime.*
import androidx.navigation.NavController
import com.example.myapplication.ui.theme.RegistroUI
import com.example.myapplication.utils.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun RegistroScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val db = FirebaseDatabase.getInstance().getReference("usuarios")

    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    // llamada a la ui (diseño)
    RegistroUI(
        nombre = nombre,
        apellido = apellido,
        correo = correo,
        telefono = telefono,
        password = password,
        passwordVisible = passwordVisible,
        errorMessage = errorMessage,

        onNombreChange = { nombre = it },
        onApellidoChange = { apellido = it },
        onCorreoChange = { correo = it },
        onTelefonoChange = { telefono = it },
        onPasswordChange = { password = it },
        onTogglePassword = { passwordVisible = !passwordVisible },

        onRegistroClick = {
            when {
                !validarNombre(nombre) -> errorMessage = "Nombre inválido"
                !validarNombre(apellido) -> errorMessage = "Apellido inválido"
                !validarCorreo(correo) -> errorMessage = "Correo inválido"
                !validarTelefono(telefono) -> errorMessage = "Teléfono inválido"
                !validarPassword(password) -> errorMessage = "Contraseña inválida"

                else -> {
                    auth.createUserWithEmailAndPassword(correo, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val user = auth.currentUser
                                user?.let {
                                    val datos = mapOf(
                                        "nombre" to nombre,
                                        "apellido" to apellido,
                                        "correo" to correo,
                                        "telefono" to telefono
                                    )
                                    db.child(it.uid).setValue(datos)
                                }
                                navController.navigate("login")
                            } else {
                                errorMessage = task.exception?.message ?: "Error desconocido"
                            }
                        }
                }
            }
        },

        onIrLogin = { navController.navigate("login") }
    )
}
