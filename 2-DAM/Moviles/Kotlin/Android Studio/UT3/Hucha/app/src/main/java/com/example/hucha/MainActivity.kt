package com.example.hucha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.hucha.datos.HuchaDataStore
import com.example.hucha.pantallas.PantallaPrincipal
import com.example.hucha.ui.theme.HuchaVirtualTheme
import com.example.hucha.utils.CANTIDADES_OBJETIVO
import com.example.hucha.viewmodel.AhorroViewModel
import com.example.hucha.viewmodel.CANTIDAD_RETIRADA

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val almacen = HuchaDataStore(applicationContext)

            HuchaVirtualTheme {
                val vm : AhorroViewModel = viewModel(
                    factory = viewModelFactory {
                        initializer<AhorroViewModel> {
                            AhorroViewModel(almacen)
                        }
                    }
                )
                val estado by vm.uiState.collectAsStateWithLifecycle()
                PantallaPrincipal(estado, vm::ingresarDinero, { vm.cambiarObjetivoAhorro(
                    it
                ) }, {vm.retirarDinero(
                    CANTIDAD_RETIRADA
                )}, vm::limpiarHucha)
            }
        }
    }
}

