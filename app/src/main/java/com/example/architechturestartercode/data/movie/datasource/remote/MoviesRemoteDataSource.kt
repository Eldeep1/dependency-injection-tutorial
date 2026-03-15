package com.example.architechturestartercode.data.movie.datasource.remote

import com.example.architechturestartercode.data.movie.model.Movie
import com.example.architechturestartercode.data.movie.model.MovieResponse
import com.example.architechturestartercode.data.network.Network
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject
import kotlin.collections.emptyList

class MoviesRemoteDataSource @Inject constructor(
    private val moviesService: MoviesService
) : IMoviesRemoteDataSource {

    override suspend fun getAllMovies():Result<List<Movie>> {
        val response=moviesService.getMovies()
       if (response.isSuccessful){
           return Result.success(response.body()?.results ?: emptyList())
       }
        else{
            return Result.failure(Exception("Network Error Happened"))
       }
    }
}

