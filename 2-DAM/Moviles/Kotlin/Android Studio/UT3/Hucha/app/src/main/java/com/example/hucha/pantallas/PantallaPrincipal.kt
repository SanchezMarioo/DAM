package com.example.hucha.pantallas

import android.util.Log.i
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hucha.componentes.BotonesIngresar
import com.example.hucha.componentes.CerditoCard
import com.example.hucha.componentes.ChipSelector
import com.example.hucha.ui.theme.VerdeOscuro
import com.example.hucha.utils.CANTIDADES_OBJETIVO
import com.example.hucha.utils.RETIRADA
import com.example.hucha.viewmodel.HuchaUiState


@Composable
fun PantallaPrincipal(
    viewModel: HuchaUiState,
    onIngresarDinero: (Int) -> Unit,
    onCambiarObjetivo: (Int) -> Unit,
    onRetirarDinero: () -> Unit,
    onLimpiarHucha: () -> Unit
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderApp(viewModel.ingresos)
        CerditoCard(viewModel.objetivo, viewModel.dineroRestante, viewModel.progreso)
        Text("Selecciona tu objetivo de ahorro", fontSize = 14.sp)
        ChipSelector(
            objetivo = viewModel.objetivo,
            listaObjetivo = CANTIDADES_OBJETIVO,
            alCambiar = { onCambiarObjetivo(it) }
        )
        Text("Ingresar dinero: ", fontSize = 14.sp)
        BotonesIngresar(alIngresar = { onIngresarDinero(it.toInt()) })
        OutlinedButton(
            onClick = { onRetirarDinero() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(width = 1.dp, color = Color.Black),
            enabled = viewModel.dineroRestante >= RETIRADA
        ) {
            Text("Retirar $RETIRADA€", color = VerdeOscuro, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        OutlinedButton(
            onClick = { onLimpiarHucha },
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