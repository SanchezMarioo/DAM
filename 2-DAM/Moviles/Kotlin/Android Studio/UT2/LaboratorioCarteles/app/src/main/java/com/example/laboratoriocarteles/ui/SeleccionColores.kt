package com.example.laboratoriocarteles.ui

import android.util.Log
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.laboratoriocarteles.utils.ColorValue
import com.example.laboratoriocarteles.viewModel.CartelViewModel


@Composable
fun SelectorColores(viewModel: CartelViewModel) {
    var selectedIndigo by remember { mutableStateOf(false) }
    var selectedTerracota by remember { mutableStateOf(false) }
    var selectedIndex by remember { mutableIntStateOf(0) }
    val options = listOf("Indigo", "Terracota")
    options.forEachIndexed { index, string ->
        FilterChip(
            selected = selectedIndex == index,
            onClick = { selectedIndex = index },
            label = { Text(options[index]) },
            shapes = FilterChipDefaults.shapes(),
        )
    }
    when (selectedIndex) {
        0 -> viewModel.cambiarColor(ColorValue.INDIGO)
        1 -> viewModel.cambiarColor(ColorValue.TERRACOTA)
        else -> viewModel.cambiarColor(ColorValue.NO_COLOR)

    }
}