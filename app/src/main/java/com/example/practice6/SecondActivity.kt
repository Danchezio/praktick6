package com.example.practice6

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Находим элементы экрана
        val tvFigureName = findViewById<TextView>(R.id.tvFigureName)
        val tvSecondArea = findViewById<TextView>(R.id.tvSecondArea)
        val imgSecondFigure = findViewById<ImageView>(R.id.imgSecondFigure)

        // Получаем данные с первого экрана
        val figureName = intent.getStringExtra("figureName")
            ?: getString(R.string.figure_default)
        val area = intent.getDoubleExtra("area", 0.0)

        // Выводим название фигуры и площадь
        tvFigureName.text = getString(R.string.figure_format, figureName)
        tvSecondArea.text = getString(R.string.area_format, area)

        // Выбираем изображение
        if (figureName == getString(R.string.figure_triangle)) {
            imgSecondFigure.setImageResource(R.drawable.ic_triangle)
        } else {
            imgSecondFigure.setImageResource(R.drawable.ic_rectangle)
        }
    }

    // Возвращаемся на первый экран
    fun onBackClick(view: View) {
        finish()
    }
}
