package com.example.laboratoriocarteles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.laboratoriocarteles.pantallas.PantallaPrincipal
import com.example.laboratoriocarteles.pantallas.Pantallas
import com.example.laboratoriocarteles.ui.theme.TemaLaboratorio

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TemaLaboratorio {
                Pantallas()
            }
        }
    }
}