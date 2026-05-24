package com.example.proyectofinaapp

import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.content.SharedPreferences
import android.content.Context

class ChatActivity : AppCompatActivity() {

    private lateinit var layoutMensajes: LinearLayout
    private lateinit var edtMensaje: EditText
    private lateinit var btnEnviar: Button
    private lateinit var scrollChat: ScrollView
    private lateinit var prefs: SharedPreferences
    private val geminiService = GeminiService()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Asistente Virtual"

        prefs = getSharedPreferences("emociones", Context.MODE_PRIVATE)
        layoutMensajes = findViewById(R.id.layoutMensajes)
        edtMensaje = findViewById(R.id.edtMensaje)
        btnEnviar = findViewById(R.id.btnEnviar)
        scrollChat = findViewById(R.id.scrollChat)

        agregarMensaje("Hola, soy LUNA 💜 Estoy aquí para escucharte.", false)

        btnEnviar.setOnClickListener {
            val mensaje = edtMensaje.text.toString().trim()

            if (mensaje.isNotEmpty()) {
                agregarMensaje(mensaje, true)
                edtMensaje.text.clear()

                val respuestaLocal = responderMensajeLocal(mensaje)

                if (respuestaLocal == "GEMINI_FALLBACK") {
                    // 1. Mostramos el indicador de espera
                    val indicativoPensando = agregarMensajeADevolver("LUNA está pensando... 💜")

                    geminiService.enviarMensaje(mensaje) { respuestaAPI ->
                        runOnUiThread {
                            try {
                                // 2. Primero removemos el indicador
                                layoutMensajes.removeView(indicativoPensando)
                                // 3. Añadimos la respuesta de la API
                                agregarMensaje(respuestaAPI, false)
                            } catch (e: Exception) {
                                e.printStackTrace()
                                Toast.makeText(this@ChatActivity, "Error al actualizar el chat", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                } else {
                    agregarMensaje(respuestaLocal, false)
                }
            }
        }
    }

    private fun autoScroll() {
        scrollChat.post {
            scrollChat.fullScroll(ScrollView.FOCUS_DOWN)
        }
    }

    private fun responderMensajeLocal(mensaje: String): String {
        val texto = mensaje.lowercase()

        val suicidioKeywords = listOf("matarme", "suicidio", "ya no quiero vivir", "quiero desaparecer")
        val tristezaKeywords = listOf("triste", "deprimido", "vacío", "solo", "mal")
        val felicidadKeywords = listOf("feliz", "contento", "alegre", "bien")

        return when {
            suicidioKeywords.any { texto.contains(it) } ->
                "Tu vida importa muchísimo 💜 Usa el botón SOS o habla con alguien de confianza inmediatamente."

            tristezaKeywords.any { texto.contains(it) } -> {
                val t = prefs.getInt("tristeza", 0) + 1
                prefs.edit().putInt("tristeza", t).apply()
                "LUNA está aquí contigo 💜 No tienes que pasar por esto solo. ¿Quieres contarme más?"
            }

            felicidadKeywords.any { texto.contains(it) } -> {
                val f = prefs.getInt("felicidad", 0) + 1
                prefs.edit().putInt("felicidad", f).apply()
                "¡Me alegra muchísimo escuchar eso! 😊 Me hace muy feliz saber que estás bien. ¡Sigue así!"
            }

            texto.contains("hola") || texto.contains("buenas") ->
                "¡Hola! 💜 Soy LUNA, ¿cómo te sientes hoy?"

            else -> "GEMINI_FALLBACK"
        }
    }

    private fun agregarMensaje(texto: String, esUsuario: Boolean) {
        val txtMensaje = TextView(this).apply {
            this.text = texto
            textSize = 16f
            setTextColor(resources.getColor(android.R.color.white, null))
            setPadding(35, 25, 35, 25)
            setBackgroundResource(if (esUsuario) R.drawable.burbuja_usuario else R.drawable.burbuja_bot)
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(12, 12, 12, 12)
            gravity = if (esUsuario) Gravity.END else Gravity.START
        }

        txtMensaje.layoutParams = params
        layoutMensajes.addView(txtMensaje)
        autoScroll()
    }

    private fun agregarMensajeADevolver(texto: String): TextView {
        val txt = TextView(this).apply {
            this.text = texto
            textSize = 16f
            setTextColor(resources.getColor(android.R.color.white, null))
            setBackgroundResource(R.drawable.burbuja_bot)
            setPadding(35, 25, 35, 25)
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(12, 12, 12, 12)
            gravity = Gravity.START
        }

        txt.layoutParams = params
        layoutMensajes.addView(txt)
        autoScroll()
        return txt
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}