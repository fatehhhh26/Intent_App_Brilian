package com.example.intentapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_ADDRESS = "extra_address"
    }

    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val name = data?.getStringExtra(EXTRA_NAME)
            val address = data?.getStringExtra(EXTRA_ADDRESS)
            binding.txtName.text = "$name beralamat di $address"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_NAME)
        binding.txtName.text = "Halo, $name!"

        binding.btnToThirdActivity.setOnClickListener {
            val intent = Intent(this, ThirdActivity::class.java).apply {
                putExtra(EXTRA_NAME, name)
            }
            launcher.launch(intent)
            binding.btnToProfile.setOnClickListener {
                val name = binding.txtName.text.toString().substringAfter("Halo, ")
                val address = if (binding.txtName.text.contains("beralamat di")) {
                    binding.txtName.text.toString().substringAfter("beralamat di ")
                } else {
                    "Belum ada alamat"
                }

                val intent = Intent(this, ProfileActivity::class.java).apply {
                    putExtra(EXTRA_NAME, name)
                    putExtra(EXTRA_ADDRESS, address)
                }
                startActivity(intent)
            }

        }
    }
}
