package com.example.architechturestartercode.di

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.architechturestartercode.data.db.AppDatabase
import com.example.architechturestartercode.data.movie.MoviesRepository
import com.example.architechturestartercode.data.movie.datasource.local.MoviesLocalDataSource
import com.example.architechturestartercode.data.movie.datasource.remote.MoviesRemoteDataSource
import com.example.architechturestartercode.data.movie.datasource.remote.MoviesService
import com.example.architechturestartercode.presentation.allmovies.presenter.AllMoviesViewModel
import com.example.architechturestartercode.presentation.favmovies.viewmodel.FavViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule= module {
    single<Retrofit>{
        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    single<AppDatabase> {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "movies_db"
        ).build()
    }

    single{
        val retrofit = get<Retrofit>()
        retrofit.create(MoviesService::class.java)
    }
    single{
        val db = get<AppDatabase>()
        db.moviesDao()
    }
    factory <MoviesRemoteDataSource>{
        MoviesRemoteDataSource(get())
    }

    factory <MoviesLocalDataSource>{
        MoviesLocalDataSource(get())
    }

    factory <MoviesRepository>{
        MoviesRepository(get(),get())
    }

    viewModel<AllMoviesViewModel> {
        AllMoviesViewModel(get())
    }
    viewModel<FavViewModel> {
        FavViewModel(get())
    }
}