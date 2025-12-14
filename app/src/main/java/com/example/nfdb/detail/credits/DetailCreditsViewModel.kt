package com.example.nfdb.detail.credits

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.nfdb.network.detail.Cast
import com.example.nfdb.network.detail.Crew
import com.example.nfdb.network.detail.DetailCastProperty

/**
 * View model of the fragment details credits of a movie
 */
class DetailCreditsViewModel(private val detailCastProperty: DetailCastProperty) : ViewModel() {

    /**
     * Contains the properties of the crew for the current movie
     */
    private val _propertiesCrew = MutableLiveData<List<Crew>>()
    val propertiesCrew: LiveData<List<Crew>>
        get() = _propertiesCrew

    /**
     * Contains the properties of the cast for the current movie
     */
    private val _propertiesCast = MutableLiveData<List<Cast>>()
    val propertiesCast: LiveData<List<Cast>>
        get() = _propertiesCast

    /**
     * Contains the id of the person that the user want to see the detail of
     */
    private val _personId = MutableLiveData<Int>()
    val personId: LiveData<Int>
        get() = _personId

    init {
        Log.i("DetailCrewViewModel", "Init Enter")
        initVariables()
        Log.i("DetailCrewViewModel", "Init End")
    }

    private fun initVariables(){
        _propertiesCast.value = detailCastProperty.cast
        _propertiesCrew.value = detailCastProperty.crew
    }

    /**
     * Set the value of the person id with the person id of a cast member
     */
    fun changeLayoutPersonCast(cast: Cast) {
        Log.i("DetailCrewViewModel", "changeLayoutPerson Enter")
        _personId.value = cast.id
        Log.i("DetailCrewViewModel", "changeLayoutPerson End")
    }

    /**
     * Set the value of the person id with the person if of a crew member
     */
    fun changeLayoutPersonCrew(cast: Crew) {
        Log.i("DetailCrewViewModel", "changeLayoutPerson Enter")
        _personId.value = cast.id
        Log.i("DetailCrewViewModel", "changeLayoutPerson End")
    }

    /**
     * Set the value of the person id to 0 when navigating is done
     */
    fun changeLayoutPersonDone(){
        _personId.value = 0
    }

}