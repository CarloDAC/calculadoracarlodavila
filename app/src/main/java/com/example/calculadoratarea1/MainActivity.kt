package com.example.calculadoratarea1

import android.os.Bundle
import android.service.autofill.OnClickAction
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
        private var erroractivo: Boolean = false
        private var primernum: Double = 0.0
        private var operaciones: String = ""
        override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val porcentaj=findViewById<Button>(R.id.porcentaje)
        val numero0=findViewById<Button>(R.id.num0)
        val punto=findViewById<Button>(R.id.decimal)
        val resultado=findViewById<TextView>(R.id.resultados)
        val igual=findViewById<Button>(R.id.resultado)
        val numero1=findViewById<Button>(R.id.num1)
        val numero2=findViewById<Button>(R.id.num2)
        val numero3=findViewById<Button>(R.id.num3)
        val numero4=findViewById<Button>(R.id.num4)
        val numero5=findViewById<Button>(R.id.num5)
        val numero6=findViewById<Button>(R.id.num6)
        val numero7=findViewById<Button>(R.id.num7)
        val numero8=findViewById<Button>(R.id.num8)
        val numero9=findViewById<Button>(R.id.num9)
        val sum=findViewById<Button>(R.id.sumar)
        val resta=findViewById<Button>(R.id.restar)
        val multiplicar=findViewById<Button>(R.id.multiplicar)
        val division=findViewById<Button>(R.id.division)
        val ac=findViewById<Button>(R.id.AC)
        val borrar=findViewById<Button>(R.id.Borraruno)
            val cambiarSigno = findViewById<Button>(R.id.cambiarSigno)
        resultado.text="0"
            sum.setOnClickListener {
                if (erroractivo) return@setOnClickListener
                val numeroActual = resultado.text.toString().toDoubleOrNull() ?: 0.0
                if (operaciones.isNotEmpty()) {
                    primernum = calcularParcial(primernum, numeroActual, operaciones, resultado)
                } else {
                    primernum = numeroActual
                }
                operaciones = "sum"
                resultado.text = "0"
            }

            resta.setOnClickListener {
                if (erroractivo) return@setOnClickListener
                val numeroActual = resultado.text.toString().toDoubleOrNull() ?: 0.0
                if (operaciones.isNotEmpty()) {
                    primernum = calcularParcial(primernum, numeroActual, operaciones, resultado)
                } else {
                    primernum = numeroActual
                }
                operaciones = "resta"
                resultado.text = "0"
            }

            multiplicar.setOnClickListener {
                if (erroractivo) return@setOnClickListener
                val numeroActual = resultado.text.toString().toDoubleOrNull() ?: 0.0
                if (operaciones.isNotEmpty()) {
                    primernum = calcularParcial(primernum, numeroActual, operaciones, resultado)
                } else {
                    primernum = numeroActual
                }
                operaciones = "multiplicar"
                resultado.text = "0"
            }

            division.setOnClickListener {
                if (erroractivo) return@setOnClickListener
                val numeroActual = resultado.text.toString().toDoubleOrNull() ?: 0.0
                if (operaciones.isNotEmpty()) {
                    primernum = calcularParcial(primernum, numeroActual, operaciones, resultado)
                } else {
                    primernum = numeroActual
                }
                operaciones = "division"
                resultado.text = "0"
            }

            igual.setOnClickListener {
                if (erroractivo) return@setOnClickListener
                val numeroActual = resultado.text.toString().toDoubleOrNull() ?: 0.0
                primernum = calcularParcial(primernum, numeroActual, operaciones, resultado)
                if (!erroractivo) {
                    resultado.text = if (primernum % 1.0 == 0.0) primernum.toInt().toString() else primernum.toString()
                }
                operaciones = ""
            }
            cambiarSigno.setOnClickListener {
                if (erroractivo) return@setOnClickListener
                val texto = resultado.text.toString()
                if (texto != "0" && texto.isNotEmpty()) {
                    if (texto.startsWith("-")) {
                        resultado.text = texto.substring(1)
                    } else {
                        resultado.text = "-$texto"
                    }
                }
            }
            ac.setOnClickListener {
                resultado.text = "0"
                operaciones = ""
                erroractivo = false
            }
        borrar.setOnClickListener {
            borrarOne(resultado)
        }

        numero1.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "1"
            } else {
                resultado.text = texto + "1"
            }
        }
        numero2.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "2"
            } else {
                resultado.text = texto + "2"
            }
        }
        numero3.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "3"
            } else {
                resultado.text = texto + "3"
            }
        }
        numero4.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "4"
            } else {
                resultado.text = texto + "4"
            }
        }
        numero5.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "5"
            } else {
                resultado.text = texto + "5"
            }
        }
        numero6.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "6"
            } else {
                resultado.text = texto + "6"
            }
        }
        numero7.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "7"
            } else {
                resultado.text = texto + "7"
            }
        }
        numero8.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "8"
            } else {
                resultado.text = texto + "8"
            }
        }
        numero9.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "9"
            } else {
                resultado.text = texto + "9"
            }
        }
        numero0.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (texto != "0") {
                resultado.text = texto + "0"
            }
        }
        punto.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val texto = resultado.text.toString()
            if (!texto.contains(".")) {
                if (texto == "0") {
                    resultado.text = "0."
                } else {
                    resultado.text = texto + "."
                }
            }
        }
        porcentaj.setOnClickListener {
            if (erroractivo) return@setOnClickListener
            val numero = resultado.text.toString().toDoubleOrNull() ?: 0.0
            val porcentaje = numero / 100
            resultado.text = if (porcentaje % 1.0 == 0.0) {
                porcentaje.toInt().toString()
            } else {
                porcentaje.toString()
            }
        }
    }

    fun calcularParcial(numero1: Double, numero2: Double, operacion: String, resultado: TextView): Double {
        if (operacion.isEmpty()) {
            erroractivo = true
            resultado.text = "Error: Sin operación"
            return numero1
        }
        return when (operacion) {
            "sum" -> numero1 + numero2
            "resta" -> numero1 - numero2
            "multiplicar" -> numero1 * numero2
            "division" -> {
                if (numero2 != 0.0) {
                    numero1 / numero2
                } else {
                    erroractivo = true
                    resultado.text = "Error: División por cero"
                    numero1
                }
            }
            else -> {
                erroractivo = true
                resultado.text = "Error: Operación inválida"
                numero1
            }
        }
    }
    private fun borrarOne(textResultado: TextView) {
    val texto = textResultado.text.toString()
    if (texto.isNotEmpty() && texto != "0") {
        textResultado.text = texto.substring(0, texto.length - 1)
    }
    if (textResultado.text.isEmpty()) {
        textResultado.text = "Error: no hay numeros"
        erroractivo=true
    }
    }
}
