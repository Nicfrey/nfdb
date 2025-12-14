package com.example.nfdb.seeAll.actor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nfdb.network.DiscoverActorProperty
import java.lang.IllegalArgumentException

/**
 * View Model factory of the fragment see all actors
 */
@Suppress("UNCHECKED_CAST")
class SeeAllActorViewModelFactory(private val discoverActorProperty: DiscoverActorProperty): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(SeeAllActorViewModel::class.java))
        {
            return SeeAllActorViewModel(discoverActorProperty) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}