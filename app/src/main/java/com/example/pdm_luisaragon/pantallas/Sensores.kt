package com.example.pdm_luisaragon.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.pdm_luisaragon.UseSensor.LightSensor

@Composable

fun Sensor(navController: NavHostController) {

    Column() {
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = { navController.popBackStack() }
        ){
            Text(text = "Volver")
        }
        Text(
            text = "Sensor de Luz",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        LightSensor()
    }
}