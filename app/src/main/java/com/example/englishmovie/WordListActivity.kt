package com.example.englishmovie

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WordListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_word_list)

        val sceneId = intent.getIntExtra("sceneId", -1)

        // Находим нужную сцену по ID
        val scene = SceneDatabase.scenes.find { it.id == sceneId } ?: return

        val tvTitle: TextView = findViewById(R.id.tvSceneTitle)
        val tvWords: TextView = findViewById(R.id.tvWords)
        val btnWatch: Button = findViewById(R.id.btnWatchScene)

        tvTitle.text = scene.title

        // Показываем реальные слова из базы
        val wordsText = scene.words.joinToString("\n") {
            "• ${it.word} - ${it.explanation}"
        }
        tvWords.text = wordsText

        // Кнопка "Watch Scene"
        btnWatch.setOnClickListener {
            val intent = Intent(this, VideoPlayerActivity::class.java)
            intent.putExtra("videoUrl", scene.videoUrl)
            intent.putExtra("sceneId", scene.id)   // передаём ID сцены для субтитров
            startActivity(intent)
        }
    }
}