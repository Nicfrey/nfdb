package com.example.nfdb.homemade.create

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.database.HomemadeMovieDao
import java.lang.IllegalArgumentException

/**
 * View Model Factory of the fragment Homemade Create
 */
@Suppress("UNCHECKED_CAST")
class HomemadeCreateViewModelFactory(
    private val dataSource: HomemadeMovieDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(HomemadeCreateViewModel::class.java))
            return HomemadeCreateViewModel(dataSource, application) as T
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}