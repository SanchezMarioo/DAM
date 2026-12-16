package com.example.hucha.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hucha.datos.HuchaDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class AhorroViewModel(
    private val almacen : HuchaDataStore
) : ViewModel() {
    val uiState : StateFlow<HuchaUiState> =
        almacen.datos.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = HuchaUiState()
        )


    fun ingresarDinero(dinero: Int) {
        viewModelScope.launch {
            almacen.ingresar(dinero)
        }


    }

    fun cambiarObjetivoAhorro(objetivo: Double) {
        viewModelScope.launch {
            almacen.cambiarObjetivo(objetivo)
        }

    }

    fun retirarDinero(dinero: Double) {
       viewModelScope.launch {
           almacen.vaciarHucha()
       }

    }

    fun limpiarHucha() {
        viewModelScope.launch {
            almacen.vaciarHucha()
        }

    }
}