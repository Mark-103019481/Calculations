package com.example.calculations

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Declare views
    private lateinit var number1: EditText
    private lateinit var number2: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var equalsButton: Button
    private lateinit var answer: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect views to variables using findViewById
        number1 = findViewById(R.id.number1)
        number2 = findViewById(R.id.number2)
        radioGroup = findViewById(R.id.radioGroup)
        equalsButton = findViewById(R.id.equalsButton)
        answer = findViewById(R.id.answer)

        // Set click listener on the EQUALS button
        equalsButton.setOnClickListener {
            calculate()
        }
    }

    private fun calculate() {
        val str1 = number1.text.toString()
        val str2 = number2.text.toString()

        // Guard against empty inputs
        if (str1.isEmpty() || str2.isEmpty()) {
            answer.text = "Please enter both numbers"
            return
        }

        val num1 = str1.toInt()
        val num2 = str2.toInt()

        // Check which radio button is selected
        val result = when (radioGroup.checkedRadioButtonId) {
            R.id.radioPlus -> add(num1, num2)
            R.id.radioMult -> multiply(num1, num2)
            else -> 0
        }

        answer.text = result.toString()
    }

    private fun add(a: Int, b: Int): Int {
        return a + b
    }

    private fun multiply(a: Int, b: Int): Int {
        return a * b
    }
}