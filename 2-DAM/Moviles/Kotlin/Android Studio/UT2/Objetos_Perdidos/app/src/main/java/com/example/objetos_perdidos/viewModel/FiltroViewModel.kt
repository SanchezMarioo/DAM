package com.example.objetos_perdidos.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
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
    val estado : Filtro = Filtro.TODOS,
    val listaObjetos: List<Objeto> = emptyList<Objeto>()
)
class FiltroViewModel : ViewModel() {
    var uiState by mutableStateOf(FiltroUIState())
        private set
    init {
        uiState = uiState.copy(listaObjetos = listaObjetos)
    }
    fun alCambiar(estado : Filtro){
        uiState = uiState.copy(estado = estado)
    }
}

