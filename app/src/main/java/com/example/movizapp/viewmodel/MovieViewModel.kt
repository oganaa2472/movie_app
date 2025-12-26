package com.example.movizapp.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movizapp.repository.MovieRepository
import com.example.movizapp.retrofit.Movie
import kotlinx.coroutines.launch

class MovieViewModel(repository: MovieRepository): ViewModel() {
    var movies by mutableStateOf<List<Movie>>(emptyList())
        private set

    var moviesFromApi by mutableStateOf<List<Movie>>(emptyList())
        private set

    var moviesFromRoomDb by mutableStateOf<List<Movie>>(emptyList())
        private set

    init {
        viewModelScope.launch {
            try{
                moviesFromApi =
                    repository.getPopularMoviesFromOnlineApi("")
                repository.insertMoviesIntoDB(moviesFromApi)
                movies = moviesFromApi

                Log.d("movies",moviesFromApi.size.toString())
            }catch (e:Exception){

                // from data from room db
                moviesFromRoomDb = repository.getMoviesFromDb()
                movies = moviesFromRoomDb
            }
        }
    }
}