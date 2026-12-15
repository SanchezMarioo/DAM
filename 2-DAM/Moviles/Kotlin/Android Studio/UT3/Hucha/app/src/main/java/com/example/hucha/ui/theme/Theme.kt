package com.example.hucha.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaClaro = lightColorScheme(
    primary = VerdeHucha,
    onPrimary = Color.White,
    primaryContainer = VerdeClaro,
    onPrimaryContainer = VerdeOscuro,
    secondary = RosaHucha,
    background = FondoClaro,
    surface = FondoClaro,
    onBackground = VerdeOscuro,
    onSurface = VerdeOscuro
)

private val EsquemaOscuro = darkColorScheme(
    primary = VerdeNoche,
    onPrimary = FondoOscuro,
    primaryContainer = TarjetaOscura,
    onPrimaryContainer = VerdeClaro,
    background = FondoOscuro,
    surface = FondoOscuro,
    onBackground = VerdeClaro,
    onSurface = VerdeClaro
)

@Composable
fun HuchaVirtualTheme(contenido: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) EsquemaOscuro else EsquemaClaro,
        content = contenido
    )
}