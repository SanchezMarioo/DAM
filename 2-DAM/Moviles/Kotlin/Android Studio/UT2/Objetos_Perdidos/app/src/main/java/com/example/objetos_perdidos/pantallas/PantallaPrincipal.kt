package com.example.objetos_perdidos.pantallas

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.objetos_perdidos.componentes.AppTopBar
import com.example.objetos_perdidos.componentes.SelectorCategorias
import com.example.objetos_perdidos.componentes.TarjetaObjeto
import com.example.objetos_perdidos.viewModel.Filtro
import com.example.objetos_perdidos.viewModel.FiltroViewModel

@Composable
fun PantallaPrincipal(viewModel: FiltroViewModel = viewModel()) {
    Scaffold(topBar = { AppTopBar() }) { it ->
        LazyColumn(modifier = Modifier.padding(paddingValues = it)) {
            item {
                SelectorCategorias(viewModel.uiState.filtro, { viewModel.alCambiar(it) })
            }
            if (viewModel.uiState.listaObjetoFiltrados.isNotEmpty()) {
                viewModel.uiState.listaObjetoFiltrados.forEach { objeto ->
                    item {
                        TarjetaObjeto(objeto)
                    }
                }
            } else {
                item {
                    Text("No hay objetos disponibles")
                    Button({ viewModel.alCambiar(estado = Filtro.TODOS) }) {
                        Text("Volver a la pantalla incial")
                    }
                }
            }

        }


    }
}