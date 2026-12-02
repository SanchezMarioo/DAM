package com.example.objetos_perdidos.utils

import com.example.objetos_perdidos.viewModel.Filtro

data class Objeto(
    val nombre : String = "",
    val categoria : Filtro = Filtro.TODOS,
    val lugarHallazgo : String = "",
    val descripcion : String = ""
)
