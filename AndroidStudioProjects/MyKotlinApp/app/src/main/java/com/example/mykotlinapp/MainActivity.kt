package com.example.mykotlinapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var btnAdd: Button
    lateinit var btnSub: Button
    lateinit var btnMultiply: Button
    lateinit var btnDivision: Button
    lateinit var btnPower: Button // Botão para média aritmética
    lateinit var btnClear: Button
    lateinit var etA: EditText
    lateinit var etB: EditText
    lateinit var resultTv: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnAdd = findViewById(R.id.btn_add)
        btnSub = findViewById(R.id.btn_subtraction)
        btnMultiply = findViewById(R.id.btn_multiplication)
        btnDivision = findViewById(R.id.btn_division)
        btnPower = findViewById(R.id.btn_power)
        btnClear = findViewById(R.id.btn_clear)

        etA = findViewById(R.id.et_a)
        etB = findViewById(R.id.et_b)
        resultTv = findViewById(R.id.result_tv)

        btnAdd.setOnClickListener(this)
        btnSub.setOnClickListener(this)
        btnMultiply.setOnClickListener(this)
        btnDivision.setOnClickListener(this)
        btnPower.setOnClickListener(this)
        btnClear.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btn_clear -> {
                etA.text.clear()
                etB.text.clear()
                resultTv.text = ""
                return
            }
        }

        val a = etA.text.toString().toDoubleOrNull()
        val b = etB.text.toString().toDoubleOrNull()

        if (a == null || b == null) {
            resultTv.text = "Por favor, insira números válidos"
            return
        }

        val result = when (v?.id) {
            R.id.btn_add -> a + b
            R.id.btn_subtraction -> a - b
            R.id.btn_multiplication -> a * b
            R.id.btn_division -> {
                if (b == 0.0) {
                    resultTv.text = "Erro: Divisão por zero"
                    return
                } else {
                    a / b
                }
            }
            R.id.btn_power -> (a + b) / 2 // Média aritmética dos dois valores
            else -> 0.0
        }

        resultTv.text = "Resultado é: $result"
    }
}
