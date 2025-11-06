package id.ac.stmiklombok.linpunya_uts

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etInput = findViewById<EditText>(R.id.etInput)
        val rbToCelsius = findViewById<RadioButton>(R.id.rbToCelsius)
        val rbToFahrenheit = findViewById<RadioButton>(R.id.rbToFahrenheit)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvFormula = findViewById<TextView>(R.id.tvFormula)

        btnConvert.setOnClickListener {
            val input = etInput.text.toString()

            if (input.isEmpty()) {
                Toast.makeText(this, "Masukkan nilai suhu dulu ya!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val value = input.toDouble()
            var resultText = ""
            var formulaText = ""

            if (rbToCelsius.isChecked) {
                val celsius = (value - 32) * 5 / 9
                formulaText = "Rumus: ($value - 32) × 5 ÷ 9 = ${"%.2f".format(celsius)} °C"
                resultText = String.format("%.2f °F = %.2f °C", value, celsius)
            } else if (rbToFahrenheit.isChecked) {
                val fahrenheit = (value * 9 / 5) + 32
                formulaText = "Rumus: ($value × 9 ÷ 5) + 32 = ${"%.2f".format(fahrenheit)} °F"
                resultText = String.format("%.2f °C = %.2f °F", value, fahrenheit)
            }

            tvFormula.text = formulaText
            tvResult.text = resultText
        }

        btnReset.setOnClickListener {
            etInput.text.clear()
            rbToCelsius.isChecked = true
            tvResult.text = "Hasil akan muncul di sini"
            tvFormula.text = ""
            Toast.makeText(this, "Form berhasil di-reset ✅", Toast.LENGTH_SHORT).show()
        }
    }
}
