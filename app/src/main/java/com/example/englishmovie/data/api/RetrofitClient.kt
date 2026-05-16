package com.example.englishmovie.data.api   // ← убедись, что пакет совпадает с твоим

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://api.themoviedb.org/3/"

    // ←←← ВСТАВЬ СЮДА СВОЙ ПОЛНЫЙ READ ACCESS TOKEN (Bearer token)
    private const val TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJlYjA5OWQ3OTgxMzY5OTM4ZWZmODZlYzliZWEzZTg5MCIsIm5iZiI6MTc3NDM3ODIxMC45NDcsInN1YiI6IjY5YzJkY2UyN2I0NWVmMTFjMDE4ZTJhYyIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.8R7joEaQ_VEHXv8YG2LGPzOlsc6ThHUyl0yet8TQR2E"   // ← замени на свой длинный токен

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $TOKEN")
                .build()
            chain.proceed(request)
        }
        .build()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: TMDBApiService by lazy {
        retrofit.create(TMDBApiService::class.java)
    }
}