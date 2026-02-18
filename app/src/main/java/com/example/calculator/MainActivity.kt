package com.example.calculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val number1 = findViewById<EditText>(R.id.etNumber1)
        val number2 = findViewById<EditText>(R.id.etNumber2)
        val result = findViewById<TextView>(R.id.tvResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)

        btnAdd.setOnClickListener {
            calculate(number1, number2, result, "+")
        }

        btnSubtract.setOnClickListener {
            calculate(number1, number2, result, "-")
        }

        btnMultiply.setOnClickListener {
            calculate(number1, number2, result, "*")
        }

        btnDivide.setOnClickListener {
            calculate(number1, number2, result, "/")
        }
    }

    private fun calculate(
        number1: EditText,
        number2: EditText,
        result: TextView,
        operator: String
    ) {
        val num1 = number1.text.toString().toDoubleOrNull()
        val num2 = number2.text.toString().toDoubleOrNull()

        if (num1 == null || num2 == null) {
            result.text = "Please enter valid numbers"
            return
        }

        val output = when (operator) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "*" -> num1 * num2
            "/" -> {
                if (num2 == 0.0) {
                    result.text = "Cannot divide by zero"
                    return
                }
                num1 / num2
            }
            else -> 0.0
        }

        result.text = "Result: $output"
    }
}