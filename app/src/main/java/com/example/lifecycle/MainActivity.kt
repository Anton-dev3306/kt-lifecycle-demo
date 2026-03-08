package com.example.lifecycle

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var txtlifecycle: TextView

    private fun mostrarEvento(evento: String){
        txtlifecycle.append(evento + "\n")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtlifecycle = findViewById(R.id.txtlifecycle)

        mostrarEvento("onCreate() Ejecutado")
    }

    override fun onStart() {
        super.onStart()
        mostrarEvento("onStart() Ejecutado")
    }

    override fun onPause() {
        super.onPause()
        mostrarEvento("onPause() Ejecutado")
    }

    override fun onStop() {
        super.onStop()
        mostrarEvento("onStop() Ejecutado")
    }

    override fun onResume() {
        super.onResume()
        mostrarEvento("onResume() Ejecutado")
    }

    override fun onRestart() {
        super.onRestart()
        mostrarEvento("onRestart() Ejecutado")
    }

    override fun onDestroy() {
        super.onDestroy()
        mostrarEvento("onDestroy() Ejecutado")
    }
}