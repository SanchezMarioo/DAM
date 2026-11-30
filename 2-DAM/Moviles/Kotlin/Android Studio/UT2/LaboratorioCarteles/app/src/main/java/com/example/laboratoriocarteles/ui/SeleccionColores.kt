package com.example.laboratoriocarteles.ui

import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.example.laboratoriocarteles.utils.ColorValue
import com.example.laboratoriocarteles.viewModel.CartelViewModel


@Composable
fun SelectorColores(viewModel: CartelViewModel){
    var selectedMagenta by remember { mutableStateOf(false) }
    var selectedTerracota by remember { mutableStateOf(false) }
    var selectedIndex by remember { mutableIntStateOf(0) }
    val options = listOf("Magenta", "Terracota")
    options.forEachIndexed { index, string ->
        FilterChip(
            selected = selectedIndex == index,
            onClick = { selectedIndex = index },
            label = { Text(options[index]) },
            shapes = FilterChipDefaults.shapes(),
        )
    }
    // de
}