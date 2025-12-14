package com.example.nfdb.homemade

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.database.HomemadeMovieDao
import java.lang.IllegalArgumentException

/**
 * The view model factory of the fragment that handles the database
 */
@Suppress("UNCHECKED_CAST")
class HomemadeViewModelFactory(
    private val dataSource: HomemadeMovieDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(HomemadeViewModel::class.java)) {
            return HomemadeViewModel(dataSource, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}