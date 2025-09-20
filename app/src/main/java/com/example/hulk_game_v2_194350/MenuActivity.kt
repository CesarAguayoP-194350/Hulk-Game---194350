package com.example.hulk_game_v2_194350

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        findViewById<Button>(R.id.btnHistoria).setOnClickListener {
            startActivity(Intent(this, DemoActivity::class.java))
        }

        findViewById<Button>(R.id.btnPersonajes).setOnClickListener {
            startActivity(Intent(this, DemoActivity::class.java))
        }

        findViewById<Button>(R.id.btnCuriosidades).setOnClickListener {
            startActivity(Intent(this, DemoActivity::class.java))
        }

        findViewById<Button>(R.id.btnGaleria).setOnClickListener {
            startActivity(Intent(this, DemoActivity::class.java))
        }

        findViewById<Button>(R.id.btnTrailers).setOnClickListener {
            startActivity(Intent(this, DemoActivity::class.java))
        }

        findViewById<Button>(R.id.btnControles).setOnClickListener {
            startActivity(Intent(this, DemoActivity::class.java))
        }
    }
}