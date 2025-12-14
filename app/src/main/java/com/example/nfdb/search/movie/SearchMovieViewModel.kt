package com.example.nfdb.search.movie

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.example.nfdb.database.HistorySearchMovie
import com.example.nfdb.database.HistorySearchMovieDao
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.Movie
import com.example.nfdb.network.TheMovieDBApi
import kotlinx.coroutines.launch
import java.lang.Exception

/**
 * View model for fragment researching a movie
 */
class SearchMovieViewModel(
    private val dataSource: HistorySearchMovieDao,
    application: Application
) : AndroidViewModel(application) {

    companion object {
        /**
         * The default current page to display for discover movie property
         */
        private const val NUM_PAGE = 1
    }

    /**
     * Contains the property of the list of movie that corresponds with the research
     */
    private val _propertiesMoviesSearch = MutableLiveData<DiscoverMovieProperty>()
    val propertiesMoviesSearch: LiveData<DiscoverMovieProperty>
        get() = _propertiesMoviesSearch

    /**
     * Contains the property of the list of movie researched
     */
    private val _propertiesMovieHistory = MutableLiveData<List<HistorySearchMovie>>()
    val propertiesMovieHistory: LiveData<List<HistorySearchMovie>>
        get() = _propertiesMovieHistory

    /**
     * Contains the id of the movie the user want to see the detail of
     */
    private val _movieId = MutableLiveData<Int>()
    val movieId: LiveData<Int>
        get() = _movieId

    init {
        getNFDBPropertiesMovieHistory()
    }

    private fun getNFDBPropertiesMovieHistory() {
        viewModelScope.launch {
            _propertiesMovieHistory.value = getAll()
        }
    }

    /**
     * Get the result of the research from the user
     * @param query the research of the user
     */
    fun getMoviesWithQuery(query: String) {
        viewModelScope.launch {
            try {
                _propertiesMoviesSearch.value = TheMovieDBApi.retrofitService.getSearchMovie(
                    query,
                    NUM_PAGE
                )
            } catch (e: Exception) {
                Log.e("SearchMovieViewModel", "ERROR : ${e.message}")
            }
        }
    }

    /**
     * Change the layout of the interface to see the detail of the movie
     * @param movie the movie the user want to see the detail of
     */
    fun changeDetailMovieLayout(movie: Movie) {
        Log.i("changeDetailMovieLayout", "changeDetailMovieLayout called")
        val newHistorySearchMovie = HistorySearchMovie(movie.id, movie.posterPath, movie.title)
        Log.i("changeDetailMovieLayout", "newHistorySearchMovie : $newHistorySearchMovie")
        viewModelScope.launch {
            val existHistorySearchMovie = getHistoryWithMovieId(movie.id)
            Log.i("changeDetailMovieLayout", "existHistorySearchMovie : $existHistorySearchMovie")
            if (existHistorySearchMovie != null && existHistorySearchMovie.idMovie == newHistorySearchMovie.idMovie) {
                Log.i("changeDetailMovieLayout", "contains")
                update(movie.id)
            } else {
                Log.i("changeDetailMovieLayout", "Do not contains")
                insert(newHistorySearchMovie)
            }
            _movieId.value = movie.id
        }
    }

    /**
     * Set the movie id to 0 when the navigation is done
     */
    fun changeDetailMovieLayoutDone() {
        _movieId.value = 0
    }

    private suspend fun insert(historySearchMovie: HistorySearchMovie) {
        dataSource.insert(historySearchMovie)
    }

    private suspend fun update(movieId: Int) {
        dataSource.update(movieId, System.currentTimeMillis())
    }

    private suspend fun getAll(): List<HistorySearchMovie> {
        return dataSource.getAll()
    }

    private suspend fun getHistoryWithMovieId(movieId: Int): HistorySearchMovie? {
        return dataSource.getHistoryWithMovieId(movieId)
    }

    /**
     * Set the movie id to the same of one of the history to see all the detail
     * @param movie the movie from the history of research
     */
    fun changeDetailMovieLayoutWithHistory(movie: HistorySearchMovie) {
        viewModelScope.launch {
            update(movie.idMovie)
            _movieId.value = movie.idMovie
        }
    }
}