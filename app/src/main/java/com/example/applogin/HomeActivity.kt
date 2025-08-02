package com.example.applogin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var tvBienvenida: TextView
    private lateinit var btnVolverLogin: Button
    private lateinit var btnCerrarApp: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        tvBienvenida = findViewById(R.id.tvBienvenida)
        btnVolverLogin = findViewById(R.id.btnVolverLogin)
        btnCerrarApp = findViewById(R.id.btnCerrarApp)

        val usuario = intent.getStringExtra("usuario") ?: "Usuario"
        tvBienvenida.text = "Bienvenido, $usuario"

        btnVolverLogin.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Confirmación")
                .setMessage("¿Quiere volver al login?")
                .setIcon(R.drawable.interrogacion)
                .setPositiveButton("Sí") { _, _ ->
                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra("clearFields", true)
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("No", null)
                .show()
        }

        btnCerrarApp.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Confirmación")
                .setMessage("¿Desea salir de la app?")
                .setIcon(R.drawable.alerta)
                .setPositiveButton("Sí") { _, _ ->
                    finishAffinity()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}