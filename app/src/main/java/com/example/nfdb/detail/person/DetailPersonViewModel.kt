package com.example.nfdb.detail.person

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nfdb.network.Movie
import com.example.nfdb.network.TheMovieDBApi
import com.example.nfdb.network.detail.DetailMovieCreditProperty
import com.example.nfdb.network.detail.DetailPersonProperty
import kotlinx.coroutines.launch

/**
 * View Model of the fragment detail person
 */
class DetailPersonViewModel(personId: Int) : ViewModel() {


    /**
     * Contains the properties of the detail of the current person
     */
    private val _propertiesPerson = MutableLiveData<DetailPersonProperty>()
    val propertiesPerson: LiveData<DetailPersonProperty>
        get() = _propertiesPerson

    /**
     * Contains the properties of the credit for the current person
     */
    private val _propertiesCreditMoviePerson = MutableLiveData<DetailMovieCreditProperty>()
    val propertiesCreditMoviePerson: LiveData<DetailMovieCreditProperty>
        get() = _propertiesCreditMoviePerson

    /**
     * Contains the id of the movie the user want to see the detail of
     */
    private val _movieId = MutableLiveData<Int>()
    val movieId: LiveData<Int>
        get() = _movieId


    init {
        Log.i("DetailPersonViewModel", "Init Enter")
        getMovieDBPersonDetail(personId)
        getMovieDBPersonMovieCredit(personId)
        Log.i("DetailPersonViewModel", "Init End")
    }

    private fun getMovieDBPersonDetail(personId: Int) {
        viewModelScope.launch {
            try {
                Log.i("DetailPersonViewModel", "Config PersonDetail Enter")
                _propertiesPerson.value = TheMovieDBApi.retrofitService.getDetailPerson(personId)
                Log.i("DetailPersonViewModel", "Config PersonDetail : Success : Person retrieved")
                Log.i("DetailPersonViewModel", "Config PersonDetail : person name : ${_propertiesPerson.value!!.name}")
            } catch (e: Exception) {
                Log.i("DetailPersonViewModel", "Config PersonDetail : Failure : ${e.message}")
            }
        }
    }

    private fun getMovieDBPersonMovieCredit(personId: Int) {
        viewModelScope.launch {
            try {
                Log.i("DetailPersonViewModel", "Config PersonMovieCredit Enter")
                _propertiesCreditMoviePerson.value =
                    TheMovieDBApi.retrofitService.getDetailMovieCreditPerson(personId)
                Log.i(
                    "DetailPersonViewModel",
                    "Config PersonMovieCredit End : Success : Movie Credits retrieved"
                )
            } catch (e: Exception) {
                Log.i("DetailPersonViewModel", "Config PersonMovieCredit End : ${e.message}")
            }
        }
    }


    /**
     * Set the value of movie id to the one given in param
     * @param movie the movie the user want to see the detail of
     */
    fun changeLayoutMovie(movie: Movie) {
        Log.i("DetailMovieViewModel", "ChangeLayoutMovie Called")
        _movieId.value = movie.id
        Log.i("DetailMovieViewModel", "ChangeLayoutMovie End")
    }

    /**
     * Set the value of movie id to 0 when navigating is done
     */
    fun changeLayoutMovieDone() {
        _movieId.value = 0
    }
}

