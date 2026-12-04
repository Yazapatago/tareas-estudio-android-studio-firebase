package com.example.tareasestudio.feature.task.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tareasestudio.feature.task.presentation.section.BienvenidaSection
import com.example.tareasestudio.feature.task.presentation.theme.FondoApp

@Composable
fun InicioScreen(
    onVerTareas: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(FondoApp)
            .padding(24.dp)
    ) {
        BienvenidaSection(
            onVerTareas = onVerTareas
        )
    }
}

@Preview(showBackground = true)
@Composable
fun InicioScreenPreview() {
    InicioScreen(onVerTareas = {})
}
