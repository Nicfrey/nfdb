package com.example.nfdb.seeAll.movie

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.Movie
import com.example.nfdb.network.MovieType
import com.example.nfdb.network.TheMovieDBApi
import kotlinx.coroutines.launch

/**
 * View model of see all movies
 */
class SeeAllMovieViewModel(
    discoverMovieProperty: DiscoverMovieProperty,
    private val movieType: MovieType,
    private val recommendationMovieId: Int,
    private val accountId: Int
) : ViewModel() {


    /**
     * Contains the property of the current page to display
     */
    private val _propertiesPageMovie = MutableLiveData<Int>()
    val propertiesPageMovie: LiveData<Int>
        get() = _propertiesPageMovie

    /**
     * Contains the property of the list of movies to display
     */
    private val _propertiesMovies = MutableLiveData<List<Movie>>()
    val propertiesMovies: LiveData<List<Movie>>
        get() = _propertiesMovies

    /**
     * Contains the property of the total page of the result
     */
    private val _propertiesTotalPage = MutableLiveData<Int>()
    val propertiesTotalPage: LiveData<Int>
        get() = _propertiesTotalPage

    /**
     * Contains the movie id the user want to see the detail of
     */
    private val _movieId = MutableLiveData<Int>()
    val movieId: LiveData<Int>
        get() = _movieId

    /**
     * The current session id of the user if it exits
     */
    private val _sessionId = MutableLiveData<String>()

    init {
        Log.i("SeeAllMovieViewModel", "Init Enter")
        Log.i("SeeAllMovieViewModel", "recommendationMovieId : $recommendationMovieId")
        _propertiesPageMovie.value = discoverMovieProperty.page
        _propertiesMovies.value = discoverMovieProperty.results
        _propertiesTotalPage.value = discoverMovieProperty.totalPages
        Log.i("SeeAllMovieViewModel", "Init End")
    }

    /**
     * See the next page of the list of movies
     */
    fun nextPage() {
        viewModelScope.launch {
            when (movieType) {
                MovieType.DISCOVER -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getDiscoverMovies(
                            (_propertiesPageMovie.value?.plus(
                                1
                            ))
                        ).results
                }
                MovieType.POPULAR -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getPopularMovies(
                            (_propertiesPageMovie.value?.plus(
                                1
                            ))
                        ).results
                }
                MovieType.TOP_RATED -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getTopRatedMovies(
                            (_propertiesPageMovie.value?.plus(
                                1
                            ))
                        ).results
                }
                MovieType.RECOMMENDATION -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getRecommendationMovie(
                            recommendationMovieId,
                            (_propertiesPageMovie.value?.plus(1))
                        ).results
                }
                MovieType.FAVORITE_ACCOUNT -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getFavoriteMovies(
                            accountId,
                            _sessionId.value!!,
                            _propertiesPageMovie.value?.plus(1)
                        ).results
                }
                MovieType.RATED_ACCOUNT -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getRatedMovies(
                            accountId,
                            _sessionId.value!!,
                            _propertiesPageMovie.value?.plus(1)
                        ).results
                }
                MovieType.WATCHLIST -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getWatchListMovies(
                            accountId,
                            _sessionId.value!!,
                            _propertiesPageMovie.value?.plus(1)
                        ).results
                }
            }
            _propertiesPageMovie.value = _propertiesPageMovie.value?.plus(1)
        }
    }

    /**
     * See the previous page of the list of movie
     */
    fun previousPage() {
        viewModelScope.launch {
            when (movieType) {
                MovieType.DISCOVER -> {
                    _propertiesMovies.value = TheMovieDBApi.retrofitService.getDiscoverMovies(
                        (_propertiesPageMovie.value?.minus(1))
                    ).results
                }
                MovieType.POPULAR -> {
                    _propertiesMovies.value = TheMovieDBApi.retrofitService.getPopularMovies(
                        (_propertiesPageMovie.value?.minus(1))
                    ).results
                }
                MovieType.TOP_RATED -> {
                    _propertiesMovies.value = TheMovieDBApi.retrofitService.getTopRatedMovies(
                        (_propertiesPageMovie.value?.minus(1))
                    ).results
                }
                MovieType.RECOMMENDATION -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getRecommendationMovie(
                            recommendationMovieId,
                            (_propertiesPageMovie.value?.minus(1))
                        ).results
                }
                MovieType.FAVORITE_ACCOUNT -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getFavoriteMovies(
                            accountId,
                            _sessionId.value!!,
                            _propertiesPageMovie.value?.minus(1)
                        ).results
                }
                MovieType.RATED_ACCOUNT -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getRatedMovies(
                            accountId,
                            _sessionId.value!!,
                            _propertiesPageMovie.value?.minus(1)
                        ).results
                }
                MovieType.WATCHLIST -> {
                    _propertiesMovies.value =
                        TheMovieDBApi.retrofitService.getWatchListMovies(
                            accountId,
                            _sessionId.value!!,
                            _propertiesPageMovie.value?.minus(1)
                        ).results
                }
            }
            _propertiesPageMovie.value = _propertiesPageMovie.value?.minus(1)
        }
    }

    /**
     * Set the movie id to see the detail of the movie given
     * @param movie the movie the user want to see the detail of
     */
    fun changeDetailMovieLayout(movie: Movie) {
        Log.i("SeeAllMovieViewModel", "changeDetailMovieLayout Enter")
        _movieId.value = movie.id
        Log.i("SeeAllMovieViewModel", "changeDetailMovieLayout End")
    }

    /**
     * Set the movie id to 0 when the navigation is done
     */
    fun changeDetailMovieLayoutDone() {
        _movieId.value = 0
    }

    /**
     * Set the session id with the date given
     * @param sessionId the session id (null or not)
     */
    fun setSessionId(sessionId: String?) {
        sessionId?.let {
            _sessionId.value = it
        }
    }
}