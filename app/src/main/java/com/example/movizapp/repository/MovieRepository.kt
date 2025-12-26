package com.example.movizapp.repository

import android.content.Context
import com.example.movizapp.retrofit.Movie
import com.example.movizapp.retrofit.RetrofitInstance
import com.example.movizapp.room.MovieDAO
import com.example.movizapp.room.MoviesDb

class MovieRepository(context: Context) {

    suspend fun getPopularMoviesFromOnlineApi(
        apiKey:String
    ):List<Movie>{
        return RetrofitInstance.api.getPopularMovies(apiKey).results
    }
    private val db = MoviesDb.getInstance(context)

    private val movieDao: MovieDAO = db.moviesDao
    suspend fun getMoviesFromDb():List<Movie>{
        return movieDao.getAllMoviesInDB()
    }
    suspend fun insertMoviesIntoDB(movies:List<Movie>){
        return movieDao.insertMoviesList(movies = movies)
    }

}
