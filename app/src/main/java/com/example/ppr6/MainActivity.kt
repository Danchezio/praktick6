package com.example.ppr6

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {
    private var lastTip = 0.0
    private var lastTotal = 0.0
    private var calculated = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<CheckBox>(R.id.cbRound).setOnCheckedChangeListener { _, _ ->
            if (calculated) calculate(false)
            else findViewById<TextView>(R.id.tvResult).text =
                if (findViewById<CheckBox>(R.id.cbRound).isChecked) "Итог будет округлён вверх" else ""
        }
    }

    private fun calculate(showError: Boolean): Boolean {
        val bill = findViewById<EditText>(R.id.etBill).text.toString().toDoubleOrNull()
        val percent = findViewById<EditText>(R.id.etPercent).text.toString().toDoubleOrNull()
        if (bill == null || bill <= 0 || percent == null || percent < 0 || percent > 100) {
            if (showError) Toast.makeText(this, "Некорректный ввод", Toast.LENGTH_SHORT).show()
            return false
        }
        lastTip = bill * percent / 100.0
        var total = bill + lastTip
        if (findViewById<CheckBox>(R.id.cbRound).isChecked) total = ceil(total)
        lastTotal = total
        calculated = true
        findViewById<TextView>(R.id.tvResult).text =
            "Чаевые: %.2f\nИтог: %.2f".format(lastTip, lastTotal)
        return true
    }

    fun onCalcClick(v: View) {
        calculate(true)
    }

    fun onNextClick(v: View) {
        if (!calculate(true)) return
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("tip", lastTip)
        intent.putExtra("total", lastTotal)
        intent.putExtra("rounded", findViewById<CheckBox>(R.id.cbRound).isChecked)
        startActivity(intent)
    }
}
