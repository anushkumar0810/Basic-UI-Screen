package com.example.basicuiscreen

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.basicuiscreen.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE)

        val savedUsername = sharedPreferences.getString("USERNAME", "")

        binding.welcomeText.text = "Welcome, $savedUsername!"

    }
}