package com.example.pr_sattarova;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    // Поля ввода и вывода (связь через findViewById — по варианту 22)
    private View rootLayout;
    private EditText etDistance, etConsumption, etPrice;
    private TextView tvResult;

    // Рассчитанные значения, чтобы передать на второй экран
    private double lastLiters = 0.0;
    private double lastCost = 0.0;
    private boolean isCalculated = false;

    // «Получатель ответа» со второго экрана (регистрация ДО onCreate — как поле класса)
    private final ActivityResultLauncher<Intent> secondLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        // Если второй экран вернул RESULT_OK и данные есть
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            String answer = result.getData()
                                    .getStringExtra(SecondActivity.EXTRA_ANSWER);
                            showSnackbar("Ответ с экрана 2: " + answer);
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим элементы по id
        rootLayout = findViewById(R.id.rootLayout);
        etDistance = findViewById(R.id.etDistance);
        etConsumption = findViewById(R.id.etConsumption);
        etPrice = findViewById(R.id.etPrice);
        tvResult = findViewById(R.id.tvResult);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnNext = findViewById(R.id.btnNext);

        // Обработчики кликов
        btnCalculate.setOnClickListener(v -> onCalculate());
        btnNext.setOnClickListener(v -> onNext());

        // Дополнительное событие варианта 22: OnFocusChangeListener
        // При уходе фокуса поле проверяется, ошибка показывается через setError
        View.OnFocusChangeListener focusChecker = (v, hasFocus) -> {
            if (!hasFocus) {
                int msg = fieldErrorRes(v.getId());
                checkPositive((EditText) v, msg);
            }
        };
        etDistance.setOnFocusChangeListener(focusChecker);
        etConsumption.setOnFocusChangeListener(focusChecker);
        etPrice.setOnFocusChangeListener(focusChecker);
    }

    // Возвращает id строки ошибки по id поля (без дублирования)
    private int fieldErrorRes(int viewId) {
        if (viewId == R.id.etDistance) return R.string.err_distance;
        if (viewId == R.id.etConsumption) return R.string.err_consumption;
        return R.string.err_price;
    }

    // Проверка одного поля: число и > 0. Возвращает true, если всё ок
    private boolean checkPositive(EditText field, int errMsg) {
        String text = field.getText().toString().trim();
        if (text.isEmpty()) {
            field.setError(getString(R.string.err_empty_fields));
            return false;
        }
        try {
            double value = Double.parseDouble(text);
            if (value <= 0) {
                field.setError(getString(errMsg));
                return false;
            }
            field.setError(null); // снимаем ошибку
            return true;
        } catch (NumberFormatException e) {
            field.setError(getString(errMsg));
            return false;
        }
    }

    // Кнопка «Рассчитать»: валидация + расчёт + вывод с plurals
    private void onCalculate() {
        boolean ok = true;
        ok &= checkPositive(etDistance, R.string.err_distance);
        ok &= checkPositive(etConsumption, R.string.err_consumption);
        ok &= checkPositive(etPrice, R.string.err_price);
        if (!ok) {
            showSnackbar(getString(R.string.err_empty_fields));
            return;
        }

        double distance = Double.parseDouble(etDistance.getText().toString().trim());
        double consumption = Double.parseDouble(etConsumption.getText().toString().trim());
        double price = Double.parseDouble(etPrice.getText().toString().trim());

        // Логика варианта 22
        lastLiters = distance * consumption / 100.0;
        lastCost = lastLiters * price;
        isCalculated = true;

        // Вывод результата со склонением через plurals
        tvResult.setText(getString(R.string.result_liters, formatLiters(lastLiters))
                + "\n" + getString(R.string.result_cost, formatRubles(lastCost)));
    }

    // Склонение «литр/литра/литров» (округляем до целого для выбора формы)
    private String formatLiters(double liters) {
        int whole = (int) Math.round(liters);
        return getResources().getQuantityString(R.plurals.liters, whole, whole);
    }

    // Склонение «рубль/рубля/рублей»
    private String formatRubles(double rubles) {
        int whole = (int) Math.round(rubles);
        return getResources().getQuantityString(R.plurals.rubles, whole, whole);
    }

    // Кнопка «Далее»: явный Intent + запуск через launcher (чтобы получить ответ)
    private void onNext() {
        if (!isCalculated) {
            showSnackbar(getString(R.string.err_not_calculated));
            return;
        }
        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra(SecondActivity.EXTRA_LITERS, lastLiters);
        intent.putExtra(SecondActivity.EXTRA_COST, lastCost);
        secondLauncher.launch(intent);
    }

    // Единый способ показать ошибку/сообщение — Snackbar (по варианту 22)
    private void showSnackbar(String message) {
        Snackbar.make(rootLayout, message, Snackbar.LENGTH_SHORT).show();
    }
}