package com.example.pr_sattarova;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    // Ключи-константы (общие для обоих экранов, чтобы не ошибиться в строке)
    public static final String EXTRA_LITERS = "extra_liters";
    public static final String EXTRA_COST = "extra_cost";
    public static final String EXTRA_ANSWER = "extra_answer";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvLiters = findViewById(R.id.tvLiters);
        TextView tvCost = findViewById(R.id.tvCost);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnConfirm = findViewById(R.id.btnConfirm);

        // Получаем данные с первого экрана (тип Double — как в варианте)
        double liters = getIntent().getDoubleExtra(EXTRA_LITERS, 0.0);
        double cost = getIntent().getDoubleExtra(EXTRA_COST, 0.0);

        // Показываем со склонением через plurals
        int litersWhole = (int) Math.round(liters);
        int costWhole = (int) Math.round(cost);
        String litersStr = getResources().getQuantityString(R.plurals.liters, litersWhole, litersWhole);
        String costStr = getResources().getQuantityString(R.plurals.rubles, costWhole, costWhole);

        tvLiters.setText(getString(R.string.result_liters, litersStr));
        tvCost.setText(getString(R.string.result_cost, costStr));

        // Кнопка «Назад» — просто закрываем экран (finish), без результата
        btnBack.setOnClickListener(v -> finish());

        // Кнопка «Подтвердить» — возвращаем результат первому экрану
        btnConfirm.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra(EXTRA_ANSWER, getString(R.string.answer_text));
            setResult(RESULT_OK, data);
            finish();
        });
    }
}