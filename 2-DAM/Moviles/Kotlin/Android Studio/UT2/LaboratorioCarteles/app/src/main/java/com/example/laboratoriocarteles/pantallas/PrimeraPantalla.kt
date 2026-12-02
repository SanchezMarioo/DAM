package com.example.laboratoriocarteles.pantallas

import android.content.Context
import android.util.Log
import android.widget.RadioGroup
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.util.copy
import com.example.laboratoriocarteles.R
import com.example.laboratoriocarteles.ui.AppTopBar
import com.example.laboratoriocarteles.ui.CartelPrincipal
import com.example.laboratoriocarteles.ui.SelectorColores
import com.example.laboratoriocarteles.utils.ColorValue
import com.example.laboratoriocarteles.utils.PantallaValues
import com.example.laboratoriocarteles.viewModel.CartelViewModel
import es.aula.carteles.ui.componentes.SelectorFecha
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal(viewModel: CartelViewModel) {
    when (viewModel.uiState.colorValue) {
        ColorValue.INDIGO -> viewModel.cambiarImagen(R.drawable.cartel_indigo)
        ColorValue.TERRACOTA -> viewModel.cambiarImagen(R.drawable.cartel_terracota)
        ColorValue.NO_COLOR -> R.drawable.cartel_indigo
    }
    Scaffold(topBar = { AppTopBar() }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            OutlinedTextField(
                value = viewModel.uiState.nombreValor,
                onValueChange = {
                    viewModel.cambiarNombre(nombre = it)

                },
                label = { Text("Introduce el nombre") },
                modifier = Modifier.padding(vertical = 4.dp)
            )
            Text("Color de fondo")
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SelectorColores(viewModel)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("Incluir fecha")
                Checkbox(
                    checked =
                        viewModel.uiState.elegirFecha,
                    onCheckedChange = {
                        viewModel.cambiarEstadoFecha(esVisible = it)
                    }
                )

            }
            if (viewModel.uiState.elegirFecha) {
                SelectorFecha(
                    fecha = viewModel.uiState.fecha,
                    alElegir = {
                        viewModel.cambiarFecha(fecha = it)
                    }
                )
            }
            CartelPrincipal(viewModel)
            Spacer(modifier = Modifier.height(6.dp))

            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                viewModel.cambiarPantalla(PantallaValues.PANTALLA_SECUNDARIA)
            }) {
                Text("Publicar Cartel ")
            }
        }
    }

}