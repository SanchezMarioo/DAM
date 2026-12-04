package com.example.objetos_perdidos.viewModel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.objetos_perdidos.utils.Objeto
import com.example.objetos_perdidos.utils.listaObjetos

enum class Filtro(cadena: String) {
    TODOS("Todos"),
    TECNOLOGIA("Tecnologia"),
    ROPA("Ropa"),
    MATERIAL("Material Escolar"),
    DEPORTE("Deporte")
}

data class FiltroUIState(
    val filtro: Filtro = Filtro.TODOS,
    val listaObjetos: List<Objeto> = com.example.objetos_perdidos.utils.listaObjetos,
    val listaObjetoFiltrados: List<Objeto> = listaObjetos
)

class FiltroViewModel : ViewModel() {
    var uiState by mutableStateOf(FiltroUIState())
        private set


    fun alCambiar(estado: Filtro) {
        uiState = uiState.copy(filtro = estado)
        filtrar()
    }

    fun filtrar() {
        val objetosFiltrados =

            if (uiState.filtro != Filtro.TODOS) {
                uiState.listaObjetos.filter { it.categoria == uiState.filtro }
            } else {
                uiState.listaObjetos
            }
        uiState = uiState.copy(listaObjetoFiltrados = objetosFiltrados)
    }
}

