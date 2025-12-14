package com.example.nfdb.homemade.detail

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.database.HomemadeMovieDao
import java.lang.IllegalArgumentException

/**
 * View model factory of the fragment homemade detail
 */
@Suppress("UNCHECKED_CAST")
class HomemadeDetailViewModelFactory(
    private val homemadeMovie: HomemadeMovie,
    private val dataSource: HomemadeMovieDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(HomemadeDetailViewModel::class.java)) {
            return HomemadeDetailViewModel(homemadeMovie, dataSource, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}