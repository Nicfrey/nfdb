package com.example.nfdb.detail.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * The View model factory of the detail of a movie
 */
@Suppress("UNCHECKED_CAST")
class DetailMovieViewModelFactory(private val movieId: Int): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(DetailMovieViewModel::class.java)) {
            return DetailMovieViewModel(movieId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}