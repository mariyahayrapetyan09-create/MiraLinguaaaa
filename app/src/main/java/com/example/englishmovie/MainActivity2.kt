package com.example.englishmovie

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import android.widget.EditText

class MainActivity2 : AppCompatActivity() {

    private lateinit var genreContainer: LinearLayout
    private lateinit var recyclerView: RecyclerView
    private lateinit var searchEditText: EditText   // оставь название как есть
    private lateinit var sceneAdapter: SceneAdapter

    private val selectedGenres = mutableSetOf<String>()
    private var allScenes = SceneDatabase.scenes   // все сцены

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        genreContainer = findViewById(R.id.genreContainer)
        recyclerView = findViewById(R.id.recyclerView)
        searchEditText = findViewById(R.id.etSearch)        // ← вот это важно

        recyclerView.layoutManager = LinearLayoutManager(this)
        sceneAdapter = SceneAdapter(emptyList())
        recyclerView.adapter = sceneAdapter

        setupGenreButtons()
        setupSearch()
        showScenes()

        // Bottom Navigation
        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottom_navigation)
        bottomNavigation.selectedItemId = R.id.nav_home

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun setupSearch() {
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterScenes(s.toString().trim())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterScenes(query: String) {
        val filtered = if (query.isBlank()) {
            getFilteredByGenre()
        } else {
            getFilteredByGenre().filter { scene ->
                scene.title.contains(query, ignoreCase = true) ||
                        scene.description.contains(query, ignoreCase = true)
            }
        }
        sceneAdapter.updateList(filtered)
    }

    private fun getFilteredByGenre(): List<MovieScene> {
        return if (selectedGenres.isEmpty() || selectedGenres.contains("All")) {
            allScenes
        } else {
            allScenes.filter { scene ->
                selectedGenres.any { genre -> scene.genre.equals(genre, ignoreCase = true) }
            }
        }
    }

    private fun setupGenreButtons() {
        genreContainer.removeAllViews()

        val genres = listOf("All", "Action", "Comedy", "Drama", "Adventure", "Thriller", "Fantasy")

        genres.forEach { genreName ->
            val button = Button(this).apply {
                text = genreName
                textSize = 14f
                setPadding(32, 16, 32, 16)

                setOnClickListener {
                    selectedGenres.clear()
                    if (genreName != "All") {
                        selectedGenres.add(genreName)
                    } else {
                        selectedGenres.add("All")
                    }
                    showScenes()
                }
            }
            genreContainer.addView(button)
        }
    }

    private fun showScenes() {
        val filtered = getFilteredByGenre()
        sceneAdapter.updateList(filtered)
    }
}