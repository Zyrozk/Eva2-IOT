package com.example.myapplication.screens

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.Context
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.myapplication.EstadoViewModel
import com.example.myapplication.ui.theme.HistorialUI
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import java.text.SimpleDateFormat
import java.util.*

data class Accion(
    val usuario: String = "",
    val accion: String = "",
    val fecha: String = ""
)

@SuppressLint("UnrememberedMutableState")
@Composable
fun HistorialScreen(
    viewModel: EstadoViewModel,
    navController: NavController
) {
    val auth = FirebaseAuth.getInstance()
    val userId = auth.currentUser?.uid
    val database = FirebaseDatabase.getInstance().getReference("historial")

    var listaAcciones by remember { mutableStateOf<List<Accion>>(emptyList()) }
    var listaFiltrada by remember { mutableStateOf<List<Accion>>(emptyList()) }

    var startMillis by remember { mutableStateOf<Long?>(null) }
    var endMillis by remember { mutableStateOf<Long?>(null) }

    val parser = remember { SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()) }
    parser.isLenient = false

    val startLabel by derivedStateOf {
        startMillis?.let { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(it)) }
            ?: "Fecha inicio"
    }
    val endLabel by derivedStateOf {
        endMillis?.let { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(it)) }
            ?: "Fecha fin"
    }

    val context = LocalContext.current

    // Cargar el historial desde Firebase
    LaunchedEffect(Unit) {
        if (userId != null) {
            val userHistorialRef = database.child(userId)
            userHistorialRef.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val lista = mutableListOf<Accion>()
                    snapshot.children.forEach { child ->
                        child.getValue(Accion::class.java)?.let { lista.add(it) }
                    }
                    listaAcciones = lista.sortedByDescending {
                        runCatching { parser.parse(it.fecha)?.time ?: 0L }.getOrDefault(0L)
                    }
                    listaFiltrada = aplicarFiltro(listaAcciones, startMillis, endMillis, parser)
                }

                override fun onCancelled(error: DatabaseError) {}
            })
        }
    }

    // Filtro cuando cambian las fechas
    LaunchedEffect(startMillis, endMillis) {
        listaFiltrada = aplicarFiltro(listaAcciones, startMillis, endMillis, parser)
    }

    val lucesEncendidas by viewModel.lucesEncendidas.collectAsState()
    val portonAbierto by viewModel.portonAbierto.collectAsState()

    // llamada a la ui (diseño)
    HistorialUI(
        listaAcciones = listaFiltrada,
        lucesEncendidas = lucesEncendidas,
        portonAbierto = portonAbierto,
        onPickStart = {
            mostrarDatePicker(context, startMillis ?: System.currentTimeMillis()) { picked ->
                startMillis = picked.startOfDay()
            }
        },
        onPickEnd = {
            mostrarDatePicker(context, endMillis ?: System.currentTimeMillis()) { picked ->
                endMillis = picked.endOfDay()
            }
        },
        startLabel = startLabel,
        endLabel = endLabel
    )
}

// Calendario
private fun mostrarDatePicker(
    context: Context,
    initialMillis: Long,
    onPicked: (Long) -> Unit
) {
    val morado = android.graphics.Color.parseColor("#7E57C2")
    val cal = Calendar.getInstance().apply { timeInMillis = initialMillis }

    val dlg = DatePickerDialog(
        context,
        { _, y, m, d ->
            val picked = Calendar.getInstance().apply {
                set(Calendar.YEAR, y)
                set(Calendar.MONTH, m)
                set(Calendar.DAY_OF_MONTH, d)
            }.timeInMillis
            onPicked(picked)
        },
        cal.get(Calendar.YEAR),
        cal.get(Calendar.MONTH),
        cal.get(Calendar.DAY_OF_MONTH)
    )

    dlg.setOnShowListener {
        dlg.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(morado)
        dlg.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(morado)
    }

    dlg.show()
}

// Filtro por rango de fechas
private fun aplicarFiltro(
    src: List<Accion>,
    startMillis: Long?,
    endMillis: Long?,
    parser: SimpleDateFormat
): List<Accion> {
    if (startMillis == null && endMillis == null) return src
    return src.filter { acc ->
        val t = runCatching { parser.parse(acc.fecha)?.time ?: 0L }.getOrDefault(0L)
        val afterStart = startMillis?.let { t >= it } ?: true
        val beforeEnd = endMillis?.let { t <= it } ?: true
        afterStart && beforeEnd
    }
}

// Normaliza a inicio y fin del día
private fun Long.startOfDay(): Long = Calendar.getInstance().run {
    timeInMillis = this@startOfDay
    set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
    set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
    timeInMillis
}
private fun Long.endOfDay(): Long = Calendar.getInstance().run {
    timeInMillis = this@endOfDay
    set(Calendar.HOUR_OF_DAY, 23); set(Calendar.MINUTE, 59)
    set(Calendar.SECOND, 59); set(Calendar.MILLISECOND, 999)
    timeInMillis
}
