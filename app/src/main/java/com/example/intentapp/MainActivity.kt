package com.example.intentapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        const val EXTRA_NAME = "extra_name"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnToSecondActivity.setOnClickListener {
            val name = binding.edtName.text.toString().trim()
            if (name.isNotEmpty()) {
                val intent = Intent(this, SecondActivity::class.java).apply {
                    putExtra(EXTRA_NAME, name)
                }
                startActivity(intent)
            } else {
                binding.edtName.error = "Nama wajib diisi!"
            }
        }
    }
}
