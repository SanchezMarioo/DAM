package com.example.hucha.viewmodel


const val SALDO_INICIAL = 0
const val OBJETIVO_INICIAL = 100
const val INGRESOS_INICIALES = 0
const val CANTIDAD_RETIRADA = 5

val OBJETIVOS_DISPONIBLES = listOf(50, 100, 200)
val CANTIDADES_INGRESO = listOf(1, 5, 10)

data class HuchaUiState(
    val saldo: Int = SALDO_INICIAL,
    val objetivo: Int = OBJETIVO_INICIAL,
    val ingresos: Int = INGRESOS_INICIALES
) {
    val porcentaje: Long
        get() = saldo.toLong() * 100 / objetivo

    val progreso: Float
        get() = (saldo.toFloat() / objetivo).coerceIn(0f, 1f)

    val dineroRestante: Int
        get() = (objetivo - saldo).coerceAtLeast(0)

    val objetivoAlcanzado: Boolean
        get() = saldo >= objetivo

    val puedeRetirar: Boolean
        get() = saldo >= CANTIDAD_RETIRADA
}
