package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var expression = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)
    }

    fun onDigitClick(view: View) {
        val btn = view as Button
        expression += btn.text
        tvDisplay.text = expression
    }

    fun onOperatorClick(view: View) {
        val btn = view as Button
        expression += " ${btn.text} "
        tvDisplay.text = expression
    }

    fun onClear(view: View) {
        expression = ""
        tvDisplay.text = "0"
    }

    fun onEqual(view: View) {
        try {
            val result = evaluateExpression(expression)
            tvDisplay.text = result.toString()
            expression = result.toString()
        } catch (e: Exception) {
            tvDisplay.text = "Error"
            expression = ""
        }
    }

    fun onScientific(view: View) {
        val btn = view as Button
        val value = expression.toDouble()

        val result = when (btn.text.toString()) {
            "sin" -> Math.sin(Math.toRadians(value))
            "cos" -> Math.cos(Math.toRadians(value))
            "tan" -> Math.tan(Math.toRadians(value))
            "√" -> Math.sqrt(value)
            else -> 0.0
        }

        tvDisplay.text = result.toString()
        expression = result.toString()
    }

    private fun evaluateExpression(expr: String): Double {
        return expr.split(" ").let {
            val a = it[0].toDouble()
            val op = it[1]
            val b = it[2].toDouble()

            when (op) {
                "+" -> a + b
                "-" -> a - b
                "*" -> a * b
                "/" -> a / b
                else -> 0.0
            }
        }
    }
}