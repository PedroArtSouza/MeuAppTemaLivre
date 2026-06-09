package com.example.meuapptemalivre

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nome = findViewById<TextView>(R.id.nomeId)
        val idade = findViewById<TextView>(R.id.idadeId)
        val entregar = findViewById<Button>(R.id.bt_submitId)
        val mensagemFinal = findViewById<TextView>(R.id.mensagemId)

        entregar.setOnClickListener {
            mensagemFinal.text = "Ola $nome seu nome é $nome e você tem $idade anos de idade"
        }
    }
}