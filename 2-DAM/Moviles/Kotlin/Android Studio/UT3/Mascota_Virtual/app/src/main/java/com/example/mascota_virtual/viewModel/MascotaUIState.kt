package com.example.mascota_virtual.viewModel

import com.example.mascota_virtual.datos.EstadosEnum
import com.example.mascota_virtual.utils.ENERGIA_INCIAL
import com.example.mascota_virtual.utils.FELICIDAD_INCIAL
import com.example.mascota_virtual.utils.HAMBRE_INCIAL
import com.example.mascota_virtual.utils.OBJETIVO

data class MascotaUIState(
    val nombre : String = "Tobby",
    val hambre : Int = HAMBRE_INCIAL,
    val felicidad : Int = FELICIDAD_INCIAL,
    val energia : Int = ENERGIA_INCIAL,

    ){
    val progesoFelicidad : Float get() =
        (felicidad.toFloat() / OBJETIVO).coerceIn(0f,1f)
    val progesoHambre : Float get() =
        (hambre.toFloat() / OBJETIVO).coerceIn(0f, 1f)
    val progesoEnergia : Float get() =
        (energia.toFloat() / OBJETIVO).coerceIn(0f,1f)
    val estado : EstadosEnum
        get() = when {
            energia  < 20 -> EstadosEnum.Cansado
            hambre >= 80 -> EstadosEnum.Hambriento
            felicidad < 40 -> EstadosEnum.Triste
            felicidad >= 70 -> EstadosEnum.Contento
            else -> EstadosEnum.Tranquilo
        }

}
