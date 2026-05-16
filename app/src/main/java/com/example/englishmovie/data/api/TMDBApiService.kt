package com.example.englishmovie.data.api

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

const val TMDB_BASE_URL = "https://api.themoviedb.org/3/"
const val TMDB_API_KEY = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJlYjA5OWQ3OTgxMzY5OTM4ZWZmODZlYzliZWEzZTg5MCIsIm5iZiI6MTc3NDM3ODIxMC45NDcsInN1YiI6IjY5YzJkY2UyN2I0NWVmMTFjMDE4ZTJhYyIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.8R7joEaQ_VEHXv8YG2LGPzOlsc6ThHUyl0yet8TQR2E"   // ← СЮДА ВСТАВИШЬ СВОЙ КЛЮЧ

interface TMDBApiService {

    @Headers("Authorization: Bearer $TMDB_API_KEY")
    @GET("movie/popular")
    fun getPopularMovies(
        @Query("language") language: String = "en-US",
        @Query("page") page: Int = 1
    ): Call<MovieResponse>

    @GET("3/discover/movie")
    fun discoverMovies(
        @Query("with_genres") withGenres: String,     // ← важно: with_genres
        @Query("page") page: Int = 1,
        @Query("language") language: String = "en-US",
        @Query("sort_by") sortBy: String = "popularity.desc"
    ): Call<MovieResponse>
}