package com.example.contadormvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.contadormvvm.componentes.Contador
import com.example.contadormvvm.ui.theme.ContadorMVVMTheme
import com.example.contadormvvm.viewModel.ContadorViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContadorMVVMTheme {
                PantallaContador()
            }
        }
    }
}

// Quiero que Android gestione el viewModel
@Composable
fun PantallaContador(viewModel: ContadorViewModel = viewModel()) {
    val estado by viewModel.uiState.collectAsState()
    Box(Modifier.fillMaxSize()){


        Contador(
            estado = estado,
            onIncrementar =
                viewModel::incrementar,
            onDecrementar =
                viewModel::decrememtar,
            onReinciar =
                viewModel::reinciar

        )
    }

}