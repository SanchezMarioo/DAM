package com.example.contadormvvm.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.contadormvvm.utils.MAXIMO
import com.example.contadormvvm.utils.MINIMO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ContadorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ContadorUIState())
    val uiState : StateFlow<ContadorUIState> = _uiState.asStateFlow()
    fun incrementar(){
        _uiState.update {
            if(it.contador < MAXIMO){
                it.copy(
                    contador = it.contador + 1,
                    movimientos = it.movimientos + 1
                )
            } else{
                it
            }
        }

    }
    fun decrememtar(){
        // La lamba siempre devuelve un valor de tipo Unit
        _uiState.update {
            if(it.contador > MINIMO){
                it.copy(
                    contador = it.contador - 1,
                    movimientos = it.movimientos + 1
                )
            } else{
                it
            }
        }
    }
    fun reinciar(){
        _uiState.value = ContadorUIState() // Reinciamos a los valores inciales
    }
}