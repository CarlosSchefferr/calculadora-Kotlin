package com.example.calculadora_carlos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF22252D)
                ) {
                    CalculadoraScreen()
                }
            }
        }
    }
}

@Composable
fun CalculadoraScreen() {
    var displayText by remember { mutableStateOf("0") }
    var equationText by remember { mutableStateOf("") }
    var operand1 by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf("") }
    var isNewInput by remember { mutableStateOf(true) }

    val buttons = listOf(
        listOf("7", "8", "9", "/"),
        listOf("4", "5", "6", "*"),
        listOf("1", "2", "3", "-"),
        listOf("0", "C", "=", "+")
    )

    fun getButtonColor(btnText: String): Color {
        return when (btnText) {
            "C" -> Color(0xFFE53935)
            "=", "+", "-", "*", "/" -> Color(0xFFFF9800)
            else -> Color(0xFF272B33)
        }
    }

    fun getTextColor(btnText: String): Color {
        return when (btnText) {
            "C", "=", "+", "-", "*", "/" -> Color.White
            else -> Color.White
        }
    }

    fun onAction(action: String) {
        when (action) {
            "C" -> {
                displayText = "0"
                equationText = ""
                operand1 = ""
                operator = ""
                isNewInput = true
            }
            "=", "+", "-", "*", "/" -> {
                if (action == "=") {
                    if (operator.isNotEmpty() && operand1.isNotEmpty()) {
                        val val1 = operand1.toDoubleOrNull() ?: 0.0
                        val val2 = displayText.toDoubleOrNull() ?: 0.0
                        val result = when (operator) {
                            "+" -> val1 + val2
                            "-" -> val1 - val2
                            "*" -> val1 * val2
                            "/" -> if (val2 != 0.0) val1 / val2 else 0.0
                            else -> val2
                        }
                        val isInteger = result == result.toLong().toDouble()
                        displayText = if (isInteger) result.toLong().toString() else result.toString()
                        equationText = ""
                        operand1 = ""
                        operator = ""
                        isNewInput = true
                    }
                } else {
                    operand1 = displayText
                    operator = action
                    equationText = "$operand1 $operator"
                    isNewInput = true
                }
            }
            else -> {
                if (isNewInput) {
                    displayText = action
                    isNewInput = false
                } else {
                    displayText += action
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1.2f)
                .fillMaxWidth()
                .background(Color(0xFF22252D))
                .padding(32.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = equationText,
                fontSize = 28.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.End,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = displayText,
                fontSize = 72.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End,
                maxLines = 1
            )
        }

        Column(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth()
                .background(Color(0xFF292D36))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            for (row in buttons) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    for (btnText in row) {
                        Button(
                            onClick = { onAction(btnText) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            colors = ButtonDefaults.buttonColors(containerColor = getButtonColor(btnText)),
                            shape = RoundedCornerShape(24.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = btnText,
                                fontSize = 32.sp,
                                color = getTextColor(btnText),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}