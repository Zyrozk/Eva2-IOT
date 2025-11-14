package com.example.myapplication.screens

import androidx.compose.runtime.*
import androidx.navigation.NavController
import com.example.myapplication.ui.theme.LoginUI
import com.example.myapplication.utils.validarCorreo
import com.example.myapplication.utils.validarPassword
import com.google.firebase.auth.FirebaseAuth

@Composable
fun LoginScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    // llamada a la ui (diseño)
    LoginUI(
        email = email,
        password = password,
        passwordVisible = passwordVisible,
        errorMessage = errorMessage,

        onEmailChange = { email = it },
        onPasswordChange = { password = it },
        onTogglePassword = { passwordVisible = !passwordVisible },

        onLoginClick = {
            when {
                !validarCorreo(email) -> errorMessage = "Correo inválido"
                !validarPassword(password) -> errorMessage = "Contraseña inválida"
                else -> {
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                navController.navigate("principal") {
                                    popUpTo("login") { inclusive = true }
                                }
                            } else {
                                errorMessage = task.exception?.message ?: "Error desconocido"
                            }
                        }
                }
            }
        },

        onIrRegistro = { navController.navigate("registro") }
    )
}
