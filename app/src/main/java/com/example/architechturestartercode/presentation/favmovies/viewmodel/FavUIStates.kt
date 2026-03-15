package com.example.architechturestartercode.presentation.favmovies.viewmodel

import com.example.architechturestartercode.data.movie.model.Movie

sealed class FavUIStates {
    data object Loading: FavUIStates()
    data class Success(val data:List<Movie>): FavUIStates()
    data class Error(val error:String): FavUIStates()
}