package com.example.englishmovie

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.englishmovie.data.api.MovieResponse  // если будет ошибка, удали эту строку пока

class ProfileSetupActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var spinnerAge: Spinner
    private lateinit var btnComplete: Button

    // Buttons for levels
    private lateinit var btnA1: Button
    private lateinit var btnA2: Button
    private lateinit var btnB1: Button
    private lateinit var btnB2: Button
    private lateinit var btnC1: Button

    private var selectedLevel: String = "Intermediate - B1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_setup)

        initViews()
        setupLevelButtons()
        setupAgeSpinner()
        setupCompleteButton()
    }

    private fun initViews() {
        etUsername = findViewById(R.id.etUsername)
        spinnerAge = findViewById(R.id.spinnerAge)
        btnComplete = findViewById(R.id.btnComplete)

        btnA1 = findViewById(R.id.btnA1)
        btnA2 = findViewById(R.id.btnA2)
        btnB1 = findViewById(R.id.btnB1)
        btnB2 = findViewById(R.id.btnB2)
        btnC1 = findViewById(R.id.btnC1)
    }

    private fun setupLevelButtons() {
        val levelButtons = listOf(btnA1, btnA2, btnB1, btnB2, btnC1)

        levelButtons.forEach { button ->
            button.setOnClickListener {
                // Reset all buttons
                levelButtons.forEach { it.backgroundTintList = null }
                // Highlight selected
                button.backgroundTintList = android.content.res.ColorStateList.valueOf(0xFF3B82F6.toInt())
                selectedLevel = button.text.toString()
            }
        }

        // Set default selection (B1)
        btnB1.backgroundTintList = android.content.res.ColorStateList.valueOf(0xFF3B82F6.toInt())
    }

    private fun setupAgeSpinner() {
        val ages = listOf(
            "13-15 years old",
            "16-18 years old",
            "19-21 years old",
            "22-25 years old",
            "26-30 years old",
            "31+ years old"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, ages)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerAge.adapter = adapter
    }

    private fun setupCompleteButton() {
        btnComplete.setOnClickListener {
            val username = etUsername.text.toString().trim()

            if (username.isEmpty()) {
                Toast.makeText(this, "Please enter your username", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val age = spinnerAge.selectedItem.toString()

            // Save data (for now in SharedPreferences, later we'll use Firebase)
            val sharedPref = getSharedPreferences("user_profile", MODE_PRIVATE)
            with(sharedPref.edit()) {
                putString("username", username)
                putString("english_level", selectedLevel)
                putString("age_range", age)
                apply()
            }

            Toast.makeText(this, "Profile completed!", Toast.LENGTH_SHORT).show()

            // Go to Main Screen
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
            finish()
        }
    }
}