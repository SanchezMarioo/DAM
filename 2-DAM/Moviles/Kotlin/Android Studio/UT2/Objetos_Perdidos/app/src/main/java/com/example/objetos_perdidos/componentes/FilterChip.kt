package com.example.objetos_perdidos.componentes

import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.objetos_perdidos.viewModel.Filtro
import com.example.objetos_perdidos.viewModel.FiltroViewModel

@Composable
fun SelectorColores(viewModel: FiltroViewModel) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    val options = Filtro.entries.toTypedArray()
    val filtroActual = viewModel.uiState.estado
    options.forEach { filtro ->
        FilterChip(
            selected = filtroActual == filtro,
            onClick = { viewModel.alCambiar(viewModel.uiState.estado) },
            label = { Text(filtro.name) },
            shapes = FilterChipDefaults.shapes(),
        )
    }
}