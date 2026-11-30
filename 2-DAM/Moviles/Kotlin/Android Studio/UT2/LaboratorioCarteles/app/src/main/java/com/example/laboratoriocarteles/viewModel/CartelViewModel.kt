package com.example.laboratoriocarteles.viewModel

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.laboratoriocarteles.ui.CartelUIState
import com.example.laboratoriocarteles.utils.ColorValue
import com.example.laboratoriocarteles.utils.PantallaValues
import java.time.LocalDate
import kotlin.jvm.java

class CartelViewModel : ViewModel() {
    var uiState by mutableStateOf(CartelUIState())
    fun cambiarNombre(nombre: String) {
        uiState = uiState.copy(nombreValor = nombre)
    }

    fun cambiarColor(color: ColorValue) {
        uiState = uiState.copy(colorValue = color)
    }

    fun cambiarEstadoFecha(esVisible: Boolean) {
        uiState = uiState.copy(elegirFecha = esVisible)
    }

    fun cambiarFecha(fecha: LocalDate) {
        uiState = uiState.copy(fecha = fecha)
    }

    fun cambiarImagen(valor: Int) {
        uiState = uiState.copy(imagen = valor)
    }
    fun cambiarPantalla(pantallaValues: PantallaValues){
        uiState = uiState.copy(pantalla = pantallaValues)
    }


}