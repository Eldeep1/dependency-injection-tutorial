package com.example.architechturestartercode.presentation.allmovies.presenter

import com.example.architechturestartercode.data.movie.model.Movie

sealed class AllMoviesUIStates {
    data object Loading: AllMoviesUIStates()
    data class Success(val data:List<Movie>): AllMoviesUIStates()
    data class Error(val error:String): AllMoviesUIStates()
}