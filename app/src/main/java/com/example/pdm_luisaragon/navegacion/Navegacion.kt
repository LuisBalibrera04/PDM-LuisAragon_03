package com.example.pdm_luisaragon.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pdm_luisaragon.pantallas.App
import com.example.pdm_luisaragon.pantallas.Home
import com.example.pdm_luisaragon.pantallas.Sensor
import kotlinx.serialization.Serializable

@Serializable
object NavHome

@Serializable
object NavListado

@Serializable
object NavSensores

@Composable
fun Nav() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = NavHome) {
        composable<NavHome> {
            Home(navController)
        }
        composable<NavListado> {
            App(navController)
        }
        composable<NavSensores> {
            Sensor(navController)
        }
    }
}