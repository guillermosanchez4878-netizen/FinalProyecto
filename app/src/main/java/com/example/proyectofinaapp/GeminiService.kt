package com.example.proyectofinaapp

import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

class GeminiService {
    private val client = OkHttpClient()

    // OJO: Por seguridad, nunca dejes tu API Key hardcodeada en producción.
    private val apiKey = "AIzaSyBvzX_A7ANMUgrmDnyEOsKJ1jO4XaE6ByQ"

    fun enviarMensaje(mensaje: String, callback: (String) -> Unit) {
        // Usamos la URL oficial para el modelo flash
        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=$apiKey"

        // ESTRUCTURA CORRECTA DEL JSON PARA GEMINI
        val json = JSONObject().apply {
            val contentsArray = JSONArray().apply {
                val contentObj = JSONObject().apply {
                    put("role", "user") // Gemini exige definir el rol
                    val partsArray = JSONArray().apply {
                        val partObj = JSONObject().apply {
                            put("text", "Eres LUNA, una inteligencia emocional amable y empática. Responde de forma cálida y breve al siguiente mensaje del usuario: $mensaje")
                        }
                        put(partObj)
                    }
                    put("parts", partsArray)
                }
                put(contentObj)
            }
            put("contents", contentsArray)
        }

        val requestBody = json.toString().toRequestBody("application/json; charset=utf-8".toMediaType())

        val request = Request.Builder()
            .url(url)
            .post(requestBody)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                // Si falla la red (sin internet), volvemos al hilo principal
                callback("LUNA no pudo conectarse. Revisa tu conexión a internet 💜")
            }

            override fun onResponse(call: Call, response: Response) {
                val responseBody = response.body?.string()

                if (!response.isSuccessful) {
                    // Esto te ayudará a ver en el Logcat qué está rechazando la API de Google
                    println("Error de API Gemini: ${response.code} - $responseBody")
                    callback("LUNA tuvo un problema con el servidor 💜")
                    return
                }

                try {
                    val jsonResponse = JSONObject(responseBody ?: "")
                    val text = jsonResponse.getJSONArray("candidates")
                        .getJSONObject(0)
                        .getJSONObject("content")
                        .getJSONArray("parts")
                        .getJSONObject(0)
                        .getString("text")
                    callback(text)
                } catch (e: Exception) {
                    e.printStackTrace()
                    callback("LUNA se confundió al leer la respuesta... 💜")
                }
            }
        })
    }
}