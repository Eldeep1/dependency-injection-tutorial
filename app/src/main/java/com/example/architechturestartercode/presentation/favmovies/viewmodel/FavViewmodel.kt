package com.example.architechturestartercode.presentation.favmovies.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.movie.MoviesRepositoryImp
import com.example.architechturestartercode.data.movie.model.Movie
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavViewModel @Inject constructor(
    private val moviesRepository: MoviesRepositoryImp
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
