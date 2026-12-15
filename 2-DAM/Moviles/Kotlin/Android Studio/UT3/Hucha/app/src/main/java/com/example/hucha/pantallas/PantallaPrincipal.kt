package com.example.hucha.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hucha.componentes.BotonesIngresar
import com.example.hucha.componentes.CerditoCard
import com.example.hucha.componentes.ChipSelector
import com.example.hucha.ui.theme.VerdeOscuro
import com.example.hucha.utils.objetivo
import com.example.hucha.utils.RETIRADA
import com.example.hucha.viewmodel.AhorroViewModel


@Composable
fun PantallaPrincipal(
    viewModel: AhorroViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()
    Column(
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderApp(estado.ingresos)
        CerditoCard(estado.objetivoAhorro, estado.dineroAhorrado, estado.porcentaje)
        Text("Selecciona tu objetivo de ahorro", fontSize = 14.sp)
        ChipSelector(
            objetivo = estado.objetivoAhorro,
            listaObjetivo = objetivo,
            alCambiar = { viewModel.cambiarObjetivoAhorro(it) }
        )
        Text("Ingresar dinero: ", fontSize = 14.sp)
        BotonesIngresar(alIngresar = { viewModel.ingresarDinero(it) })
        OutlinedButton(
            onClick = { viewModel.retirarDinero(RETIRADA) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(width = 1.dp, color = Color.Black),
            enabled = estado.dineroAhorrado >= RETIRADA
        ) {
            Text("Retirar $RETIRADA€", color = VerdeOscuro, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        OutlinedButton(
            onClick = { viewModel.limpiarHucha() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Vaciar Hucha", color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}

@Composable
private fun HeaderApp(ingresos : Int) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(bottom = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Mi hucha", fontSize = 20.sp, color = VerdeOscuro, fontWeight = FontWeight.Bold)
        Text("Ingresos: $ingresos ", color = VerdeOscuro, fontSize = 14.sp)
    }
}