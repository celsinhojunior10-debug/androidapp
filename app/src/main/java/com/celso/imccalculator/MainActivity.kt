package com.celso.imccalculator

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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
    }

    fun calcularImc(view: View) {

        val textresultado = findViewById<TextView>(R.id.texResultado)
        val editPeso = findViewById<EditText>(R.id.editPeso)
        val editAltura = findViewById<EditText>(R.id.editAltura)
        val peso = editPeso.text.toString()
        val altura = editAltura.text.toString()

        // Validação
        if (peso.isEmpty() || altura.isEmpty()) {
            textresultado.text = "Preencha peso e altura."
            return
        }

        if (altura.isEmpty()) {
            editAltura.error = "Digite sua altura"
            return
        }

        // Conversão para número
        val pesoConvertido = peso.toDouble()
        val alturaConvertida = altura.toDouble()

        // Cálculo do IMC
        val resultadoImc = pesoConvertido / (alturaConvertida * alturaConvertida)

        val classificacao: String
        val recomendacao: String

        if (resultadoImc < 18.5) {
            classificacao = "Abaixo do peso"
            recomendacao = "Procure um profissional para orientação alimentar."
        } else if (resultadoImc < 25) {
            classificacao = "Peso normal"
            recomendacao = "Continue mantendo hábitos saudáveis."
        } else if (resultadoImc < 30) {
            classificacao = "Sobrepeso"
            recomendacao = "Procure manter alimentação equilibrada e atividade física."
        } else {
            classificacao = "Obesidade"
            recomendacao = "Procure orientação médica e nutricional."
        }

        textresultado.text =
            "Seu IMC é: %.1f\n\nClassificação: $classificacao\n\nRecomendação:\n$recomendacao"
                .format(resultadoImc)
    }
}
