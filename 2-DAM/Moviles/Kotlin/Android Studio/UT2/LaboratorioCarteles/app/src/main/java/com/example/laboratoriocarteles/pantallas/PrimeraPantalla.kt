package com.example.laboratoriocarteles.pantallas

import android.widget.RadioGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.util.copy
import com.example.laboratoriocarteles.ui.AppTopBar
import com.example.laboratoriocarteles.ui.SelectorColores
import com.example.laboratoriocarteles.utils.ColorValue
import com.example.laboratoriocarteles.viewModel.CartelViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal(viewModel: CartelViewModel = viewModel()) {
    Scaffold(topBar = { AppTopBar() }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = viewModel.uiState.nombreValor, onValueChange = {
                    viewModel.cambiarNombre(nombre = it)
                }, label = { Text("Introduce el nombre") }, modifier = Modifier.padding(12.dp)
            )
            Text("Color de fondo")
            Row() {
                SelectorColores(viewModel)
            }

        }


    }

}