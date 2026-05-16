package com.example.englishmovie

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class QuizResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz_result)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 8)
        val percentage = (score * 100) / total

        val tvScore: TextView = findViewById(R.id.tvScore)
        val tvMessage: TextView = findViewById(R.id.tvMessage)
        val btnRewatch: Button = findViewById(R.id.btnRewatch)
        val btnMainMenu: Button = findViewById(R.id.btnMainMenu)

        tvScore.text = "$score / $total ($percentage%)"

        // Цвет и сообщение в зависимости от результата
        when {
            percentage >= 80 -> {
                tvScore.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
                tvMessage.text = "Excellent! Great job!"
            }
            percentage >= 60 -> {
                tvScore.setTextColor(ContextCompat.getColor(this, android.R.color.holo_orange_dark))
                tvMessage.text = "Good! Keep practicing."
            }
            else -> {
                tvScore.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
                tvMessage.text = "You can do better. Try again!"
            }
        }

        // Rewatch the scene
        btnRewatch.setOnClickListener {
            val intent = Intent(this, VideoPlayerActivity::class.java)
            intent.putExtra("videoUrl", intent.getStringExtra("videoUrl")) // передаём обратно видео
            startActivity(intent)
            finish()
        }

        // Go to Main Menu
        btnMainMenu.setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
            finishAffinity() // закрывает все предыдущие экраны
        }
    }
}