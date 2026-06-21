package com.j0nathan550.pract3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnLevel1).setOnClickListener {
            startActivity(Intent(this, Level1Task6Activity::class.java))
        }
        findViewById<Button>(R.id.btnLevel2).setOnClickListener {
            startActivity(Intent(this, Level2Task6Activity::class.java))
        }
        findViewById<Button>(R.id.btnLevel3).setOnClickListener {
            startActivity(Intent(this, Level3Task6Activity::class.java))
        }
        findViewById<Button>(R.id.btnLevel4).setOnClickListener {
            startActivity(Intent(this, Level4Task6Activity::class.java))
        }
    }
}
