package com.example.calculatrice

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var result: TextView
    private var expression = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        result = findViewById(R.id.tvResult)

        val buttons = listOf(
            R.id.b0, R.id.b1, R.id.b2, R.id.b3,
            R.id.b4, R.id.b5, R.id.b6,
            R.id.b7, R.id.b8, R.id.b9,
            R.id.bPlus
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener {
                val text = (it as Button).text.toString()
                expression += text
                result.text = expression
            }
        }

        findViewById<Button>(R.id.bC).setOnClickListener {
            expression = ""
            result.text = "0"
        }

        findViewById<Button>(R.id.bEq).setOnClickListener {
            try {
                val res = eval(expression)
                result.text = res
                expression = res
            } catch (e: Exception) {
                result.text = "Error"
            }
        }
    }

    private fun eval(expr: String): String {
        return javax.script.ScriptEngineManager()
            .getEngineByName("rhino")
            .eval(expr).toString()
    }
}
