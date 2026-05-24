package com.example.proyectofinaapp

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnHablar = findViewById<Button>(R.id.btnHablar)
        val btnSOS = findViewById<Button>(R.id.btnSOS)
        val btnCalendario = findViewById<Button>(R.id.btnCalendario)
        btnCalendario.setOnClickListener {

            val intent = Intent(this, CalendarioActivity::class.java)
            startActivity(intent)
        }
        val imgCirculo = findViewById<ImageView>(R.id.imgCirculo)

        val boca = findViewById<View>(R.id.boca)
        val ojoIzq = findViewById<View>(R.id.ojoIzq)
        val ojoDer = findViewById<View>(R.id.ojoDer)

        // ANIMACION CIRCULO
        val scaleX = ObjectAnimator.ofFloat(imgCirculo, "scaleX", 1f, 1.1f)
        val scaleY = ObjectAnimator.ofFloat(imgCirculo, "scaleY", 1f, 1.1f)

        scaleX.duration = 1200
        scaleY.duration = 1200

        scaleX.repeatCount = ValueAnimator.INFINITE
        scaleY.repeatCount = ValueAnimator.INFINITE

        scaleX.repeatMode = ValueAnimator.REVERSE
        scaleY.repeatMode = ValueAnimator.REVERSE

        scaleX.start()
        scaleY.start()

        // ANIMACION BOCA
        val bocaAnim = ObjectAnimator.ofFloat(boca, "scaleY", 1f, 1.5f)

        bocaAnim.duration = 500
        bocaAnim.repeatCount = ValueAnimator.INFINITE
        bocaAnim.repeatMode = ValueAnimator.REVERSE

        bocaAnim.start()

        // ANIMACION OJOS
        val blinkIzq = ObjectAnimator.ofFloat(ojoIzq, "scaleY", 1f, 0.1f, 1f)
        val blinkDer = ObjectAnimator.ofFloat(ojoDer, "scaleY", 1f, 0.1f, 1f)

        blinkIzq.duration = 3000
        blinkDer.duration = 3000

        blinkIzq.repeatCount = ValueAnimator.INFINITE
        blinkDer.repeatCount = ValueAnimator.INFINITE

        blinkIzq.start()
        blinkDer.start()

        // BOTON CHAT
        btnHablar.setOnClickListener {

            val intent = Intent(this, ChatActivity::class.java)
            startActivity(intent)
        }

        // BOTON SOS
        btnSOS.setOnClickListener {

            val intent = Intent(this, SOSActivity::class.java)
            startActivity(intent)
        }

    }
}