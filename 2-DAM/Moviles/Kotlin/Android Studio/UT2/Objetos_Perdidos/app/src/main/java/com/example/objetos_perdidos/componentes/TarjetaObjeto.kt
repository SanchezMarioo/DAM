package com.example.objetos_perdidos.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.objetos_perdidos.utils.Objeto

@Composable
fun TarjetaObjeto(objeto: Objeto) {
    var expandido by remember { mutableStateOf(false) }
    Card(Modifier
        .padding(12.dp)
        .fillMaxSize()
        .clickable(onClick = {
            expandido = !expandido
        })) {
        Column(Modifier.padding(12.dp)) {
            Text(objeto.nombre.uppercase())
            Text(objeto.lugarHallazgo)
        }


    }
    Spacer(Modifier.padding(4.dp))
    if (expandido) {
        Column(
            Modifier
                .padding(6.dp)
                .background(Color.Gray, shape = RoundedCornerShape(12.dp))
                .fillMaxSize()
        ) {
            Column(Modifier.padding(12.dp)) {
                Text(objeto.descripcion)
                Text(objeto.categoria.name)
            }

        }
    }
}