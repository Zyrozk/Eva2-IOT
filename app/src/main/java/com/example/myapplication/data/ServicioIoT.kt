package com.example.myapplication.data

import com.google.firebase.database.FirebaseDatabase

object IoTService {

    private val db = FirebaseDatabase.getInstance().reference

    // Actualiza el estado de las luces
    fun actualizarEstadoLuz(userId: String, encendidas: Boolean) {
        db.child("iot")
            .child(userId)
            .child("luces")
            .setValue(encendidas)

        // Guarda el último comando enviado
        val comando = if (encendidas) "LUZ_ON" else "LUZ_OFF"
        db.child("iot")
            .child(userId)
            .child("ultimoComando")
            .setValue(comando)
    }

    // Actualiza el estado del portón
    fun actualizarEstadoPorton(userId: String, abierto: Boolean) {
        db.child("iot")
            .child(userId)
            .child("porton")
            .setValue(abierto)

        val comando = if (abierto) "PORTON_ABRIR" else "PORTON_CERRAR"
        db.child("iot")
            .child(userId)
            .child("ultimoComando")
            .setValue(comando)
    }
}