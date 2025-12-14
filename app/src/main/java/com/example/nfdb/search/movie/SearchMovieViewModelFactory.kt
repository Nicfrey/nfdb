package com.example.nfdb.search.movie

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.database.HistorySearchMovieDao
import java.lang.IllegalArgumentException

/**
 * The view model factory of researching a movie
 */
@Suppress("UNCHECKED_CAST")
class SearchMovieViewModelFactory(
    private val dataSource: HistorySearchMovieDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(SearchMovieViewModel::class.java))
            return SearchMovieViewModel(dataSource, application) as T
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}