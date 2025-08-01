package com.example.petpaldemo

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel = PetPalViewModel()

        setContent {
            PetPalApp(viewModel)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetPalApp(vm: PetPalViewModel) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("PetPal Dashboard Demo", style = MaterialTheme.typography.headlineMedium)

        Button(onClick = {
            coroutineScope.launch {
                vm.triggerRoutine("Play with Pet")
                Toast.makeText(context, "Play routine triggered!", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Play with Pet")
        }

        Button(onClick = {
            coroutineScope.launch {
                vm.triggerRoutine("Feed Pet")
                Toast.makeText(context, "Feed routine triggered!", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Feed Pet")
        }

        Button(onClick = {
            coroutineScope.launch {
                vm.triggerRoutine("Clean Up")
                Toast.makeText(context, "Clean routine triggered!", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Clean Up")
        }
    }
}

class PetPalViewModel {
    fun triggerRoutine(name: String) {
        println("Routine triggered: $name")
    }
}