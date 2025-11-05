package com.example.suhuconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hubungkan komponen dari XML ke Kotlin
        val etCelsius = findViewById<EditText>(R.id.etCelsius)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Aksi ketika tombol ditekan
        btnConvert.setOnClickListener {
            val inputText = etCelsius.text.toString()

            if (inputText.isEmpty()) {
                Toast.makeText(this, "Masukkan suhu terlebih dahulu!", Toast.LENGTH_SHORT).show()
            } else {
                try {
                    val celsius = inputText.toDouble()
                    val fahrenheit = (celsius * 9 / 5) + 32
                    tvResult.text = "Hasil: %.2f °F".format(fahrenheit)
                } catch (e: NumberFormatException) {
                    Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
