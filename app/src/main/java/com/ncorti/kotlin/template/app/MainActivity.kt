package com.ncorti.kotlin.template.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Creamos el diseño de la pantalla por código (sin complicarte con archivos XML)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 80, 48, 48)
        }

        val titulo = TextView(this).apply {
            text = "¡Hola desde Kotlin!"
            textSize = 24f
        }

        val campoTexto = EditText(this).apply {
            hint = "Escribe tu nombre aquí..."
        }

        val boton = Button(this).apply {
            text = "Saludar"
        }

        // 2. Agregamos los elementos a la pantalla
        layout.addView(titulo)
        layout.addView(campoTexto)
        layout.addView(boton)
        setContentView(layout)

        // 3. Acción al tocar el botón
        boton.setOnClickListener {
            val nombre = campoTexto.text.toString()
            if (nombre.isNotEmpty()) {
                titulo.text = "¡Bienvenido, $nombre!"
                Toast.makeText(this, "Hola $nombre", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Por favor escribe algo", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

