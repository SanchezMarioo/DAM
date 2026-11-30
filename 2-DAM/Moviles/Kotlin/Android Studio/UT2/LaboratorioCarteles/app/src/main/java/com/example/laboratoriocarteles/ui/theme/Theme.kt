package com.example.laboratoriocarteles.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val PaletaLaboratorio = lightColorScheme(
    primary = VerdeBosque,
    onPrimary = Blanco,
    secondaryContainer = VerdeMenta,
    onSecondaryContainer = VerdeOscuro,
    background = Marfil,
    surface = Marfil,
    onSurface = GrisCarbon
)

@Composable
fun TemaLaboratorio(contenido: @Composable () -> Unit) {
    MaterialTheme(colorScheme = PaletaLaboratorio, content = contenido)
}
