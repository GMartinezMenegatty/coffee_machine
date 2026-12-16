package com.example.coffeemachine

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.coffeemachine.Datos

sealed class CoffeeMaquinaState {
    data object Idle : CoffeeMaquinaState()
    data object SelectCoffee : CoffeeMaquinaState()
    data object MakingCoffee : CoffeeMaquinaState()
    data object ServingCoffee : CoffeeMaquinaState()
    data object Error : CoffeeMaquinaState()
}

class MyViewModel : ViewModel() {

    var currentState by mutableStateOf<CoffeeMaquinaState>(
        CoffeeMaquinaState.Idle
    )
        private set

    var saldo by mutableStateOf(0.0)
        private set

    var cafeSeleccionado by mutableStateOf(Datos.ESPRESSO)
        private set

    var cambio by mutableStateOf(0.0)
        private set

    fun ingresarDinero(cantidad: Double) {
        if (cantidad > 0) {
            saldo += cantidad
        }
    }

    fun seleccionarCafe(cafe: Datos) {
        cafeSeleccionado = cafe
    }

    fun gestorEstados() {

        when (currentState) {

            CoffeeMaquinaState.Idle -> {
                currentState = CoffeeMaquinaState.SelectCoffee
            }

            CoffeeMaquinaState.SelectCoffee -> {

                val cafe = cafeSeleccionado

                if (cafe.cantidad > 0 && saldo >= cafe.precio) {

                    saldo -= cafe.precio
                    cafe.cantidad--

                    currentState = CoffeeMaquinaState.MakingCoffee

                } else {
                    currentState = CoffeeMaquinaState.Error
                }
            }

            CoffeeMaquinaState.MakingCoffee -> {
                currentState = CoffeeMaquinaState.ServingCoffee
            }

            CoffeeMaquinaState.ServingCoffee -> {

                cambio = saldo
                saldo = 0.0

                currentState = CoffeeMaquinaState.Idle
            }

            CoffeeMaquinaState.Error -> {
                currentState = CoffeeMaquinaState.Idle
            }
        }
    }
}