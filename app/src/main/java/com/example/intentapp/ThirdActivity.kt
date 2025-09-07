package com.example.intentapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityThirdBinding

class ThirdActivity : AppCompatActivity() {

    private lateinit var binding: ActivityThirdBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(SecondActivity.EXTRA_NAME)

        binding.btnSubmit.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra(SecondActivity.EXTRA_NAME, name)
                putExtra(SecondActivity.EXTRA_ADDRESS, binding.edtAddress.text.toString())
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
