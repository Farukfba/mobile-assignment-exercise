package com.example.myapplication


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class GridLayoutFragment : Fragment() {

    private lateinit var displayText: TextView
    private var currentInput = ""
    private var previousInput = ""
    private var operator = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_grid_layout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        displayText = view.findViewById(R.id.display_text)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9
        )

        numberButtons.forEach { id ->
            view.findViewById<Button>(id).setOnClickListener {
                onNumberClick((it as Button).text.toString())
            }
        }

        // Operator buttons
        view.findViewById<Button>(R.id.btn_add).setOnClickListener { onOperatorClick("+") }
        view.findViewById<Button>(R.id.btn_subtract).setOnClickListener { onOperatorClick("-") }
        view.findViewById<Button>(R.id.btn_multiply).setOnClickListener { onOperatorClick("×") }
        view.findViewById<Button>(R.id.btn_divide).setOnClickListener { onOperatorClick("÷") }

        // Special buttons
        view.findViewById<Button>(R.id.btn_clear).setOnClickListener { onClear() }
        view.findViewById<Button>(R.id.btn_equals).setOnClickListener { onEquals() }
        view.findViewById<Button>(R.id.btn_decimal).setOnClickListener { onDecimalClick() }
    }

    private fun onNumberClick(number: String) {
        currentInput += number
        updateDisplay()
    }

    private fun onOperatorClick(op: String) {
        if (currentInput.isNotEmpty()) {
            if (previousInput.isNotEmpty()) {
                onEquals()
            }
            previousInput = currentInput
            currentInput = ""
            operator = op
            displayText.text = "$previousInput $operator"
        }
    }

    private fun onEquals() {
        if (previousInput.isNotEmpty() && currentInput.isNotEmpty() && operator.isNotEmpty()) {
            val result = calculate(
                previousInput.toDoubleOrNull() ?: 0.0,
                currentInput.toDoubleOrNull() ?: 0.0,
                operator
            )
            currentInput = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
            previousInput = ""
            operator = ""
            updateDisplay()
        }
    }

    private fun onClear() {
        currentInput = ""
        previousInput = ""
        operator = ""
        displayText.text = "0"
    }

    private fun onDecimalClick() {
        if (!currentInput.contains(".")) {
            currentInput += if (currentInput.isEmpty()) "0." else "."
            updateDisplay()
        }
    }

    private fun updateDisplay() {
        displayText.text = if (operator.isNotEmpty() && currentInput.isNotEmpty()) {
            "$previousInput $operator $currentInput"
        } else if (currentInput.isNotEmpty()) {
            currentInput
        } else {
            "0"
        }
    }

    private fun calculate(num1: Double, num2: Double, op: String): Double {
        return when (op) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "×" -> num1 * num2
            "÷" -> if (num2 != 0.0) num1 / num2 else 0.0
            else -> 0.0
        }
    }
}