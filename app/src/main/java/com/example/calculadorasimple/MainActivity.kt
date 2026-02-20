package com.example.calculadorasimple

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    // 🔹 Constantes
    val SUMA = "+"
    val RESTA = "-"
    val MULTIPLICACION = "*"
    val DIVISION = "/"

    // 🔹 Variables
    var primerNumero: Double = Double.NaN
    var segundoNumero: Double = Double.NaN

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        val num1 = findViewById<EditText>(R.id.num1)
        val num2 = findViewById<EditText>(R.id.num2)
        val resultado = findViewById<EditText>(R.id.resultado)

        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val btnRestar = findViewById<Button>(R.id.btnRestar)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnDividir = findViewById<Button>(R.id.btnDividir)

        // Eventos
        btnSumar.setOnClickListener { calcular(SUMA, num1, num2, resultado) }
        btnRestar.setOnClickListener { calcular(RESTA, num1, num2, resultado) }
        btnMultiplicar.setOnClickListener { calcular(MULTIPLICACION, num1, num2, resultado) }
        btnDividir.setOnClickListener { calcular(DIVISION, num1, num2, resultado) }
    }

    private fun calcular(
        operacion: String,
        num1: EditText,
        num2: EditText,
        resultado: EditText
    ) {

        if (num1.text.isEmpty() || num2.text.isEmpty()) {
            Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show()
            return
        }

        primerNumero = num1.text.toString().toDouble()
        segundoNumero = num2.text.toString().toDouble()

        val res = when (operacion) {

            SUMA -> primerNumero + segundoNumero

            RESTA -> primerNumero - segundoNumero

            MULTIPLICACION -> primerNumero * segundoNumero

            DIVISION -> {
                if (segundoNumero == 0.0) {
                    Toast.makeText(this, "No se puede dividir entre 0", Toast.LENGTH_SHORT).show()
                    return
                }
                primerNumero / segundoNumero
            }

            else -> Double.NaN
        }

        resultado.setText(res.toString())
    }
}
