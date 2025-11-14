package com.example.myapplication.utils

import java.util.regex.Pattern

fun validarNombre(texto: String): Boolean {
    val patron = Pattern.compile("^[A-Za-zÁÉÍÓÚáéíóúñÑ]{3,10}$")
    return patron.matcher(texto).matches()
}

fun validarCorreo(email: String): Boolean {
    val patron = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")
    return patron.matcher(email).matches()
}

fun validarTelefono(telefono: String): Boolean {
    val patron = Pattern.compile("^9\\d{8}$")
    return patron.matcher(telefono).matches()
}

fun validarPassword(password: String): Boolean {
    val patron = Pattern.compile("^(?=.*[A-Z])(?=.*\\d)(?=.*[@\$!%*?&])[A-Za-z\\d@\$!%*?&]{8,}$")
    return patron.matcher(password).matches()
}
