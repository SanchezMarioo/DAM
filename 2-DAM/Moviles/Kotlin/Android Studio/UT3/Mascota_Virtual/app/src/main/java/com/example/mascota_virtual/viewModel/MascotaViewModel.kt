package com.example.mascota_virtual.viewModel

import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mascota_virtual.datos.MascotaDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MascotaViewModel(
    private val mascota: MascotaDataStore
) : ViewModel() {
    val uiState : StateFlow<MascotaUIState> =
        mascota.mascotaDatos.stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = MascotaUIState()
        )
    fun puedeDormir() : Boolean{
        if(uiState.value.energia > 100) return false
        viewModelScope.launch {
            mascota.dormir()
        }
        return true
    }
    fun puedeComer() : Boolean{
        if(uiState.value.hambre < 0) return false
        viewModelScope.launch {
            mascota.alimentar()
        }
        return true
    }
    fun puedeJugar() : Boolean{
        if(uiState.value.energia < 20) return false
        viewModelScope.launch {
            mascota.jugar()
        }
        return true
    }
    fun cambiarNombre(nombre : String = ""){
        viewModelScope.launch {
            mascota.cambiarNombre(nombre)
        }
    }


}