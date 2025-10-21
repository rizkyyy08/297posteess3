package com.rizky.a297post3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rizky.a297post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.etFullName.text.toString()
            val username = binding.etUsername.text.toString()
            val age = binding.etAge.text.toString()
            val email = binding.etEmail.text.toString()
            val gender = when {
                binding.rbMale.isChecked -> "Laki-laki"
                binding.rbFemale.isChecked -> "Perempuan"
                else -> "Tidak diketahui"
            }

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("fullName", fullName)
                putExtra("username", username)
                putExtra("age", age)
                putExtra("email", email)
                putExtra("gender", gender)
            }
            startActivity(intent)
        }
    }
}
