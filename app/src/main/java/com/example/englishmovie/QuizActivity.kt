package com.example.englishmovie

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private var currentQuestion = 0
    private var score = 0
    private lateinit var words: List<WordItem>
    private var sceneId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        sceneId = intent.getIntExtra("sceneId", -1)

        val scene = SceneDatabase.scenes.find { it.id == sceneId }
        words = scene?.words ?: emptyList()

        if (words.isEmpty()) {
            Toast.makeText(this, "No quiz for this scene", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val tvQuestion: TextView = findViewById(R.id.tvQuestion)
        val tvScore: TextView = findViewById(R.id.tvScore)
        val btn1: Button = findViewById(R.id.btnOption1)
        val btn2: Button = findViewById(R.id.btnOption2)
        val btn3: Button = findViewById(R.id.btnOption3)
        val btn4: Button = findViewById(R.id.btnOption4)

        loadQuestion(tvQuestion, tvScore, btn1, btn2, btn3, btn4)
    }

    private fun loadQuestion(tvQuestion: TextView, tvScore: TextView, b1: Button, b2: Button, b3: Button, b4: Button) {
        if (currentQuestion >= words.size) {
            // Переход на экран результатов
            val intent = Intent(this, QuizResultActivity::class.java)
            intent.putExtra("score", score)
            intent.putExtra("total", words.size)
            intent.putExtra("sceneId", sceneId)
            startActivity(intent)
            finish()
            return
        }

        val currentWord = words[currentQuestion]

        tvQuestion.text = "What does '${currentWord.word}' mean?"
        tvScore.text = "${currentQuestion + 1} / ${words.size}"   // ← вот это исправлено

        val options = generateOptions(currentWord.explanation)

        b1.text = options[0]
        b2.text = options[1]
        b3.text = options[2]
        b4.text = options[3]

        val correct = currentWord.explanation

        b1.setOnClickListener { checkAnswer(correct, b1.text.toString(), tvScore) }
        b2.setOnClickListener { checkAnswer(correct, b2.text.toString(), tvScore) }
        b3.setOnClickListener { checkAnswer(correct, b3.text.toString(), tvScore) }
        b4.setOnClickListener { checkAnswer(correct, b4.text.toString(), tvScore) }
    }

    private fun checkAnswer(correct: String, selected: String, tvScore: TextView) {
        if (selected == correct) score++

        currentQuestion++
        loadQuestion(
            findViewById(R.id.tvQuestion),
            tvScore,
            findViewById(R.id.btnOption1),
            findViewById(R.id.btnOption2),
            findViewById(R.id.btnOption3),
            findViewById(R.id.btnOption4)
        )
    }

    private fun generateOptions(correct: String): List<String> {
        val wrongs = listOf("to run fast", "a type of food", "to be happy", "a magical spell", "to feel tired")
        return (wrongs.shuffled().take(3) + correct).shuffled()
    }
}