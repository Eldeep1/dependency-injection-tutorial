package com.example.architechturestartercode.data.movie.datasource.local

import android.content.Context
import com.example.architechturestartercode.data.db.AppDatabase
import com.example.architechturestartercode.data.movie.model.Movie
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class MoviesLocalDataSource @Inject constructor(
    private val moviesDao: MoviesDao
) : IMoviesLocalDataSource {

    override suspend fun insertMovie(movie: Movie) {
        moviesDao.insertMovies(movie)
    }

    override suspend fun deleteMovie(movie: Movie) {
        moviesDao.deleteMovies(movie)
    }

    override fun getAllMovies(): StateFlow<List<Movie>> {
        return moviesDao.getAllMovies()
    }
}

