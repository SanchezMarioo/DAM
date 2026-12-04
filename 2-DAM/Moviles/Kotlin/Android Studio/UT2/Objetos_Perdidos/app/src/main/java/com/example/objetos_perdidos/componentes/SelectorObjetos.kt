package com.example.objetos_perdidos.componentes

import android.R.attr.entries
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.objetos_perdidos.viewModel.Filtro

@Composable
fun SelectorCategorias(filtroSeleccionado: Filtro, alCambiar: (Filtro) -> Unit) {
    val opcionesFiltro = Filtro.entries
    LazyRow(Modifier.padding(8.dp),horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        opcionesFiltro.forEach { it: Filtro ->
            item {
                FilterChip(
                    selected = filtroSeleccionado == it,
                    onClick = { alCambiar(it) },
                    label = { Text(it.name) },
                )
            }


        }
    }


}