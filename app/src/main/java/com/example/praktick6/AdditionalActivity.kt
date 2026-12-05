package com.example.praktick6

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdditionalActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_FIGURE = "extra_figure"  // ключ для названия фигуры
        const val EXTRA_AREA = "extra_area"      // ключ для площади
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_additional)

        // Читаем данные: ключи — те же константы, что при отправке
        val figure = intent.getStringExtra(EXTRA_FIGURE) ?: "—"
        val area = intent.getDoubleExtra(EXTRA_AREA, 0.0) // вторым параметром — значение по умолчанию

        findViewById<TextView>(R.id.tvFigure).text = getString(R.string.figure_fmt, figure)
        findViewById<TextView>(R.id.tvArea).text = getString(R.string.area_fmt, area)
    }

    // Кнопка «Назад»: снимает экран со стека, пользователь вернётся на экран 1
    fun onBackClick(view: View) {
        finish()
    }
}