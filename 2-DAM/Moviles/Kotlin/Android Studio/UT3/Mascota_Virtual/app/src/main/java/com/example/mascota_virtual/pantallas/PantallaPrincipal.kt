package com.example.mascota_virtual.pantallas

import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.example.mascota_virtual.viewModel.MascotaViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key.Companion.Ro
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaPrincipal(
    viewModel: MascotaViewModel,
    onComer: () -> Boolean,
    onJugar: () -> Boolean,
    onDormir: () -> Boolean,
    onCambiarNombre : (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    Column(Modifier.fillMaxSize().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(uiState.nombre)
        Image(
            painter = painterResource(viewModel.uiState.collectAsState().value.estado.imagen),
            null
        )
        Text(uiState.estado.mensaje)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly){
            Text("Hambre")
            Text("${uiState.hambre}")
        }
        LinearProgressIndicator(
            progress =  {uiState.progesoHambre},
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly){
            Text("Energia")
            Text("${uiState.energia}")
        }
        LinearProgressIndicator(
            progress =  {uiState.progesoEnergia},
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly){
            Text("Felicidad")
            Text("${uiState.felicidad}")
        }
        LinearProgressIndicator(
            progress =  {uiState.progesoFelicidad},
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        )
        OutlinedButton(
            onClick = {onComer()},
            modifier = Modifier.fillMaxWidth(),
            enabled =  uiState.hambre > 0

        ) {
            Text("Alimentar",fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        OutlinedButton(
            onClick = { onJugar() },
            modifier = Modifier.fillMaxWidth(),
            enabled =  uiState.energia >= 20
        ) {
            Text("Jugar",fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        OutlinedButton(
            onClick = { onDormir() },
            modifier = Modifier.fillMaxWidth(),
            enabled = uiState.energia < 100
        ) {
            Text("Dormir",fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        TextField(value = uiState.nombre, onValueChange = onCambiarNombre)

    }


}