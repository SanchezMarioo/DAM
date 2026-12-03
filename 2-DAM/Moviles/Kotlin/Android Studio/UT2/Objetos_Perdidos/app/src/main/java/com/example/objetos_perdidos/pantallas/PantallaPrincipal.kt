package com.example.objetos_perdidos.pantallas

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.objetos_perdidos.componentes.SelectorCategorias
import com.example.objetos_perdidos.componentes.TarjetaObjeto
import com.example.objetos_perdidos.viewModel.FiltroViewModel

@Composable
fun PantallaPrincipal(viewModel: FiltroViewModel = viewModel()) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        item {
            SelectorCategorias(viewModel.uiState.filtro, { viewModel.alCambiar(it) })
        }
        viewModel.uiState.listaObjetoFiltrados.forEach { objeto ->
            item {
                TarjetaObjeto(objeto)
            }
        }

    }
}