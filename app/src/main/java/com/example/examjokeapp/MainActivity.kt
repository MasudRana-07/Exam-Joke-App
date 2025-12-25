package com.example.examjokeapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.Toast



class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCopyPaste = findViewById<Button>(R.id.btnCopyPaste)
        val btnUndo = findViewById<Button>(R.id.btnUndo)

        // CTRL + C / CTRL + V
        btnCopyPaste.setOnClickListener {
            Toast.makeText(
                this,
                "You pass the exam — YAHOO!",
                Toast.LENGTH_LONG
            ).show()
        }

        // CTRL + Z (Examiner)
        btnUndo.setOnClickListener {
            Toast.makeText(
                this,
                "You are caught! 😄",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
