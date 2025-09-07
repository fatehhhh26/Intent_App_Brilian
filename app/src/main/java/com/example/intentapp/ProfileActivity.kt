package com.example.intentapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari Intent
        val name = intent.getStringExtra(SecondActivity.EXTRA_NAME)
        val address = intent.getStringExtra(SecondActivity.EXTRA_ADDRESS)

        // Set data ke UI
        binding.txtProfileName.text = name
        binding.txtProfileAddress.text = address
        binding.txtProfileDesc.text = "Halo, saya $name. Saat ini saya tinggal di $address.\n" +
                "Saya adalah seorang mahasiswa TRPL UGM dengan minat di bidang Web Dev, Software Engineer, dan Data Science."

        // Foto profil (pakai drawable profile.png/jpg di folder res/drawable)
        binding.imgProfile.setImageResource(R.drawable.profile)
    }
}
