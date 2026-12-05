package com.example.praktick6

import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var lastArea = 0.0          // последний посчитанный результат
    private var isTriangle = false      // текущее состояние флажка

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)   // Подключаем XML-макет

        val cbTriangle = findViewById<CheckBox>(R.id.cbTriangle)
        // Дополнительное событие: смена состояния флажка
        cbTriangle.setOnCheckedChangeListener { _, isChecked ->
            isTriangle = isChecked
            //updateUiForShape()                   // меняем подсказку и иллюстрацию
            if (lastArea > 0) onCalculateClick(findViewById(R.id.btnCalculate))
            // пересчитываем, если результат уже показан
        }
    }

    // Обновляет надписи и картинку в зависимости от выбранной фигуры
    /*private fun updateUiForShape() {
        val kind = findViewById<TextView>(R.id.tvKindHint)
        val iv = findViewById<android.widget.ImageView>(R.id.ivShape)
        kind.text = if (isTriangle) getString(R.string.kind_triangle)
        else getString(R.string.kind_rect)
        iv.setImageResource(if (isTriangle) R.drawable.ic_shape_triangle
        else R.drawable.ic_shape_square)
    }*/

    // Обработка клика «Рассчитать» (имя задано в XML через android:onClick)
    fun onCalculateClick(view: View) {
        val etA = findViewById<EditText>(R.id.etSideA)
        val etB = findViewById<EditText>(R.id.etSideB)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val aText = etA.text.toString().trim()
        val bText = etB.text.toString().trim()

        // 1. Пустые поля
        if (aText.isEmpty() || bText.isEmpty()) {
            Toast.makeText(this, R.string.error_empty, Toast.LENGTH_SHORT).show()
            return
        }
        // 2. Нечисловые значения: безопасный парсинг без вылета
        val a = aText.toDoubleOrNull()
        val b = bText.toDoubleOrNull()
        if (a == null || b == null) {
            Toast.makeText(this, R.string.error_not_number, Toast.LENGTH_SHORT).show()
            return
        }
        // 3. Диапазон: стороны должны быть положительными
        if (a <= 0 || b <= 0) {
            Toast.makeText(this, R.string.error_range, Toast.LENGTH_SHORT).show()
            return
        }

        lastArea = calculateArea(a, b)  // один расчёт — одна функция
        // Форматирование результата через строковый ресурс с аргументом
        tvResult.text = getString(R.string.result_fmt, lastArea)
    }

    // Единая точка расчёта: прямоугольник a*b, треугольник a*b/2
    private fun calculateArea(a: Double, b: Double): Double =
        if (isTriangle) a * b / 2 else a * b

    fun onNextClick(view: View) {
        val figureName = if (isTriangle) getString(R.string.label_triangle_name)
        else getString(R.string.label_rect_name)
        val intent = android.content.Intent(this, AdditionalActivity::class.java)
        intent.putExtra(AdditionalActivity.EXTRA_FIGURE, figureName)  // название фигуры
        intent.putExtra(AdditionalActivity.EXTRA_AREA, lastArea)      // площадь (Double)
        startActivity(intent)
    }
}