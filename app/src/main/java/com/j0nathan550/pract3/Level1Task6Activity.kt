package com.j0nathan550.pract3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level1Task6Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level1_task6)

        val etA = findViewById<EditText>(R.id.etNumberA)
        val etB = findViewById<EditText>(R.id.etNumberB)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        findViewById<Button>(R.id.btnCalculate).setOnClickListener {
            val a = etA.text.toString().toDoubleOrNull()
            val b = etB.text.toString().toDoubleOrNull()
            tvResult.text = when {
                a == null || b == null -> "Введіть коректні числа"
                b == 0.0 -> "Помилка: ділення на нуль"
                else -> "Результат: ${a / b}"
            }
        }
    }
}
