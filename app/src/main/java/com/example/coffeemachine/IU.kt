package com.example.coffeemachine

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coffeemachine.Datos

@Composable
fun IU(model: MyViewModel) {

    var texto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "MÁQUINA DE CAFÉ",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Monedero: ${model.saldo} €")

        OutlinedTextField(
            value = texto,
            onValueChange = { texto = it },
            label = { Text("Introducir dinero") },
            singleLine = true
        )

        Button(
            onClick = {
                model.ingresarDinero(texto.toDoubleOrNull() ?: 0.0)
                texto = ""
            }
        ) {
            Text("Ingresar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Selecciona tu café",
            style = MaterialTheme.typography.titleLarge
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(Datos.values().toList()) { cafe ->

                Button(
                    onClick = {
                        model.seleccionarCafe(cafe)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        "${cafe.nombre} - ${cafe.precio} € (${cafe.cantidad} disponibles)"
                    )
                }
            }
        }

        Text(text = "Café elegido: ${model.cafeSeleccionado.nombre}")

        Text(text = "Estado: ${model.currentState}")

        Text(text = "Cambio: ${model.cambio} €")

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                model.gestorEstados()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                when (model.currentState) {
                    CoffeeMaquinaState.Idle -> "Nueva compra"
                    CoffeeMaquinaState.SelectCoffee -> "Preparar café"
                    CoffeeMaquinaState.MakingCoffee -> "Servir café"
                    CoffeeMaquinaState.ServingCoffee -> "Finalizar"
                    CoffeeMaquinaState.Error -> "Volver a empezar"
                }
            )
        }
    }
}