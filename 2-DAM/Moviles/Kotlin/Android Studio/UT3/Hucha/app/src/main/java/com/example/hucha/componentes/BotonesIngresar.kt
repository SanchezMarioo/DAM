package com.example.hucha.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hucha.utils.ingresos

@Composable
fun BotonesIngresar(alIngresar : (Double) -> Unit){
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(vertical = 2.dp)
    ) {
        ingresos.forEach { dinero ->
            Button(
                onClick = { alIngresar(dinero) }
            ) {
                Text("+$dinero€", fontSize = 14.sp)
            }
        }
    }
}