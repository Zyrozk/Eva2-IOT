package com.example.myapplication.NavController

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.EstadoViewModel
import com.example.myapplication.screens.RegistroScreen
import com.example.myapplication.screens.PrincipalScreen
import com.example.myapplication.screens.UsuarioInfoScreen
import com.example.myapplication.screens.ControlScreen
import com.example.myapplication.screens.LoginScreen



@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun AppNavHost(navController: NavHostController) {
    val estadoViewModel = EstadoViewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") { LoginScreen(navController) }
        composable("registro") { RegistroScreen(navController) }
        composable("principal") { PrincipalScreen(navController) }
        composable("usuarioInfo") { UsuarioInfoScreen(navController) }
        composable("control") { ControlScreen(estadoViewModel, navController) }
    }
}
