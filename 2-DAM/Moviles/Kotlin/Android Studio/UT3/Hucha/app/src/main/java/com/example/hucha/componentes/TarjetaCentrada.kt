package com.example.hucha.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hucha.R
import com.example.hucha.ui.theme.VerdeClaro
import com.example.hucha.ui.theme.VerdeOscuro

@Composable
fun CerditoCard(objetivo : Double, dineroAhorrado : Double, progreso : Float) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(VerdeClaro)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(R.drawable.hucha),
            contentDescription = "Hucha",
            modifier = Modifier.height(76.dp)
        )
        Text("Dinero ahorrado", color = VerdeOscuro, fontSize = 13.sp)
        Text("$dineroAhorrado€", color = VerdeOscuro, fontSize = 22.sp)
        Text("Objetivo $objetivo€", color = VerdeOscuro, fontSize = 13.sp)
        LinearProgressIndicator(progress = { progreso }, modifier = Modifier.fillMaxWidth())
        Text("${progreso * 100.toInt()}% conseguido", color = VerdeOscuro, fontSize = 13.sp)
        if(dineroAhorrado < objetivo) Text("Te faltan ${objetivo - dineroAhorrado}€ para conseguirlo", color = VerdeOscuro, fontSize = 13.sp)
        else Text("¡Enhorabuena! Has alcanzado el objetivo", fontSize = 13.sp)
    }
}