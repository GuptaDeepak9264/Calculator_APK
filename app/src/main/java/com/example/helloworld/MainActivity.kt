package com.example.helloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.helloworld.ui.theme.HelloWorldTheme
import kotlin.math.pow
import kotlin.math.sqrt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HelloWorldTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF101010) // Dark background
                ) {
                    CalculatorApp()
                }
            }
        }
    }
}

@Composable
fun CalculatorApp() {
    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101010))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Jetpack Compose Calculator",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        OutlinedTextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Enter first number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color.Cyan,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Cyan,
                cursorColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Enter second number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color.Cyan,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Cyan,
                cursorColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Operations",
            fontSize = 18.sp,
            color = Color.White,
            modifier = Modifier.padding(top = 10.dp, bottom = 5.dp)
        )

        val operationsRow1 = listOf("+", "-", "×", "÷")
        val operationsRow2 = listOf("%", "^", "√", "C")

        fun handleOperation(op: String) {
            val a = num1.toFloatOrNull()
            val b = num2.toFloatOrNull()

            result = when (op) {
                "+" -> if (a != null && b != null) (a + b).toString() else "Invalid"
                "-" -> if (a != null && b != null) (a - b).toString() else "Invalid"
                "×" -> if (a != null && b != null) (a * b).toString() else "Invalid"
                "÷" -> if (a != null && b != null) {
                    if (b != 0f) (a / b).toString() else "Cannot divide by 0"
                } else "Invalid"
                "%" -> if (a != null && b != null) (a % b).toString() else "Invalid"
                "^" -> if (a != null && b != null) a.pow(b).toString() else "Invalid"
                "√" -> if (a != null) sqrt(a).toString() else "Invalid"
                "C" -> {
                    num1 = ""
                    num2 = ""
                    ""
                }
                else -> ""
            }
        }

        OperationButtons(rowOps = operationsRow1, onClick = ::handleOperation)
        OperationButtons(rowOps = operationsRow2, onClick = ::handleOperation)

        Text(
            text = "Result: $result",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Green,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun OperationButtons(rowOps: List<String>, onClick: (String) -> Unit) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier.fillMaxWidth()
    ) {
        rowOps.forEach { op ->
            Button(
                onClick = { onClick(op) },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (op == "C") Color.Red else Color(0xFF00BCD4)
                ),
                modifier = Modifier.size(70.dp)
            ) {
                Text(op, fontSize = 22.sp)
            }
        }
    }
}
