package com.example.architechturestartercode.presentation.favmovies.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FavViewModel(
    private val moviesRepository: MoviesRepository
) : ViewModel() {

    private val _onDeleteFromFav = MutableLiveData<Boolean>()

    private val _favUIStates = MutableStateFlow<FavUIStates>(FavUIStates.Loading)

    val favUIState: StateFlow<FavUIStates> = _favUIStates.asStateFlow()
    val onDeleteFromFavSuccess: LiveData<Boolean>
        get() = _onDeleteFromFav



    fun getFavMovies() {


        viewModelScope.launch {
            try {
                moviesRepository.getAllFavMovies()
                    .collect { movies ->
                        _favUIStates.value = FavUIStates.Success(movies)
                    }
            } catch (e: Exception) {
                _favUIStates.value = FavUIStates.Error(e.message ?: "An unexpected error occurred")
            }
        }

    }

    fun deleteFavMovie(movie: Movie) {
        viewModelScope.launch(Dispatchers.Main) {
            moviesRepository.deleteMovieFromFav(movie)
            _onDeleteFromFav.value = true
        }
    }
}
