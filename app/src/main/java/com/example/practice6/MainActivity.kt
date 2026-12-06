package com.example.practice6

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etA: EditText
    private lateinit var etB: EditText
    private lateinit var checkTriangle: CheckBox
    private lateinit var tvA: TextView
    private lateinit var tvB: TextView
    private lateinit var tvResult: TextView
    private lateinit var imgFigure: ImageView

    private var calculatedArea: Double? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим элементы экрана
        etA = findViewById(R.id.etA)
        etB = findViewById(R.id.etB)
        checkTriangle = findViewById(R.id.checkTriangle)
        tvA = findViewById(R.id.tvA)
        tvB = findViewById(R.id.tvB)
        tvResult = findViewById(R.id.tvResult)
        imgFigure = findViewById(R.id.imgFigure)

        // Обрабатываем переключение флажка
        checkTriangle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                tvA.text = getString(R.string.label_base)
                tvB.text = getString(R.string.label_height)
                imgFigure.setImageResource(R.drawable.ic_triangle)
            } else {
                tvA.text = getString(R.string.label_length)
                tvB.text = getString(R.string.label_width)
                imgFigure.setImageResource(R.drawable.ic_rectangle)
            }

            tvResult.text = ""
            calculatedArea = null
        }
    }

    // Рассчитываем площадь фигуры
    fun onCalculateClick(view: View) {
        val a = etA.text.toString().toDoubleOrNull()
        val b = etB.text.toString().toDoubleOrNull()

        // Проверяем правильность введённых значений
        if (a == null || b == null || a <= 0 || b <= 0) {
            Toast.makeText(this, R.string.error_input, Toast.LENGTH_SHORT).show()
            return
        }

        // Вычисляем площадь
        val area = if (checkTriangle.isChecked) {
            a * b / 2
        } else {
            a * b
        }

        calculatedArea = area

        // Выводим результат
        tvResult.text = getString(R.string.result_format, area)
    }

    // Переходим на второй экран
    fun onNextClick(view: View) {
        if (calculatedArea == null) {
            Toast.makeText(this, R.string.error_calculate, Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(this, SecondActivity::class.java)

        val figureName = if (checkTriangle.isChecked) {
            getString(R.string.figure_triangle)
        } else {
            getString(R.string.figure_rectangle)
        }

        intent.putExtra("figureName", figureName)
        intent.putExtra("area", calculatedArea!!)

        startActivity(intent)
    }
}
