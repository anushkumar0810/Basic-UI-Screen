package com.example.basicuiscreen

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.basicuiscreen.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.signupBtn.setOnClickListener {

            val userName = binding.userNameEdt.text.toString().trim()
            val password = binding.passwordEdt.text.toString().trim()
            val confirmPassword = binding.confirmPasswordEdt.text.toString().trim()

            if (userName.isEmpty()) {
                binding.userNameEdt.error = "Username is required"
            } else if (password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Password fields cannot be empty", Toast.LENGTH_SHORT).show()
            } else if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                saveUserData(userName, password)
                Toast.makeText(this, "Signup successful", Toast.LENGTH_SHORT).show()
                binding.userNameEdt.error = ""
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }

        binding.switchLoginBtn.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))

        }

    }

    private fun saveUserData(username: String, password: String) {
        val sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putString("USERNAME", username)
        editor.putString("PASSWORD", password)
        editor.apply()
    }
}
