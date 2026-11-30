package com.example.laboratoriocarteles.ui

import com.example.laboratoriocarteles.utils.ColorValue

data class CartelUIState(
    val nombreValor : String = "",
    val colorValue: ColorValue = ColorValue.INDIGO,
    val elegirFecha : Boolean = false,
    val fecha : String = ""

)
