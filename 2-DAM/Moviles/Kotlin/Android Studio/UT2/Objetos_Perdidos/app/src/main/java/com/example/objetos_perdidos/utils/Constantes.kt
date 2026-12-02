package com.example.objetos_perdidos.utils

import com.example.objetos_perdidos.viewModel.Filtro

val listaObjetos: List<Objeto> = mutableListOf(
    Objeto(
        "Auriculares inalambricos",
        Filtro.TECNOLOGIA,
        "Biblioteca",
        "Estuche blanco con una pegatina de\n" +
                "un gato en la tapa"
    ),
    Objeto(
        "Sudadera azul",
        Filtro.ROPA,
        "Gimnasio",
        " Lleva las iniciales L. M. escritas en\n" +
                "la etiqueta interior."
    ),
    Objeto(
        "Cuarderno de dibujo",
        Filtro.MATERIAL,
        "Aula de Plastica",
        "Tiene la portada negra y un dragón\n" +
                "dibujado en la primera página"
    ),
    Objeto(
        "Memoria USB",
        Filtro.TECNOLOGIA,
        "Aula de Informatica",
        "Carcasa roja con una cinta negra\n" +
                "para el llavero."
    ),
    Objeto(
        "Estuche verde",
        Filtro.MATERIAL,
        "Laboratorio",
        "Contiene un bolígrafo de cuatro\n" +
                "colores y una regla pequeña"
    ),
    Objeto("Bufanda de cuadros",
        Filtro.ROPA,
        "Salon de actos",
        "Es gris y granate, con flecos en los\n" +
                "extremos")



)