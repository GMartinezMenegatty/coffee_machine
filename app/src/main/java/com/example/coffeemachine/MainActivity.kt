package com.example.coffeemachine

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.coffeemachine.ui.theme.CoffeeMachineTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CoffeeMachineTheme {

                val model: MyViewModel = viewModel()

                MyApp(model)
            }
        }
    }
}

@Composable
fun MyApp(model: MyViewModel) {

    var shouldShowOnboarding by rememberSaveable {
        mutableStateOf(true)
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        if (shouldShowOnboarding) {

            OnboardingScreen(
                onContinueClicked = {
                    shouldShowOnboarding = false
                }
            )

        } else {

            IU(model)
        }
    }
}

@Composable
fun OnboardingScreen(
    onContinueClicked: () -> Unit
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Welcome to the Coffee Machine app!")

        Button(
            modifier = Modifier.padding(vertical = 24.dp),
            onClick = onContinueClicked
        ) {
            Text("Iniciar")
        }
    }
}