package com.example.nfdb.detail.person

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * View model factory of the fragment detail person
 */
@Suppress("UNCHECKED_CAST")
class DetailPersonViewModelFactory(private val personId: Int): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(DetailPersonViewModel::class.java)) {
            return DetailPersonViewModel(personId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}