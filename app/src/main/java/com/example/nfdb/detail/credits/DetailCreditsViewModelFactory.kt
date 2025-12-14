package com.example.nfdb.detail.credits

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.network.detail.DetailCastProperty
import java.lang.IllegalArgumentException

/**
 * View model factory for the detail cast
 */
@Suppress("UNCHECKED_CAST")
class DetailCreditsViewModelFactory(private val detailCastProperty: DetailCastProperty) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailCreditsViewModel::class.java)) {
            return DetailCreditsViewModel(detailCastProperty) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}