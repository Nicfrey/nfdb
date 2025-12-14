package com.example.nfdb.discover

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nfdb.network.DiscoverActorProperty
import com.example.nfdb.network.detail.Cast
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.Movie
import com.example.nfdb.network.TheMovieDBApi
import kotlinx.coroutines.launch
import java.lang.Exception

/**
 * View model of the discovery movies and actors
 */
class DiscoverViewModel : ViewModel() {

    companion object {
        /**
         * The default number page of the DiscoverMovieProperty
         */
        private const val NUM_PAGE = 1
    }

    /**
     * Event that handle if the user want to see all the movie with type Discover
     */
    private val _eventSeeAllDiscoverMovie = MutableLiveData<Boolean>()
    val eventSeeAllDiscoverMovie: LiveData<Boolean>
        get() = _eventSeeAllDiscoverMovie

    /**
     * Event that handle if the user want to see all the movie with type Popular
     */
    private val _eventSeeAllPopularMovie = MutableLiveData<Boolean>()
    val eventSeeAllPopularMovie: LiveData<Boolean>
        get() = _eventSeeAllPopularMovie

    /**
     * Event that handle if the user want to see all the movie with type Top rated
     */
    private val _eventSeeAllTopRatedMovie = MutableLiveData<Boolean>()
    val eventSeeAllTopRatedMovie: LiveData<Boolean>
        get() = _eventSeeAllTopRatedMovie

    /**
     * Event that handle if the user want to see all the popular actors
     */
    private val _eventSeeAllPopularActor = MutableLiveData<Boolean>()
    val eventSeeAllPopularActor: LiveData<Boolean>
        get() = _eventSeeAllPopularActor

    /**
     * Contains the properties of the movies of type Discover
     */
    private val _propertiesDiscoverMovies = MutableLiveData<DiscoverMovieProperty>()
    val propertiesDiscoverMovies: LiveData<DiscoverMovieProperty>
        get() = _propertiesDiscoverMovies

    /**
     * Contains the properties of the movies of type Popular
     */
    private val _propertiesPopularMovies = MutableLiveData<DiscoverMovieProperty>()
    val propertiesPopularMovies: LiveData<DiscoverMovieProperty>
        get() = _propertiesPopularMovies

    /**
     * Contains the properties of the movies of type Top rated
     */
    private val _propertiesTopRatedMovies = MutableLiveData<DiscoverMovieProperty>()
    val propertiesTopRatedMovies: LiveData<DiscoverMovieProperty>
        get() = _propertiesTopRatedMovies

    /**
     * Contains the properties of the popular actors
     */
    private val _propertiesPopularActor = MutableLiveData<DiscoverActorProperty>()
    val propertiesPopularActor: LiveData<DiscoverActorProperty>
        get() = _propertiesPopularActor

    /**
     * Event that handle if the user want to see the detail of a movie or not
     */
    private val _eventGetMovieId = MutableLiveData<Boolean>()
    val eventGetMovieId: LiveData<Boolean>
        get() = _eventGetMovieId

    /**
     * Contains the movie id the user want to see the detail of
     */
    private val _movieId = MutableLiveData<Int>()
    val movieId: LiveData<Int>
        get() = _movieId

    /**
     * Contains the person id the user want to see the detail of
     */
    private val _personId = MutableLiveData<Int>()
    val personId: LiveData<Int>
        get() = _personId

    init {
        Log.i("DiscoverViewModel", "Init enter")
        getMovieDBMovieDiscover()
        getMovieDBMoviePopular()
        getMovieDBMovieTopRated()
        getMovieDBActorPopular()
        Log.i("DiscoverViewModel", "Init end")
    }

    private fun getMovieDBActorPopular() {
        viewModelScope.launch {
            try {
                Log.i("DiscoverViewModel", "getMovieDBActorPopular enter")
                _propertiesPopularActor.value =
                    TheMovieDBApi.retrofitService.getPopularActors(NUM_PAGE)
                Log.i(
                    "DiscoverViewModel",
                    "getMovieDBActorPopular end : Success : Actors retrieved"
                )
            } catch (e: Exception) {
                Log.i("DiscoverViewModel", "getMovieDBActorPopular end : Failure : ${e.message}")

            }
        }
    }

