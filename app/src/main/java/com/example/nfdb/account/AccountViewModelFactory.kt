package com.example.nfdb.account

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.database.HistorySearchMovieDao
import com.example.nfdb.database.HistorySearchPeopleDao
import java.lang.IllegalArgumentException

/**
 * View model factory of the fragment detail account
 */
@Suppress("UNCHECKED_CAST")
class AccountViewModelFactory(
    private val dataSourceHistoryMovie: HistorySearchMovieDao,
    private val dataSourceHistoryActor: HistorySearchPeopleDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(AccountViewModel::class.java))
            return AccountViewModel(dataSourceHistoryMovie, dataSourceHistoryActor, application) as T
        throw IllegalArgumentException("Unknown ViewModel class")
    }

}