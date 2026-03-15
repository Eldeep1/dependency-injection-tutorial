package com.example.architechturestartercode.data.movie

import com.example.architechturestartercode.data.movie.model.Movie
import kotlinx.coroutines.flow.StateFlow

interface IMoviesRepository {
    suspend fun getAllMovies() :Result<List<Movie>>
    suspend fun insertMovieToFav(movie: Movie)

    suspend fun deleteMovieFromFav(movie: Movie)
    fun getAllFavMovies(): StateFlow<List<Movie>>
}