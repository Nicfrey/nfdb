package com.example.nfdb.seeAll.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.MovieType
import java.lang.IllegalArgumentException

/**
 * View Model factory of fragment see all movies
 */
@Suppress("UNCHECKED_CAST")
class SeeAllMovieViewModelFactory(
    private val discoverMovieProperty: DiscoverMovieProperty,
    private val movieType: MovieType,
    private val recommendationMovieId: Int,
    private val accountId: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SeeAllMovieViewModel::class.java)) {
            return SeeAllMovieViewModel(discoverMovieProperty, movieType, recommendationMovieId, accountId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}