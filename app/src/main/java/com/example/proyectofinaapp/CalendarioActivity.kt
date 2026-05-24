package com.example.proyectofinaapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalendarioActivity : AppCompatActivity() {

    lateinit var txtEstado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Calendario Emocional"

        setContentView(R.layout.activity_calendario)

        txtEstado = findViewById(R.id.txtEstado)

        val btnFeliz = findViewById<Button>(R.id.btnFeliz)
        val btnNeutral = findViewById<Button>(R.id.btnNeutral)
        val btnTriste = findViewById<Button>(R.id.btnTriste)

        btnFeliz.setOnClickListener {
            txtEstado.text = "Hoy te sentiste: 😀 Feliz"
        }

        btnNeutral.setOnClickListener {
            txtEstado.text = "Hoy te sentiste: 😐 Neutral"
        }

        btnTriste.setOnClickListener {
            txtEstado.text = "Hoy te sentiste: 😢 Triste"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}