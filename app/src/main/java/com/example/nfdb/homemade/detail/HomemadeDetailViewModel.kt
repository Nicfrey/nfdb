package com.example.nfdb.homemade.detail

import android.app.Application
import androidx.lifecycle.*
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.database.HomemadeMovieDao
import kotlinx.coroutines.launch

/**
 * View Model of the fragment homemade detail
 */
class HomemadeDetailViewModel(
    private val homemadeMovie: HomemadeMovie,
    private val dataSource: HomemadeMovieDao,
    application: Application
) : AndroidViewModel(application) {


    /**
     * The properties of the current homemade movie
     */
    private val _propertiesHomemadeMovie = MutableLiveData<HomemadeMovie>()
    val propertiesHomemadeMovie: LiveData<HomemadeMovie>
        get() = _propertiesHomemadeMovie

    /**
     * Boolean that say if the homemade movie is removed or not
     */
    private val _propertyClearData = MutableLiveData<Boolean>()
    val propertyClearData: LiveData<Boolean>
        get() = _propertyClearData

    init {
        _propertiesHomemadeMovie.value = homemadeMovie
    }

    /**
     * Remove the current homemade movie from the database
     */
    fun clearHomemadeMovie(){
        viewModelScope.launch {
            dataSource.deleteHomemadeMovieWithId(homemadeMovie.id)
            _propertyClearData.value = true
        }
    }
}