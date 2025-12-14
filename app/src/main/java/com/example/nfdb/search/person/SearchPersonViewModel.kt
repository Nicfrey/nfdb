package com.example.nfdb.search.person

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.example.nfdb.database.HistorySearchPeople
import com.example.nfdb.database.HistorySearchPeopleDao
import com.example.nfdb.network.PersonProperty
import com.example.nfdb.network.PersonSearchProperty
import com.example.nfdb.network.TheMovieDBApi
import kotlinx.coroutines.launch
import java.lang.Exception

/**
 * View Model of fragment researching a person
 */
class SearchPersonViewModel(
    private val dataSource: HistorySearchPeopleDao,
    application: Application
) : AndroidViewModel(application) {

    companion object {
        /**
         * The default current page to display the list of movies
         */
        private const val NUM_PAGE = 1
    }

    /**
     * Contains the property of the history research for the people
     */
    private val _propertiesHistorySearch = MutableLiveData<List<HistorySearchPeople>>()
    val propertiesHistorySearch: LiveData<List<HistorySearchPeople>>
        get() = _propertiesHistorySearch

    /**
     * Contains the property of the research movie for the user
     */
    private val _propertiesPersonSearch = MutableLiveData<PersonSearchProperty>()
    val propertiesPersonSearch: LiveData<PersonSearchProperty>
        get() = _propertiesPersonSearch

    /**
     * Contains the id of the person the user want to see the detail of
     */
    private val _personId = MutableLiveData<Int>()
    val personId: LiveData<Int>
        get() = _personId

    init {
        getPropertiesHistorySearch()
    }

    private fun getPropertiesHistorySearch() {
        viewModelScope.launch {
            _propertiesHistorySearch.value = getAll()
        }
    }


    /**
     * Change the interface to see the detail of the person given
     * @param person the person the user want to see the detail of
     */
    fun changeLayoutDetailPerson(person: PersonProperty) {
        Log.i("SearchActorViewModel", "changeLayoutDetailPerson Enter : ${person.id}")
        val newHistorySearchPeople = HistorySearchPeople(person.id, person.profilePath, person.name)
        Log.i("SearchActorViewModel", "newHistorySearchPeople  : $newHistorySearchPeople")
        viewModelScope.launch {
            val existHistorySearchPeople = getHistoryWithPersonId(person.id)
            Log.i("SearchActorViewModel", "newHistorySearchPeople  : $existHistorySearchPeople")
            if (existHistorySearchPeople != null && existHistorySearchPeople.idPerson == newHistorySearchPeople.idPerson) {
                Log.i("SearchActorViewModel", "contains")
                update(person.id)
            } else {
                Log.i("SearchActorViewModel", "Do not contains")
                insert(newHistorySearchPeople)
            }
            _personId.value = person.id
        }
    }

    /**
     * Set the person id to 0 when the navigation is done
     */
    fun changeLayoutDetailPersonDone() {
        _personId.value = 0
    }

    /**
     * Get the result of the research with the data given in param
     * @param query the data to search
     */
    fun getPersonWithQuery(query: String) {
        viewModelScope.launch {
            try {
                _propertiesPersonSearch.value =
                    TheMovieDBApi.retrofitService.getSearchPerson(query, NUM_PAGE)
            } catch (e: Exception) {
                Log.e("SearchActorViewModel", "ERROR : ${e.message}")
            }
        }
    }

    private suspend fun insert(historySearchPeople: HistorySearchPeople) {
        dataSource.insert(historySearchPeople)
    }

    private suspend fun update(personId: Int) {
        dataSource.update(personId, System.currentTimeMillis())
    }

    private suspend fun getAll(): List<HistorySearchPeople> {
        return dataSource.getAll()
    }

    private suspend fun getHistoryWithPersonId(personId: Int): HistorySearchPeople? {
        return dataSource.getHistoryWithPersonId(personId)
    }

    /**
     * Set the person id to the same id from a person in the history
     * @param person the person in the history the user want to the see the detail of
     */
    fun changeLayoutDetailPersonWithHistory(person: HistorySearchPeople) {
        viewModelScope.launch {
            update(person.idPerson)
            _personId.value = person.idPerson
        }
    }
}