package com.example.englishmovie

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.MediaController
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class VideoPlayerActivity : AppCompatActivity() {

    private var isControlsVisible = false
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video_player)

        val videoUrl = intent.getStringExtra("videoUrl") ?: return
        val sceneId = intent.getIntExtra("sceneId", -1)

        val videoView: VideoView = findViewById(R.id.videoView)
        val progressBar: ProgressBar = findViewById(R.id.progressBar)
        val subtitlesText: TextView = findViewById(R.id.subtitlesText)
        val controlsLayout: View = findViewById(R.id.controlsLayout)

        val btnContinue: Button = findViewById(R.id.btnContinue)
        val btnRewatch: Button = findViewById(R.id.btnRewatch)
        val btnQuiz: Button = findViewById(R.id.btnQuiz)

        // Показываем крутилку
        progressBar.visibility = View.VISIBLE

        videoView.setVideoPath(videoUrl)

        // Когда видео готово к воспроизведению
        videoView.setOnPreparedListener {
            progressBar.visibility = View.GONE
            videoView.start()
        }

        // Если ошибка загрузки
        videoView.setOnErrorListener { _, _, _ ->
            progressBar.visibility = View.GONE
            Toast.makeText(this, "Не удалось загрузить видео. Проверь ссылку", Toast.LENGTH_LONG).show()
            true
        }

        videoView.setOnClickListener {
            if (videoView.isPlaying) {
                videoView.pause()
            }

            isControlsVisible = !isControlsVisible

            if (isControlsVisible) {
                controlsLayout.visibility = View.VISIBLE
            } else {
                controlsLayout.visibility = View.GONE
            }
        }

        // Кнопки
        btnContinue.setOnClickListener {
            controlsLayout.visibility = View.GONE
            videoView.start()
        }

        btnRewatch.setOnClickListener {
            controlsLayout.visibility = View.GONE
            videoView.seekTo(0)
            videoView.start()
        }

        btnQuiz.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("sceneId", sceneId)
            startActivity(intent)
        }

        // Субтитры
        if (sceneId != -1) {
            val scene = SceneDatabase.scenes.find { it.id == sceneId }
            val subtitles = scene?.subtitles ?: emptyList()
            if (subtitles.isNotEmpty()) {
                startSubtitles(videoView, subtitlesText, subtitles)
            }
        }

    }

    private fun startSubtitles(videoView: VideoView, subtitlesText: TextView, subtitles: List<SubtitleItem>) {
        handler.postDelayed(object : Runnable {
            override fun run() {
                if (videoView.isPlaying) {
                    val currentPos = videoView.currentPosition / 1000
                    val current = subtitles.find { currentPos in it.startTime..it.endTime }
                    subtitlesText.text = current?.text ?: ""
                } else {
                    subtitlesText.text = ""
                }
                handler.postDelayed(this, 400)
            }
        }, 400)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}