    private fun getMovieDBMovieTopRated() {
        viewModelScope.launch {
            try {
                Log.i("DiscoverViewModel", "getMovieDBMovieTopRated enter")
                _propertiesTopRatedMovies.value =
                    TheMovieDBApi.retrofitService.getTopRatedMovies(NUM_PAGE)
                Log.i(
                    "DiscoverViewModel",
                    "getMovieDBMovieTopRated end : Success : Movies retrieved"
                )
            } catch (e: Exception) {
                Log.i("DiscoverViewModel", "getMovieDBMovieTopRated end : Failure : ${e.message}")
            }
        }
    }


    private fun getMovieDBMovieDiscover() {
        viewModelScope.launch {
            try {
                Log.i("DiscoverViewModel", "getMovieDBMovieDiscover enter")
                _propertiesDiscoverMovies.value =
                    TheMovieDBApi.retrofitService.getDiscoverMovies(NUM_PAGE)
                Log.i(
                    "DiscoverViewModel",
                    "getMovieDBMovieDiscover end : Success : Movies retrieved"
                )
            } catch (e: Exception) {
                Log.i("DiscoverViewModel", "getMovieDBMovieDiscover end : Failure : ${e.message}")
            }
        }
    }

    private fun getMovieDBMoviePopular() {
        viewModelScope.launch {
            try {
                Log.i("DiscoverViewModel", "getMovieDBMoviePopular enter")
                _propertiesPopularMovies.value =
                    TheMovieDBApi.retrofitService.getPopularMovies(NUM_PAGE)
                Log.i(
                    "DiscoverViewModel",
                    "getMovieDBMoviePopular end : Success : Movies Retrieved"
                )
            } catch (e: Exception) {
                Log.i("DiscoverViewModel", "getMovieDBMoviePopular end : Failure : ${e.message}")

            }
        }
    }

    /**
     * Set the movie id to the movie id given in param and the event movie id to true
     * @param movie the movie the user want to see the detail of
     */
    fun changeDetailMovieLayout(movie: Movie) {
        Log.i("DiscoverViewModel", "changeDetailMovieLayout Called")
        _movieId.value = movie.id
        _eventGetMovieId.value = true
        Log.i("DiscoverViewModel", "changeDetailMovieLayout End")
    }

    /**
     * Set the eventGetMovieId to false when navigating is done
     */
    fun changeDetailMovieLayoutDone() {
        _eventGetMovieId.value = false
    }

    /**
     * Set the person id to the person id given in param
     * @param cast the actor the user want to see the detail of
     */
    fun changeDetailPersonLayout(cast: Cast) {
        Log.i("DiscoverViewModel", "changeDetailPersonLayout Called")
        _personId.value = cast.id
        Log.i("DiscoverViewModel", "changeDetailPersonLayout End")
    }

    /**
     * Set the person id to 0 when navigating is done
     */
    fun changeDetailPersonLayoutDone() {
        _personId.value = 0
    }

    /**
     * Set the eventSeeAllDiscoverMovie to true when navigating the user pressed the see all button for discover movie
     */
    fun navigateToSeeAllMovieDiscover() {
        _eventSeeAllDiscoverMovie.value = true
    }

    /**
     * Set the eventSeeAllDiscoverMovie to false when navigating is done
     */
    fun navigateToSeeAllMovieDiscoverDone() {
        _eventSeeAllDiscoverMovie.value = false
    }

    /**
     * Set the eventSeeAllPopularMovie to true when navigating the user pressed the see all button for popular movie
     */
    fun navigateToSeeAllMoviePopular() {
        _eventSeeAllPopularMovie.value = true
    }

    /**
     * Set the eventSeeAllPopularMovie to false when navigating is done
     */
    fun navigateToSeeAllMoviePopularDone() {
        _eventSeeAllPopularMovie.value = false
    }

    /**
     * Set the eventSeeAllTopRatedMovie to true when navigating the user pressed the see all button for top rated movie
     */
    fun navigateToSeeAllTopRatedMovie() {
        _eventSeeAllTopRatedMovie.value = true
    }

    /**
     * Set the eventSeeAllTopRatedMovie to false when navigating is done
     */
    fun navigateToSeeAllTopRatedMovieDone() {
        _eventSeeAllTopRatedMovie.value = false
    }

    /**
     * Set the eventSeeAllPopularActor to true when navigating the user pressed the see all button for popular actor
     */
    fun navigateToSeeAllPopularActors(){
        _eventSeeAllPopularActor.value = true
    }

    /**
     * Set the eventSeeAllPopularActor to false when navigating is done
     */
    fun navigateToSeeAllPopularActorsDone(){
        _eventSeeAllPopularActor.value = false
    }
}