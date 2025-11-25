package com.example.consumodeapies.ui

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.consumodeapies.R
import com.example.consumodeapies.data.Posion

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val titulo = findViewById<TextView>(R.id.title_potion)
        val ingredientes = findViewById<TextView>(R.id.ingredientes)
        val pasos = findViewById<TextView>(R.id.pasos)
        val descripcion = findViewById<TextView>(R.id.description_potion)


        val posion = intent.getParcelableExtra<Posion>("posion") as Posion

        Log.d("Detalle de pocion", "onCreate: $posion")

        titulo.text = posion.nombre
        ingredientes.text = posion.descripcion.nombre
        descripcion.text = posion.descripcion?.descripcion ?: "No disponible"
        pasos.text = posion.pasos.joinToString("\n")
    }
}