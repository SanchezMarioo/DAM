package com.example.hucha.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AhorroUIState(
    val dineroAhorrado: Double = 0.0,
    val objetivoAhorro: Double = 100.0,
    val porcentaje: Float = 0.00f,
    val ingresos: Int = 0
)


class AhorroViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AhorroUIState())
    val uiState: StateFlow<AhorroUIState> = _uiState.asStateFlow()

    fun ingresarDinero(dinero: Double) {
        val estado = _uiState.value

        _uiState.update { estadoActual ->
            estadoActual.copy(dineroAhorrado = estadoActual.dineroAhorrado + dinero)

        }
        añadirIngresos()
        actualizarBarraProgreso(calcularBarraAhorro())


    }

    fun cambiarObjetivoAhorro(objetivo: Double) {
        _uiState.update { estadoActual ->
            estadoActual.copy(objetivoAhorro = objetivo)
        }
        actualizarBarraProgreso(calcularBarraAhorro())

    }

    fun retirarDinero(dinero: Double) {
        _uiState.update { estadoActual ->
            estadoActual.copy(dineroAhorrado = estadoActual.dineroAhorrado - dinero)

        }
        actualizarBarraProgreso(calcularBarraAhorro())

    }

    fun limpiarHucha() {
        _uiState.update { estadoActual ->
            estadoActual.copy(dineroAhorrado = 0.0)
        }
        actualizarBarraProgreso(calcularBarraAhorro())

    }

    fun actualizarBarraProgreso(porcentaje: Float) {
        _uiState.update { estadoActual ->
            estadoActual.copy(porcentaje = porcentaje)
        }
    }

    fun añadirIngresos() {
        val estado = _uiState.value
        val movimientosActu = estado.ingresos + 1
        _uiState.update { estadoActual ->
            estadoActual.copy(ingresos = movimientosActu)
        }
        actualizarBarraProgreso(calcularBarraAhorro())
    }

    fun calcularBarraAhorro(): Float {
        val estado = _uiState.value
        return (estado.dineroAhorrado / estado.objetivoAhorro).toFloat()
    }

}