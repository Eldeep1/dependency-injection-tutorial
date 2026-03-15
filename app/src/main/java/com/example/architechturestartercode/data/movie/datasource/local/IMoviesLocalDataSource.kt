package com.example.architechturestartercode.data.movie.datasource.local

import com.example.architechturestartercode.data.movie.model.Movie
import kotlinx.coroutines.flow.StateFlow

interface IMoviesLocalDataSource {
    suspend fun insertMovie(movie: Movie)

    suspend fun deleteMovie(movie: Movie)
    fun getAllMovies(): StateFlow<List<Movie>>
}