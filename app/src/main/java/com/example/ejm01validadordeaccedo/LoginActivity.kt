package com.example.ejm01validadordeaccedo

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    private val viewModel: LoginViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        val etPass = findViewById<EditText>(R.id.etPassword)
        val btn = findViewById<Button>(R.id.btnEntrar)
        val tvRes = findViewById<TextView>(R.id.tvResultado)

        viewModel.resultado.observe(this){ mensaje->
            tvRes.text = mensaje
        }

        btn.setOnClickListener{
            viewModel.validarClave(etPass.text.toString())
        }
    }

}