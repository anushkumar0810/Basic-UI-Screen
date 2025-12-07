package com.example.basicuiscreen

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.basicuiscreen.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.loginBtn.setOnClickListener {

            val userName = binding.userNameEdt.text.toString().trim()
            val password = binding.passwordEdt.text.toString().trim()

            if (userName.isEmpty()) {
                binding.userNameEdt.error = "Username is required"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                binding.passwordEdt.error = "Password is required"
                return@setOnClickListener
            }

            val sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE)
            val savedUserName = sharedPreferences.getString("USERNAME", null)
            val savedPassword = sharedPreferences.getString("PASSWORD", null)

            if (savedUserName == null || savedPassword == null) {
                Toast.makeText(this, "No user found. Please sign up...!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (userName == savedUserName && password == savedPassword) {
                Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show()
                binding.userNameEdt.error = null
                binding.passwordEdt.error = null
                // Go to home screen
                startActivity(Intent(this, MainActivity::class.java))
                finish()

            } else {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show()
            }
        }

        binding.switchSignupBtn.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

    }
}