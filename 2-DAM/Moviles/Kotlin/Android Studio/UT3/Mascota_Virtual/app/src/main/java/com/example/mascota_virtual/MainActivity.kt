package com.example.mascota_virtual

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mascota_virtual.datos.MascotaDataStore
import com.example.mascota_virtual.pantallas.PantallaPrincipal
import com.example.mascota_virtual.ui.theme.Mascota_VirtualTheme
import com.example.mascota_virtual.viewModel.MascotaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mascotas = MascotaDataStore(applicationContext)
            Mascota_VirtualTheme {

                    val vm : MascotaViewModel = viewModel(
                        factory = viewModelFactory {
                            initializer<MascotaViewModel> {
                                MascotaViewModel(mascotas)
                            }
                        }
                    )
                val estado by vm.uiState.collectAsStateWithLifecycle()
                PantallaPrincipal(vm, vm::puedeComer,vm::puedeJugar, vm::puedeDormir) { vm.cambiarNombre(it) }
            }
        }
    }
}

