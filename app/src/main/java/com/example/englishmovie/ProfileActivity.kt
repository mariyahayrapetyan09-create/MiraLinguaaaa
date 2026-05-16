package com.example.englishmovie

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvUsername: TextView = findViewById(R.id.tvUsername)
        val tvAge: TextView = findViewById(R.id.tvAge)
        val tvEnglishLevel: TextView = findViewById(R.id.tvEnglishLevel)
        val btnEdit: Button = findViewById(R.id.btnEdit)

        loadProfileData(tvUsername, tvAge, tvEnglishLevel)

        btnEdit.setOnClickListener {
            val intent = Intent(this, ProfileSetupActivity::class.java)
            startActivity(intent)
        }
        // Bottom Navigation
        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottom_navigation)
        bottomNavigation.selectedItemId = R.id.nav_profile

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity2::class.java))
                    finish()
                    true
                }
                R.id.nav_profile -> true
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }


    }

    private fun loadProfileData(tvUsername: TextView, tvAge: TextView, tvEnglishLevel: TextView) {
        val prefs = getSharedPreferences("user_profile", MODE_PRIVATE)

        val username = prefs.getString("username", "No name") ?: "No name"
        val ageRange = prefs.getString("age_range", "Not set") ?: "Not set"
        val englishLevel = prefs.getString("english_level", "Not set") ?: "Not set"

        tvUsername.text = username
        tvAge.text = "Age: $ageRange"
        tvEnglishLevel.text = "Level: $englishLevel"
    }

    // Обновляем данные, когда возвращаемся с экрана редактирования
    override fun onResume() {
        super.onResume()
        val tvUsername: TextView = findViewById(R.id.tvUsername)
        val tvAge: TextView = findViewById(R.id.tvAge)
        val tvEnglishLevel: TextView = findViewById(R.id.tvEnglishLevel)
        loadProfileData(tvUsername, tvAge, tvEnglishLevel)
    }
}