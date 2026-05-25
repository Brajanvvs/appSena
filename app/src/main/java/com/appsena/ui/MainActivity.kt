package com.appsena.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.appsena.data.GameEngine
import com.appsena.model.GameChoice
import com.appsena.R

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

        fun jugar(eleccionJugador: GameChoice) {
            val eleccionCPU = GameEngine.randomChoice()
            val resultado = GameEngine.evaluate(eleccionJugador, eleccionCPU)
            tvEleccion.text = "Tú: ${eleccionJugador.displayName} - CPU: ${eleccionCPU.displayName}"
            tvResultado.text = GameEngine.resultMessage(resultado)
            btnReiniciar.visibility = Button.VISIBLE
        }

        fun reiniciar() {
            tvEleccion.text = "Elige una opción"
            tvResultado.text = ""
            btnReiniciar.visibility = Button.GONE
        }

        btnPiedra.setOnClickListener { jugar(GameChoice.PIEDRA) }
        btnPapel.setOnClickListener { jugar(GameChoice.PAPEL) }
        btnTijera.setOnClickListener { jugar(GameChoice.TIJERA) }
        btnReiniciar.setOnClickListener { reiniciar() }
    }
}
