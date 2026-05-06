package com.example.pdm_luisaragon.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun App(navController: NavHostController) {
    val usuario = remember { mutableStateOf("") }
    val listaUsuarios = remember { mutableStateListOf<String>() }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(
            onClick = { navController.popBackStack() }
        ){
            Text(text = "Volver")
        }
        TextField(
            value = usuario.value,
            onValueChange = { usuario.value = it },
            label = { Text("Escribe tu nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            onClick = {
                if (usuario.value.isNotBlank()) {
                    listaUsuarios.add(usuario.value)
                    usuario.value = ""
                }
            }
        ) {
            Text(text = "Guardar")
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Listado de nombres y posición",
                modifier = Modifier.width(200.dp)
            )
            Button(
                onClick = {
                    listaUsuarios.clear()
                    usuario.value = ""
                },
            ) {
                Text(text = "Limpiar")
            }
        }
        LazyColumn {
            itemsIndexed(listaUsuarios) { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = item)
                    Text(text = (index + 1).toString())
                }
            }
        }
    }
}


