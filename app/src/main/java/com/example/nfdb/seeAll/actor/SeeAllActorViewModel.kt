package com.example.nfdb.seeAll.actor

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nfdb.network.DiscoverActorProperty
import com.example.nfdb.network.TheMovieDBApi
import com.example.nfdb.network.detail.Cast
import kotlinx.coroutines.launch

/**
 * View model of fragment see all actors list
 */
class SeeAllActorViewModel(discoverActorProperty: DiscoverActorProperty) : ViewModel() {

    /**
     * Contains the property of the current page
     */
    private val _propertiesPageActor = MutableLiveData<Int>()
    val propertiesPageActor: LiveData<Int>
        get() = _propertiesPageActor

    /**
     * Contains the property of the total page of the list
     */
    private val _propertiesTotalPage = MutableLiveData<Int>()
    val propertiesTotalPage: LiveData<Int>
        get() = _propertiesTotalPage

    /**
     * Contains the property of the list of actors to display
     */
    private val _propertiesActors = MutableLiveData<List<Cast>>()
    val propertiesActors: LiveData<List<Cast>>
        get() = _propertiesActors

    private val _personId = MutableLiveData<Int>()
    val personId: LiveData<Int>
        get() = _personId

    init {
        Log.i("SeeAllActorViewModel", "Init Enter")
        _propertiesActors.value = discoverActorProperty.results
        _propertiesPageActor.value = discoverActorProperty.page
        _propertiesTotalPage.value = discoverActorProperty.totalPages
        Log.i("SeeAllActorViewModel", "Init End")
    }

    /**
     * Set the current page to the next and display the result
     */
    fun nextPage() {
        viewModelScope.launch {
            _propertiesActors.value =
                TheMovieDBApi.retrofitService.getPopularActors(_propertiesPageActor.value?.plus(1)).results
            _propertiesPageActor.value = _propertiesPageActor.value?.plus(1)
        }
    }

    /**
     * Set hte current page to the previous one and display the result
     */
    fun previousPage() {
        viewModelScope.launch {
            _propertiesActors.value =
                TheMovieDBApi.retrofitService.getPopularActors(_propertiesPageActor.value?.minus(1)).results
            _propertiesPageActor.value = _propertiesPageActor.value?.minus(1)
        }
    }

    /**
     * Set the person id to see the detail of the actor given
     * @param cast the actor the user want to see the detail of
     */
    fun changeDetailActorLayout(cast: Cast) {
        Log.i("SeeAllActorViewModel", "changeDetailActorLayout Enter")
        _personId.value = cast.id
        Log.i("SeeAllActorViewModel", "changeDetailActorLayout Enter")
    }

    /**
     * Set the person id to 0 when the navigation is done
     */
    fun changeDetailActorLayoutDone() {
        _personId.value = 0
    }
}


