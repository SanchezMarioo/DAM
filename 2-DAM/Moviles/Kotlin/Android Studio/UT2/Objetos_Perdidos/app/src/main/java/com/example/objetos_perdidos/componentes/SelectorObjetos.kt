package com.example.objetos_perdidos.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.objetos_perdidos.viewModel.Filtro

@Composable
fun SelectorCategorias(filtroSeleccionado: Filtro, alCambiar :  (Filtro) -> Unit) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    val opcionesFiltro = Filtro.entries
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        opcionesFiltro.forEach { filtro ->
            item {
                FilterChip(
                    selected = filtroSeleccionado == filtro,
                    onClick = {alCambiar(filtro) },
                    label = { Text(filtro.name) },
                )
            }


        }
    }


}