package com.example.ppr6

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        val tip = intent.getDoubleExtra("tip", 0.0)
        val total = intent.getDoubleExtra("total", 0.0)
        val rounded = intent.getBooleanExtra("rounded", false)
        findViewById<TextView>(R.id.tvSummary).text =
            "Чаевые: %.2f\nИтог: %.2f\nОкруглено: %s".format(tip, total, if (rounded) "да" else "нет")
    }

    fun onBackClick(v: View) {
        finish()
    }
}
