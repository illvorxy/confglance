package com.example.michalwilk

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextImie = findViewById<EditText>(R.id.editTextImie)
        val buttonWyslij = findViewById<Button>(R.id.buttonWyslij)

        buttonWyslij.setOnClickListener {
            val imie = editTextImie.text.toString()
            if (imie.isNotEmpty()) {
                Toast.makeText(this, "Wysłano: $imie", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Wpisz imię!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}