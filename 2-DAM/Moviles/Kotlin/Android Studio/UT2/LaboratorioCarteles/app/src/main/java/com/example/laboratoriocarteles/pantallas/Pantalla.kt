package com.example.laboratoriocarteles.pantallas

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.laboratoriocarteles.utils.PantallaValues
import com.example.laboratoriocarteles.viewModel.CartelViewModel

@Composable
fun Pantallas(viewModel: CartelViewModel = viewModel()){
    when(viewModel.uiState.pantalla){
        PantallaValues.PANTALLA_PRINCIPAL -> PantallaPrincipal(viewModel)
        PantallaValues.PANTALLA_SECUNDARIA -> PantallaSecundaria(viewModel)
    }
}