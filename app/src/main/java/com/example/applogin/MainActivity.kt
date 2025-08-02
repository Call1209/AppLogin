package com.example.applogin

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Toast
import android.view.animation.AnimationUtils

class MainActivity : AppCompatActivity() {

    private lateinit var etUsuario: EditText
    private lateinit var etContrasena: EditText
    private lateinit var cbRecordarme: CheckBox
    private lateinit var btnLogin: Button
    private val PREFS_NAME = "LoginPrefs"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Coincidir con los IDs del XML
        etUsuario = findViewById(R.id.usuario)
        etContrasena = findViewById(R.id.contrasena)
        cbRecordarme = findViewById(R.id.recordarme)
        btnLogin = findViewById(R.id.btnLogin)

        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val savedUsuario = prefs.getString("usuario", "")
        etUsuario.setText(savedUsuario)

        if (intent.getBooleanExtra("clearFields", false)) {
            etUsuario.text.clear()
            etContrasena.text.clear()
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
        }

        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        etUsuario.startAnimation(fadeIn)
        etContrasena.startAnimation(fadeIn)
        cbRecordarme.startAnimation(fadeIn)
        btnLogin.startAnimation(fadeIn)

        btnLogin.setOnClickListener {
            val usuario = etUsuario.text.toString()
            val contrasena = etContrasena.text.toString()

            if (usuario.isEmpty() || contrasena.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                if (cbRecordarme.isChecked) {
                    prefs.edit().putString("usuario", usuario).apply()
                } else {
                    prefs.edit().remove("usuario").apply()
                }

                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra("usuario", usuario)
                startActivity(intent)
                finish()
            }
        }
    }
}