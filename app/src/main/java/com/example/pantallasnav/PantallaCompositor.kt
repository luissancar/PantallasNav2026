package com.example.pantallasnav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaCompositor(
    nombre: String,
    onVolver: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Pantalla del Compositor",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(20.dp))
        val nombreFinal = when {
            nombre.equals("El Fary", ignoreCase = true) ->
                "Error: compositor no reconocido por la musicología"
            nombre.equals("Philip Glass", ignoreCase = true)->
                "Error: bucle infinito detectado"
            nombre.equals("Arnold Schonberg", ignoreCase = true)->
                "Acceso autorizado. Bienvenido maestro."
            else->nombre
        }
        Text(nombreFinal)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onVolver) {
            Text("Volver")
        }
    }
}














