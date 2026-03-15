package com.example.architechturestartercode.presentation.allmovies.presenter

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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
import kotlinx.coroutines.launch

class AllMoviesViewModel(
    private val moviesRepository: MoviesRepository
): ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    private val _allMoviesState = MutableStateFlow<AllMoviesUIStates>(AllMoviesUIStates.Loading)

    val allMoviesState: StateFlow<AllMoviesUIStates> = _allMoviesState.asStateFlow()

    private val _error = MutableLiveData<String>()
    val error: LiveData<String>
        get() = _error

    private val _addedToFavSuccess = MutableLiveData<Boolean>()
    val addedToFavSuccess: LiveData<Boolean>
        get() = _addedToFavSuccess

init {
    getAllMovies()
}
    fun getAllMovies() {
        viewModelScope.launch(Dispatchers.Main) {
            _allMoviesState.value= AllMoviesUIStates.Loading
            val response = moviesRepository.getAllMovies()
            response.onSuccess {
                movies->
                _allMoviesState.value= AllMoviesUIStates.Success(movies)
            }.onFailure {
                error->
                _allMoviesState.value= AllMoviesUIStates.Error(error.message?:"Unexpected Error Happened")
            }
        }
    }

    fun addToFav(movie: Movie) {
        viewModelScope.launch {
            try {
                moviesRepository.insertMovieToFav(movie)
                _addedToFavSuccess.value = true
            } catch (e: Exception) {
                _addedToFavSuccess.value = false
                _error.value = "Couldn't Add Movie, ${e.message}"
            }
        }
    }

}