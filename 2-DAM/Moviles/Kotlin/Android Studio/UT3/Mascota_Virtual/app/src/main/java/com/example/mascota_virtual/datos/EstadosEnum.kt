package com.example.mascota_virtual.datos

import androidx.annotation.DrawableRes
import com.example.mascota_virtual.R
    enum class EstadosEnum(val mensaje: String, @DrawableRes val imagen: Int) {
        Cansado("Necesito dormir", R.drawable.ic_cansado),
        Hambriento("Tengo hambre", R.drawable.ic_hambriento),
        Triste("Jugamos", R.drawable.ic_triste),
        Contento("Estoy contento", R.drawable.ic_contento),
        Tranquilo("Estoy tranquilo", R.drawable.ic_tranquilo)
    }