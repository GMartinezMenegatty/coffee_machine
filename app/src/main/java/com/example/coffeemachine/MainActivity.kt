
package com.example.coffeemachine

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coffeemachine.ui.theme.CoffeeMachineTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoffeeMachineTheme {
                MyApp(Modifier.fillMaxSize()) }
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier) {

    var pantalla by rememberSaveable {
        mutableStateOf(0)
    }
    Surface(modifier = modifier) {
        when (pantalla) {
            0 -> OnboardingScreen(
                onContinueClicked = {
                    pantalla = 1 })
            1 -> MenuScreen(
                onEscogerCafe = {
                    pantalla = 2 })
            2 -> Greetings(
                onVolver = {
                    pantalla = 1 })
        }
    }
}

@Composable
fun OnboardingScreen(
    onContinueClicked: () -> Unit,
    modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        Text(
            text = "☕",
            fontSize = 90.sp)
        Text(
            text = "Coffee Machine",
            style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Bienvenido a tu máquina de café")

        Button(
            modifier = Modifier.padding(top = 24.dp),
            onClick = onContinueClicked) {
            Text("Iniciar")
        }
    }
}

@Composable
fun MenuScreen(
    onEscogerCafe: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "☕",
            fontSize = 80.sp)
        Text(
            text = "¿Qué te apetece hoy?",
            style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(12.dp))

        Text("Prepara tu café favorito")

        Button(
            modifier = Modifier.padding(top = 24.dp),
            onClick = onEscogerCafe) {
            Text("Escoger café")
        }
    }
}

@Composable
fun Greetings(
    onVolver: () -> Unit,
    modifier: Modifier = Modifier) {

    val cafes = Cafe.values().toList()
    var cafeSeleccionado by rememberSaveable {
        mutableStateOf<Cafe?>(null)
    }

    var azucar by rememberSaveable {
        mutableStateOf(0)
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)) {

        TextButton(onClick = onVolver) {
            Text("← Volver")
        }

        Text(
            text = "Escoge tu café",
            style = MaterialTheme.typography.headlineMedium)

        Text("Selecciona y personaliza tu bebida")
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {

            items(cafes) { cafe ->
                Greeting(
                    cafe = cafe,
                    seleccionado = cafeSeleccionado == cafe,
                    azucar = azucar,
                    onSeleccionar = {

                        if (cafeSeleccionado != cafe) {
                            cafeSeleccionado = cafe
                            azucar = 0
                        }
                    },
                    onCambiarAzucar = {
                        azucar = it })
            }
        }
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 12.dp))
        Monedero(
            cafeSeleccionado = cafeSeleccionado,
            azucar = azucar)
    }
}

@Composable
fun Greeting(
    cafe: Cafe,
    seleccionado: Boolean,
    azucar: Int,
    onSeleccionar: () -> Unit,
    onCambiarAzucar: (Int) -> Unit) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (seleccionado) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            })) {

        Column(
            modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically) {

                Text(
                    text = "☕",
                    fontSize = 30.sp)

                Spacer(modifier = Modifier.width(12.dp))
                Column(
                    modifier = Modifier.weight(1f)) {
                    Text(
                        text = cafe.nombre,
                        style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = cafe.descripcion,
                        style = MaterialTheme.typography.bodySmall)
                    Text(
                        text = String.format("%.2f €", cafe.precio),
                        style = MaterialTheme.typography.titleMedium) }
                RadioButton(
                    selected = seleccionado,
                    onClick = onSeleccionar)
            }
            AnimatedVisibility(visible = seleccionado) {
                Column {
                    Spacer(
                        modifier = Modifier.height(12.dp))
                    Text("Cantidad de azúcar")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        OutlinedButton(
                            onClick = {
                                onCambiarAzucar(azucar - 1) },
                            enabled = azucar > 0) {
                            Text("-") }
                        Text(
                            text = if (azucar == 0) {
                                "Sin azúcar"
                            } else {
                                "$azucar / 5" })
                        OutlinedButton(
                            onClick = {
                                onCambiarAzucar(azucar + 1) },
                            enabled = azucar < 5) {
                            Text("+") }
                    }
                }
            }
        }
    }
}

@Composable
fun Monedero(
    cafeSeleccionado: Cafe?,
    azucar: Int) {
    var dinero by rememberSaveable { mutableStateOf("") }
    var mensaje by rememberSaveable(
        cafeSeleccionado, azucar, dinero) {
        mutableStateOf("") }

    val precio = cafeSeleccionado?.precio ?: 0.0
    Column(
        modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Monedero",
            style = MaterialTheme.typography.titleLarge)

        Spacer(
            modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = dinero,
            onValueChange = {
                dinero = it },
            label = {
                Text("Introduce dinero") },
            suffix = {
                Text("€") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween) {

            Text("Total a pagar:")
            Text(
                text = String.format("%.2f €", precio)) }

        Spacer(
            modifier = Modifier.height(12.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val saldo = dinero
                    .replace(",", ".")
                    .toDoubleOrNull()
                if (cafeSeleccionado == null) {
                    mensaje = "Selecciona un café"
                } else if (
                    saldo == null ||
                    !saldo.isFinite() ||
                    saldo < 0) {
                    mensaje = "Introduce una cantidad válida"
                } else if (saldo < precio) {
                    mensaje = "Saldo insuficiente"
                } else {
                    val cambio = saldo - precio
                    mensaje =
                        "¡Café preparado!\n" +
                                "Café: ${cafeSeleccionado.nombre}\n" +
                                "Azúcar: $azucar\n" +
                                "Cambio: ${String.format("%.2f", cambio)} €" } }) {
            Text("Preparar café")
        }
        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                modifier = Modifier.padding(top = 8.dp)) }
    }
}

@Preview(showBackground = true)
@Composable
fun MyAppPreview() {

    CoffeeMachineTheme {
        MyApp(Modifier.fillMaxSize())
    }
}
