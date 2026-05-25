package com.appsena

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPiedra = findViewById<Button>(R.id.btnPiedra)
        val btnPapel = findViewById<Button>(R.id.btnPapel)
        val btnTijera = findViewById<Button>(R.id.btnTijera)
        val btnReiniciar = findViewById<Button>(R.id.btnReiniciar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val tvEleccion = findViewById<TextView>(R.id.tvEleccion)

        val opciones = arrayOf("Piedra", "Papel", "Tijera")

        fun jugar(eleccionJugador: String) {
            val eleccionCPU = opciones[Random.nextInt(3)]
            val resultado = when {
                eleccionJugador == eleccionCPU -> "Empate!"
                eleccionJugador == "Piedra" && eleccionCPU == "Tijera" -> "Ganaste!"
                eleccionJugador == "Papel" && eleccionCPU == "Piedra" -> "Ganaste!"
                eleccionJugador == "Tijera" && eleccionCPU == "Papel" -> "Ganaste!"
                else -> "Perdiste!"
            }
            tvEleccion.text = "Tú: $eleccionJugador - CPU: $eleccionCPU"
            tvResultado.text = resultado
            btnReiniciar.visibility = Button.VISIBLE
        }

        fun reiniciar() {
            tvEleccion.text = "Elige una opción"
            tvResultado.text = ""
            btnReiniciar.visibility = Button.GONE
        }

        btnPiedra.setOnClickListener { jugar("Piedra") }
        btnPapel.setOnClickListener { jugar("Papel") }
        btnTijera.setOnClickListener { jugar("Tijera") }
        btnReiniciar.setOnClickListener { reiniciar() }
    }
}
