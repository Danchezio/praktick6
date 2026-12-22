package com.example.pr_morozov

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.pr_morozov.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var count = 0

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val answer = result.data?.getIntExtra(SecondActivity.EXTRA_ANSWER, -1) ?: -1
            binding.tvStatus.text = getString(R.string.answer_received, answer)
        } else {
            binding.tvStatus.text = getString(R.string.answer_none)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        updateCounter()

        binding.switchHint.setOnCheckedChangeListener { _, isChecked ->
            binding.tvHint.text = getString(
                if (isChecked) R.string.hint_on else R.string.hint_off
            )
        }
    }

    fun onCounterClick(view: View) {
        when (view.id) {
            R.id.btnPlus -> {
                count++
                updateCounter()
            }
            R.id.btnMinus -> {
                if (count > 0) {
                    count--
                    updateCounter()
                } else {
                    Toast.makeText(this, R.string.error_negative, Toast.LENGTH_SHORT).show()
                }
            }
            R.id.btnReset -> {
                count = 0
                updateCounter()
            }
        }
    }

    fun onFinishClick(view: View) {
        binding.tvResult.text = getString(R.string.result_format, count)
    }

    fun onNextClick(view: View) {
        val intent = Intent(this, SecondActivity::class.java).apply {
            putExtra(SecondActivity.EXTRA_TOTAL, count)
        }
        launcher.launch(intent)
    }

    private fun updateCounter() {
        binding.tvCounter.text = getString(R.string.counter_format, count)
    }
}