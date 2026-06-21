package com.j0nathan550.pract3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Level2Task6Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level2_task6)

        val etDiceCount = findViewById<EditText>(R.id.etDiceCount)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        findViewById<Button>(R.id.btnRoll).setOnClickListener {
            val count = etDiceCount.text.toString().toIntOrNull()
            if (count == null || count <= 0) {
                tvResult.text = "Введіть кількість кубиків (більше 0)"
                return@setOnClickListener
            }

            val player1 = (1..count).map { (1..6).random() }
            val player2 = (1..count).map { (1..6).random() }
            val sum1 = player1.sum()
            val sum2 = player2.sum()

            val winner = when {
                sum1 > sum2 -> "Перемагає Гравець 1!"
                sum2 > sum1 -> "Перемагає Гравець 2!"
                else -> "Нічия!"
            }

            tvResult.text = "Гравець 1: [${player1.joinToString(", ")}] = $sum1\n" +
                    "Гравець 2: [${player2.joinToString(", ")}] = $sum2\n\n$winner"
        }
    }
}
