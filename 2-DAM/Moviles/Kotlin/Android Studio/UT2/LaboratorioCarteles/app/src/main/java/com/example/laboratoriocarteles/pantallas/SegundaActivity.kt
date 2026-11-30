package com.example.laboratoriocarteles.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.laboratoriocarteles.ui.AppTopBar
import com.example.laboratoriocarteles.utils.PantallaValues
import com.example.laboratoriocarteles.viewModel.CartelViewModel
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
fun PantallaSecundaria(viewModel: CartelViewModel) {
    Scaffold(topBar = { AppTopBar() }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(
                        width = 2.dp,
                        color = Color.Transparent,
                        shape = RoundedCornerShape(24.dp)
                    )
            ) {
                Image(
                    painter = painterResource(viewModel.uiState.imagen),
                    contentDescription = null
                )
                Column(Modifier.padding(24.dp)) {
                    Text(
                        text = "AGENDA DEL CENTRO",
                        color = Color.White
                    )
                    Text(
                        text = viewModel.uiState.nombreValor,
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    if (viewModel.uiState.elegirFecha) Text(
                        text = viewModel.uiState.fecha.format(
                            DateTimeFormatter.ofLocalizedDate(
                                FormatStyle.SHORT
                            )
                        ),
                        color = Color.White,
                        fontSize = 16.sp,

                        )

                }

            }
            Button({ viewModel.cambiarPantalla(PantallaValues.PANTALLA_PRINCIPAL) }
            ) {
                Text("Volver a editar")
            }
        }

    }
}
