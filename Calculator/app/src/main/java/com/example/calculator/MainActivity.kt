package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var display: TextView
    private var currentValue = "0"
    private var storedValue = 0
    private var operator = ""
    private var isNewInput = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)
        setupButtons()
        updateDisplay()
    }

    private fun setupButtons() {
        // Số 0-9
        findViewById<Button>(R.id.btn0).setOnClickListener { inputNumber("0") }
        findViewById<Button>(R.id.btn1).setOnClickListener { inputNumber("1") }
        findViewById<Button>(R.id.btn2).setOnClickListener { inputNumber("2") }
        findViewById<Button>(R.id.btn3).setOnClickListener { inputNumber("3") }
        findViewById<Button>(R.id.btn4).setOnClickListener { inputNumber("4") }
        findViewById<Button>(R.id.btn5).setOnClickListener { inputNumber("5") }
        findViewById<Button>(R.id.btn6).setOnClickListener { inputNumber("6") }
        findViewById<Button>(R.id.btn7).setOnClickListener { inputNumber("7") }
        findViewById<Button>(R.id.btn8).setOnClickListener { inputNumber("8") }
        findViewById<Button>(R.id.btn9).setOnClickListener { inputNumber("9") }

        // Phép tính
        findViewById<Button>(R.id.btnAdd).setOnClickListener { inputOperator("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { inputOperator("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { inputOperator("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { inputOperator("÷") }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }

        // Chức năng
        findViewById<Button>(R.id.btnCE).setOnClickListener { clearEntry() }
        findViewById<Button>(R.id.btnC).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnBS).setOnClickListener { backspace() }
        findViewById<Button>(R.id.btnPlusMinus).setOnClickListener { toggleSign() }
    }

    private fun inputNumber(num: String) {
        if (isNewInput) {
            currentValue = num
            isNewInput = false
        } else {
            currentValue = if (currentValue == "0") num else currentValue + num
        }
        updateDisplay()
    }

    private fun inputOperator(op: String) {
        if (operator.isNotEmpty() && !isNewInput) {
            calculate()
        }
        storedValue = currentValue.toIntOrNull() ?: 0
        operator = op
        isNewInput = true
    }

    private fun calculate() {
        if (operator.isEmpty()) return

        val current = currentValue.toIntOrNull() ?: 0
        val result = when (operator) {
            "+" -> storedValue + current
            "-" -> storedValue - current
            "×" -> storedValue * current
            "÷" -> {
                if (current == 0) {
                    display.text = "Lỗi: Chia cho 0"
                    android.os.Handler().postDelayed({ clearAll() }, 1500)
                    return
                }
                storedValue / current
            }
            else -> current
        }

        currentValue = result.toString()
        operator = ""
        storedValue = 0
        isNewInput = true
        updateDisplay()
    }

    private fun backspace() {
        if (isNewInput) return

        currentValue = if (currentValue.length > 1) {
            currentValue.dropLast(1)
        } else {
            "0"
        }
        updateDisplay()
    }

    private fun clearEntry() {
        currentValue = "0"
        isNewInput = true
        updateDisplay()
    }

    private fun clearAll() {
        currentValue = "0"
        storedValue = 0
        operator = ""
        isNewInput = true
        updateDisplay()
    }

    private fun toggleSign() {
        val value = currentValue.toIntOrNull() ?: 0
        currentValue = (-value).toString()
        updateDisplay()
    }

    private fun updateDisplay() {
        display.text = currentValue
    }
}