package com.example.nfdb.homemade

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.database.HomemadeMovieDao
import kotlinx.coroutines.launch

class HomemadeViewModel(
    private val dataSource: HomemadeMovieDao,
    application: Application
) : AndroidViewModel(application) {


    /**
     * True if we press the button to create a movie
     */
    private val _eventCreateMovie = MutableLiveData<Boolean>()
    val eventCreateMovie: LiveData<Boolean>
        get() = _eventCreateMovie

    /**
     * List of the homemade movie that the user has created
     */
    private val _propertiesListHomemade = MutableLiveData<List<HomemadeMovie>>()
    val propertiesListHomemade: LiveData<List<HomemadeMovie>>
        get() = _propertiesListHomemade

    init {
        Log.i("HomemadeViewModel", "Init Enter")
        viewModelScope.launch {
            _propertiesListHomemade.value = getAll()
            Log.i("HomemadeViewModel", "Init Enter")

        }
        Log.i("HomemadeViewModel", "Init End")
    }

    private suspend fun getAll(): List<HomemadeMovie> {
        Log.i("HomemadeViewModel", "getAll Enter")
        return dataSource.getAll()
    }

    /**
     * Set the event to true to navigate to the next fragment
     */
    fun navigateToCreateHomemade(){
        _eventCreateMovie.value = true
    }

    /**
     * Set the event to false to return to this fragment
     */
    fun navigateToCreateHomemadeDone(){
        _eventCreateMovie.value = false
    }

}