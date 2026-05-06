package com.example.pdm_luisaragon.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.pdm_luisaragon.navegacion.NavListado
import com.example.pdm_luisaragon.navegacion.NavSensores
import com.example.pdm_luisaragon.ui.theme.PDMLuisAragonTheme

@Composable
fun Home(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Menú Principal",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {navController.navigate(NavListado)},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Ver la lista de nombres")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {navController.navigate(NavSensores)},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Ver información de sensores")
        }
    }
}

