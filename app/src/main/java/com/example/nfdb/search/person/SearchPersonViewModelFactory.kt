package com.example.nfdb.search.person

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.database.HistorySearchPeopleDao
import java.lang.IllegalArgumentException

/**
 * View model factory of fragment researching person
 */
@Suppress("UNCHECKED_CAST")
class SearchPersonViewModelFactory(
    private val dataSource: HistorySearchPeopleDao,
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(SearchPersonViewModel::class.java)) {
            return SearchPersonViewModel(dataSource, application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}