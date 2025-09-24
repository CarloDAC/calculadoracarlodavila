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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var primernum: Double=0.0
        var operacioncambio: String=""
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
        resultado.text="0"
        var operaciones:String=""
        sum.setOnClickListener {
            if (operaciones.isEmpty()) {
                primernum = resultado.text.toString().toDoubleOrNull() ?: 0.0
                operaciones = "sum"
                resultado.text = "0"
            } else {
                operaciones = "sum"
            }
        }
        resta.setOnClickListener {
            if (operaciones.isEmpty()) {
                primernum = resultado.text.toString().toDoubleOrNull() ?: 0.0
                operaciones = "resta"
                resultado.text = "0"
            } else {
                operaciones = "resta"
            }
        }
        multiplicar.setOnClickListener {
            if (operaciones.isEmpty()) {
                primernum = resultado.text.toString().toDoubleOrNull() ?: 0.0
                operaciones = "multiplicar"
                resultado.text = "0"
            } else {
                operaciones = "multiplicar"
            }
        }
        division.setOnClickListener {
            if (operaciones.isEmpty()) {
                primernum = resultado.text.toString().toDoubleOrNull() ?: 0.0
                operaciones = "division"
                resultado.text = "0"
            } else {
                operaciones = "division"
            }
        }

        igual.setOnClickListener {
            val segundoNumero = resultado.text.toString().toDoubleOrNull() ?: 0.0
            calcular(resultado, primernum, segundoNumero, operaciones)
            operaciones=""
        }
        ac.setOnClickListener {
            resultado.text = "0"
            operaciones=""
        }
        borrar.setOnClickListener {
            borrarOne(resultado)
        }

        numero1.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "1"
            } else {
                resultado.text = texto + "1"
            }
        }
        numero2.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "2"
            } else {
                resultado.text = texto + "2"
            }
        }
        numero3.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "3"
            } else {
                resultado.text = texto + "3"
            }
        }
        numero4.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "4"
            } else {
                resultado.text = texto + "4"
            }
        }
        numero5.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "5"
            } else {
                resultado.text = texto + "5"
            }
        }
        numero6.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "6"
            } else {
                resultado.text = texto + "6"
            }
        }
        numero7.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "7"
            } else {
                resultado.text = texto + "7"
            }
        }
        numero8.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "8"
            } else {
                resultado.text = texto + "8"
            }
        }
        numero9.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto == "0") {
                resultado.text = "9"
            } else {
                resultado.text = texto + "9"
            }
        }
        numero0.setOnClickListener {
            val texto = resultado.text.toString()
            if (texto != "0") {
                resultado.text = texto + "0"
            }
        }
        punto.setOnClickListener {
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
            val numero = resultado.text.toString().toDoubleOrNull() ?: 0.0
            val porcentaje = numero / 100
            resultado.text = if (porcentaje % 1.0 == 0.0) {
                porcentaje.toInt().toString()
            } else {
                porcentaje.toString()
            }
        }
    }

    fun calcular(textResultado: TextView, numero1: Double, numero2: Double, operacion: String) {
        if (operacion == "") {
           if (textResultado.text == "Error: no hay operación") textResultado.text="0"
        } else {
            val resultado = when (operacion) {
                "sum" -> numero1 + numero2
                "resta" -> numero1 - numero2
                "multiplicar" -> numero1 * numero2
                "division" -> {
                    if (numero2 != 0.0) numero1 / numero2
                    else {
                        if (textResultado.text == "Error: División por 0") textResultado.text="0"
                        return
                    }
                }
                else -> {
                    if (textResultado.text == "Operación inválida") textResultado.text="0"
                    return
                }
            }
            textResultado.text = if (resultado % 1.0 == 0.0) {
                resultado.toInt().toString()
            } else {
                resultado.toString()
            }
        }
    }
private fun borrarOne(textResultado: TextView) {
    val texto = textResultado.text.toString()
    if (texto.isNotEmpty() && texto != "0") {
        textResultado.text = texto.substring(0, texto.length - 1)
    }
    if (textResultado.text.isEmpty()) {
        if(textResultado.text == "Error: no hay numeros") textResultado.text="0"
    }
    }
}
