package com.example.laboratoriocarteles.ui

import android.view.RoundedCorner
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.laboratoriocarteles.R
import com.example.laboratoriocarteles.utils.ColorValue
import com.example.laboratoriocarteles.viewModel.CartelViewModel
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
fun CartelPrincipal(viewModel: CartelViewModel) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(24.dp))
            .border(
                width = 2.dp,
                color = Color.Transparent,
                shape = RoundedCornerShape(24.dp)
            )
    ) {
        Image(
            painter = painterResource(viewModel.uiState.imagen),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Column(Modifier.padding(16.dp)) {
            Text(
                text = "AGENDA DEL CENTRO",
                color = Color.White
            )
            Text(
                text = viewModel.uiState.nombreValor,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            if (viewModel.uiState.elegirFecha) Text(
                text = viewModel.uiState.fecha.format(
                    DateTimeFormatter.ofLocalizedDate(
                        FormatStyle.SHORT
                    )
                ),
                color = Color.White,
                fontSize = 14.sp,

                )

        }

    }
}