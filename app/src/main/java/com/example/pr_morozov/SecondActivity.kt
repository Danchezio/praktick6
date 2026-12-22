package com.example.pr_morozov

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.pr_morozov.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TOTAL = "extra_total"
        const val EXTRA_ANSWER = "extra_answer"
    }

    private lateinit var binding: ActivitySecondBinding
    private var total = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        total = intent.getIntExtra(EXTRA_TOTAL, 0)
        binding.tvTotal.text = getString(R.string.total_format, total)
    }

    fun onConfirmClick(view: View) {
        val data = Intent().apply {
            putExtra(EXTRA_ANSWER, total)
        }
        setResult(RESULT_OK, data)
        finish()
    }

    fun onBackClick(view: View) {
        finish()
    }
}