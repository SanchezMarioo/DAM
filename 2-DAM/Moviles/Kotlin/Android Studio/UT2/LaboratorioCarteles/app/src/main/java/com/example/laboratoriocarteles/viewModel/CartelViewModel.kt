package com.example.laboratoriocarteles.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.laboratoriocarteles.ui.CartelUIState
import com.example.laboratoriocarteles.utils.ColorValue

class CartelViewModel : ViewModel() {
    var uiState by mutableStateOf(CartelUIState())
    fun cambiarNombre(nombre : String){
        uiState = uiState.copy(nombreValor = nombre)
    }
    fun cambiarColor(color : ColorValue){
        uiState = uiState.copy(colorValue = color)
    }
}