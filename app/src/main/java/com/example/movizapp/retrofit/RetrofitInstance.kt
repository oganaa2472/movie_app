package com.example.movizapp.retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


//val request = Request.Builder()
//    .url("https://api.themoviedb.org/3/movie/popular?language=en-US&page=1")
//    .get()
//    .addHeader("accept", "application/json")
//    .addHeader("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJhNzAxMTM0ZjFjZmM3NTgzY2Y3MmVlNTI1NGQxM2RkOSIsIm5iZiI6MTc2NjU2NDQzOS43ODIsInN1YiI6IjY5NGJhMjU3ZWE0MDQzOTM2ZjJmY2UxNyIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.ff3rLEuUO1HRl6ybF3sgpic2DUUGqBKV1f_WZEVnwLU")
//    .build()

object RetrofitInstance{
    private const val BASE_URL = "https://api.themoviedb.org/3/"
    val api: ApiService by lazy{
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(ApiService::class.java)
    }
}