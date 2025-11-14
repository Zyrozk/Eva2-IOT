package com.example.myapplication

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class EstadoViewModel : ViewModel() {
    private val _lucesEncendidas = MutableStateFlow(false)
    val lucesEncendidas = _lucesEncendidas.asStateFlow()

    private val _portonAbierto = MutableStateFlow(false)
    val portonAbierto = _portonAbierto.asStateFlow()

    fun cambiarEstadoLuz(encendida: Boolean) {
        _lucesEncendidas.value = encendida
    }

    fun cambiarEstadoPorton(abierto: Boolean) {
        _portonAbierto.value = abierto
    }
}
