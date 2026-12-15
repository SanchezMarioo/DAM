package com.example.hucha.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun ChipSelector(objetivo: Double, listaObjetivo: Array<Double>, alCambiar: (Double) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listaObjetivo.forEach { it: Double ->
            FilterChip(
                selected = objetivo == it,
                onClick = { alCambiar(it) },
                label = { Text(it.toString()) }
            )
        }
    }

}