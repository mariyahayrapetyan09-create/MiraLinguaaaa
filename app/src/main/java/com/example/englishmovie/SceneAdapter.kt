package com.example.englishmovie

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class SceneAdapter(private var scenes: List<MovieScene>) :
    RecyclerView.Adapter<SceneAdapter.SceneViewHolder>() {

    // Метод для обновления списка (используется при поиске и фильтрации)
    fun updateList(newScenes: List<MovieScene>) {
        scenes = newScenes
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SceneViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return SceneViewHolder(view)
    }

    override fun onBindViewHolder(holder: SceneViewHolder, position: Int) {
        val scene = scenes[position]
        holder.bind(scene)
    }

    override fun getItemCount() = scenes.size

    inner class SceneViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val poster: ImageView = itemView.findViewById(R.id.moviePoster)
        private val title: TextView = itemView.findViewById(R.id.movieTitle)
        private val description: TextView = itemView.findViewById(R.id.movieOverview)

        fun bind(scene: MovieScene) {
            title.text = scene.title
            description.text = scene.description

            Glide.with(itemView.context)
                .load(scene.posterUrl)
                .into(poster)

            // При нажатии на карточку открываем экран "Words you should know"
            itemView.setOnClickListener {
                val intent = Intent(itemView.context, WordListActivity::class.java)
                intent.putExtra("sceneId", scene.id)
                itemView.context.startActivity(intent)
            }
        }
    }
}