package com.example.simplecalculator

import android.R
import android.R.attr.enabled
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.simplecalculator.ui.theme.SimpleCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    Calculator(modifier = Modifier.padding(innerPadding))
                    MYTopBar()
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MYTopBar() {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text("Top app bar")
                },
                actions = {
                    IconButton(onClick = { /*TODO*/ }) {
                        Icon(Icons.Default.Settings, contentDescription = "Add")
                    }
                }
    )
}
@Preview(showBackground = true)
@Composable
fun Calculator(modifier: Modifier = Modifier) {
    var number1 by remember { mutableStateOf("") }
    var number2 by remember {mutableStateOf("")}
    val result = remember { mutableStateOf(0)}

    Column(modifier = modifier) {
        Text(text = "Calculator", fontSize = 30.sp)
        OutlinedTextField(
            value = number1,
            onValueChange = {number1 = it},
            label = {Text("Enter a number")}

        )
        OutlinedTextField(
            value = number2,
            onValueChange = {number2 = it},
            label = {Text("Enter a number")}
        )
        Row(horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = {
                val n1 = number1.toIntOrNull() ?: 0
                val n2 = number2.toIntOrNull() ?: 0
                result.value = n1 + n2
            }, enabled = number1.isNotBlank() && number2.isNotBlank()) {
                Text(text = "+")
            }
            Button(onClick = {
                val n1 = number1.toIntOrNull() ?: 0
                val n2 = number2.toIntOrNull() ?: 0
                result.value = n1 - n2
            }, enabled = number1.isNotBlank() && number2.isNotBlank()) {
                Text(text = "-")
            }
            Button(onClick = {
                val n1 = number1.toIntOrNull() ?: 0
                val n2 = number2.toIntOrNull() ?: 0
                result.value = n1 * n2
            }, enabled = number1.isNotBlank() && number2.isNotBlank()) {
                Text(text = "*")
            }
            Button(onClick = {
                val n1 = number1.toIntOrNull() ?: 0
                val n2 = number2.toIntOrNull() ?: 0
                result.value = n1 / n2
            }, enabled = number1.isNotBlank() && number2.isNotBlank()) {
                Text(text = "/")
            }
        }
        Text(text = "Result: ${result.value}")
    }
}