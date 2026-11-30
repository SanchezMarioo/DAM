package com.example.laboratoriocarteles.ui
import androidx.compose.ui.res.painterResource
import com.example.laboratoriocarteles.R
import com.example.laboratoriocarteles.utils.ColorValue
import com.example.laboratoriocarteles.utils.PantallaValues
import java.time.LocalDate

data class CartelUIState(
    val nombreValor : String = "",
    val colorValue: ColorValue = ColorValue.NO_COLOR,
    val elegirFecha : Boolean = false,
    val fecha : LocalDate = LocalDate.now(),
    val imagen : Int = R.drawable.cartel_indigo,
    val pantalla : PantallaValues = PantallaValues.PANTALLA_PRINCIPAL
)
