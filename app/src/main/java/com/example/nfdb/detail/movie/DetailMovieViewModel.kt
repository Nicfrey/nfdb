package com.example.nfdb.detail.movie

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nfdb.network.*
import com.example.nfdb.network.detail.Cast
import com.example.nfdb.network.detail.DetailCastProperty
import com.example.nfdb.network.detail.DetailMovieProperty
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.lang.Exception

/**
 * View model of the detail of a movie
 */
class DetailMovieViewModel(movieId: Int) : ViewModel() {

    companion object {
        /**
         * The default number page for the DiscoverMovieProperty
         */
        private const val NUM_PAGE: Int = 1
    }

    /**
     * Contains the properties of the current movie with all the detail
     */
    private val _propertiesMovie = MutableLiveData<DetailMovieProperty>()
    val propertiesMovie: LiveData<DetailMovieProperty>
        get() = _propertiesMovie

    /**
     * Contains the properties of the cast of the current movie
     */
    private val _propertiesCasts = MutableLiveData<DetailCastProperty>()
    val propertiesCasts: LiveData<DetailCastProperty>
        get() = _propertiesCasts

    /**
     * Contains the properties of all the recommended movie for the current movie
     */
    private val _propertiesRecommendations = MutableLiveData<DiscoverMovieProperty>()
    val propertiesRecommendation: LiveData<DiscoverMovieProperty>
        get() = _propertiesRecommendations

    /**
     * Event that handle if the user is navigating to another fragment detail movie
     */
    private val _eventChangeLayoutMovie = MutableLiveData<Boolean>()
    val eventChangeLayoutMovie: LiveData<Boolean>
        get() = _eventChangeLayoutMovie

    /**
     * Event that handle if the user is navigating to another fragment see all recommendation
     */
    private val _eventChangeLayoutRecommendation = MutableLiveData<Boolean>()
    val eventChangeLayoutRecommendation: LiveData<Boolean>
        get() = _eventChangeLayoutRecommendation

    /**
     * Event that handle if the user is navigating to another fragment see detail credits
     */
    private val _eventChangeLayoutCredits = MutableLiveData<Boolean>()
    val eventChangeLayoutCredits: LiveData<Boolean>
        get() = _eventChangeLayoutCredits

    /**
     * Contains the current login session id or not
     */
    private val _loginSessionId = MutableLiveData<String>()
    val loginSessionId: LiveData<String>
        get() = _loginSessionId

    /**
     * Contains the current guest session id or not
     */
    private val _guestSessionId = MutableLiveData<String>()
    val guestSessionId: LiveData<String>
        get() = _guestSessionId

    /**
     * Event that handle if the button rate is pressed or not
     */
    private val _eventIsRating = MutableLiveData<Boolean>()
    val eventIsRating: LiveData<Boolean>
        get() = _eventIsRating

    /**
     * Contains the detail of the current account login
     */
    private val _propertiesAccount = MutableLiveData<AccountProperty>()
    val propertiesAccount: LiveData<AccountProperty>
        get() = _propertiesAccount

    /**
     * Contains if the current movie has been already added to the list of favorite movies of the user or not
     */
    private val _currentMovieFavorite = MutableLiveData<Boolean>()
    val currentMovieFavorite: LiveData<Boolean>
        get() = _currentMovieFavorite

    /**
     * Contains if the current movie has been already added to the list of rated movies of the user or not
     */
    private val _currentRatedMovie = MutableLiveData<Double>()
    val currentRatedMovie: LiveData<Double>
        get() = _currentRatedMovie

    /**
     * Contains if the current movie has been already added to the list of watchlist movies of the user or not
     */
    private val _currentWatchlistMovie = MutableLiveData<Boolean>()
    val currentWatchlistMovie: LiveData<Boolean>
        get() = _currentWatchlistMovie

    /**
     * Contains the id of the current movie
     */
    private val _currentMovieId = MutableLiveData<Int>()
    val currentMovieId: LiveData<Int>
        get() = _currentMovieId

    /**
     * Contains the id of the movie the user want to see the detail of
     */
    private val _movieId = MutableLiveData<Int>()
    val movieId: LiveData<Int>
        get() = _movieId

    /**
     * Contains the id of the movie the user want to see the detail of
     */
    private val _personId = MutableLiveData<Int>()
    val personId: LiveData<Int>
        get() = _personId

    init {
        Log.i("DetailMovieViewModel", "Init Enter")
        _currentMovieId.value = movieId
        getMovieDBMovieDetails(movieId)
        Log.i("DetailMovieViewModel", "Init End")
    }


    private fun getMovieDBMovieDetails(movieId: Int) {
        viewModelScope.launch {
            try {
                Log.i("DetailMovieViewModel", "Config Enter with movieId : $movieId")
                _propertiesMovie.value = TheMovieDBApi.retrofitService.getDetailsMovie(movieId)
                _propertiesCasts.value = TheMovieDBApi.retrofitService.getDetailCastMovie(movieId)
                _propertiesRecommendations.value =
                    TheMovieDBApi.retrofitService.getRecommendationMovie(movieId, NUM_PAGE)
                Log.i("DetailMovieViewModel", "Config End : Movie retrieved")
                Log.i(
                    "DetailMovieViewModel",
                    "Config End : rating : ${_propertiesMovie.value?.rating}"
                )
            } catch (e: Exception) {
                Log.e("DetailMovieViewModel", "ERROR : ${e.message}")
            }
        }
    }

    /**
     * Get all the detail of the current account session
     * @param sessionId the current session account id
     */
    fun getTheMovieDBAccount(sessionId: String) {
        viewModelScope.launch {
            try {
                Log.i("DetailMovieViewModel", "getTheMovieDBAccount called")
                _loginSessionId.value = sessionId
                _propertiesAccount.value =
                    TheMovieDBApi.retrofitService.getAccountDetail(sessionId)
                Log.i("DetailMovieViewModel", "getTheMovieDBAccount End")
            } catch (e: Exception) {
                Log.e("DetailMovieViewModel", "getTheMovieDBAccount ERROR : ${e.message}")
            }

        }
    }

    /**
     * Rate the current movie with the data in param
     * @param rate the rate of the current movie
     */
    fun theMovieDBRateMovie(rate: Double) {
        // if the user is a guest
        _guestSessionId.value?.let { _sessionId ->
            viewModelScope.launch {
                try {
                    Log.i("DetailMovieViewModel", "TheMovieDBRateMovie for guest called")
                    Log.i(
                        "DetailMovieViewModel",
                        "TheMovieDBRateMovie guestSessionId : $_sessionId"
                    )
                    Log.i("DetailMovieViewModel", "TheMovieDBRateMovie movieId : ${_currentMovieId.value}")
                    val jsonObject = JSONObject()
                    jsonObject.put("value", rate)
                    Log.i("DetailMovieViewModel", "jsonObject : $jsonObject")
                    val requestBody =
                        jsonObject.toString().toRequestBody("application/json".toMediaTypeOrNull())
                    val result = TheMovieDBApi.retrofitService.rateMovie(
                        _currentMovieId.value!!,
                        _sessionId,
                        null,
                        requestBody
                    )
                    _currentRatedMovie.value = rate
                    _eventIsRating.value = false
                    Log.i("DetailMovieViewModel", "TheMovieDBRateMovie result : $result")
                } catch (e: Exception) {
                    Log.e("DetailMovieViewModel", "Guest ERROR : ${e.message}")
                }
            }
        }
        // if the user is not a guest
        _loginSessionId.value?.let { _sessionId ->
            viewModelScope.launch {
                try {
                    Log.i("DetailMovieViewModel", "TheMovieDBRateMovie for account called")
                    Log.i("DetailMovieViewModel", "TheMovieDBRateMovie sessionId : $_sessionId")
                    Log.i("DetailMovieViewModel", "TheMovieDBRateMovie movieId : ${_currentMovieId.value}")
                    val jsonObject = JSONObject()
                    jsonObject.put("value", rate)
                    Log.i("DetailMovieViewModel", "jsonObject : $jsonObject")
                    val requestBody =
                        jsonObject.toString().toRequestBody("application/json".toMediaTypeOrNull())
                    val result = TheMovieDBApi.retrofitService.rateMovie(
                        _currentMovieId.value!!,
                        null,
                        _sessionId,
                        requestBody
                    )
                    _currentRatedMovie.value = rate
                    _eventIsRating.value = false
                    Log.i("DetailMovieViewModel", "TheMovieDBRateMovie result : $result")
                } catch (e: Exception) {
                    Log.e("DetailMovieViewModel", " Login ERROR : ${e.message}")
                }
            }
        }
    }

    /**
     * Set the movie id of the movie the user want to see the detail of
     * @param movie the movie the user want to see the detail of
     */
    fun changeLayoutMovie(movie: Movie) {
        Log.i("DetailMovieViewModel", "ChangeLayoutMovie Called")
        _movieId.value = movie.id
        _eventChangeLayoutMovie.value = true
        Log.i("DetailMovieViewModel", "ChangeLayoutMovie End")
    }

    /**
     * Set the person if of the person the user want to see the detail of
     * @param person the person the user want to see the detail of
     */
    fun changeLayoutPerson(person: Cast) {
        Log.i("DetailMovieViewModel", "ChangeLayoutPerson Called")
        _personId.value = person.id
        Log.i("DetailMovieViewModel", "ChangeLayoutPerson End")
    }

    /**
     * Set the eventChangeLayoutMovie to false when navigating is done
     */
    fun changeLayoutMovieDone() {
        _eventChangeLayoutMovie.value = false
    }

    /**
     * Set the person id to 0 when navigating is done
     */
    fun changeLayoutPersonDone() {
        _personId.value = 0
    }

    /**
     * Get if the current movie is in the favorite list of the user
     */
    fun getCurrentFavoriteMovie() {
        viewModelScope.launch {
            try {
                Log.i("DetailMovieViewModel", "getTheMovieDBFavoriteMovie called")
                var resultApi = TheMovieDBApi.retrofitService.getFavoriteMovies(
                    _propertiesAccount.value!!.id,
                    _loginSessionId.value!!,
                    NUM_PAGE
                )
                val totalPage = resultApi.totalPages
                var isFavorite = false
                for (i in NUM_PAGE..totalPage) {
                    when (i) {
                        1 -> {
                            for (movie in resultApi.results) {
                                if (movie.id == _currentMovieId.value) {
                                    isFavorite = true
                                }
                            }
                        }
                        else -> {
                            resultApi = TheMovieDBApi.retrofitService.getFavoriteMovies(
                                _propertiesAccount.value!!.id,
                                _loginSessionId.value!!,
                                i
                            )
                            for (movie in resultApi.results) {
                                if (movie.id == _currentMovieId.value) {
                                    isFavorite = true
                                }
                            }
                        }
                    }
                }
                _currentMovieFavorite.value = isFavorite
                Log.i("DetailMovieViewModel", "getTheMovieDBFavoriteMovie end")
            } catch (e: Exception) {
                Log.e("DetailMovieViewModel", "getTheMovieDBFavoriteMovie ERROR : ${e.message}")
            }
        }
    }

    /**
     * Get if the current movie is in the watchlist movies of the user
     */
    fun getCurrentWatchlistMovie() {
        viewModelScope.launch {
            try {
                Log.i("DetailMovieViewModel", "getCurrentWatchlistMovie called")
                var resultApi = TheMovieDBApi.retrofitService.getWatchListMovies(
                    _propertiesAccount.value!!.id,
                    _loginSessionId.value!!,
                    NUM_PAGE
                )
                val totalPage = resultApi.totalPages
                var isWatchListed = false
                for (i in NUM_PAGE..totalPage) {
                    when (i) {
                        1 -> {
                            for (movie in resultApi.results) {
                                if (movie.id == _currentMovieId.value) {
                                    isWatchListed = true
                                }
                            }
                        }
                        else -> {
                            resultApi = TheMovieDBApi.retrofitService.getWatchListMovies(
                                _propertiesAccount.value!!.id,
                                _loginSessionId.value!!,
                                i
                            )
                            for (movie in resultApi.results) {
                                if (movie.id == _currentMovieId.value) {
                                    isWatchListed = true
                                }
                            }
                        }
                    }
                }
                _currentWatchlistMovie.value = isWatchListed
                Log.i("DetailMovieViewModel", "getTheMovieDBFavoriteMovie end")
            } catch (e: Exception) {
                Log.e("DetailMovieViewModel", "getTheMovieDBFavoriteMovie ERROR : ${e.message}")
            }
        }
    }

    /**
     * Get if the current movie has been already rated by the user
     */
    fun getCurrentRatedMovie() {
        viewModelScope.launch {
            try {
                Log.i("DetailMovieViewModel", "getTheMovieDBRatedMovie called")
                var resultApi = TheMovieDBApi.retrofitService.getRatedMovies(
                    _propertiesAccount.value!!.id,
                    _loginSessionId.value!!,
                    NUM_PAGE
                )
                val totalPage = resultApi.totalPages
                var isRated: Double? = null
                for (i in NUM_PAGE..totalPage) {
                    when (i) {
                        1 -> {
                            for (movie in resultApi.results) {
                                if (movie.id == _currentMovieId.value) {
                                    isRated = movie.rating
                                }
                            }
                        }
                        else -> {
                            resultApi = TheMovieDBApi.retrofitService.getRatedMovies(
                                _propertiesAccount.value!!.id,
                                _loginSessionId.value!!,
                                i
                            )
                            for (movie in resultApi.results) {
                                if (movie.id == _currentMovieId.value) {
                                    isRated = movie.rating
                                }
                            }
                        }
                    }
                }
                isRated?.let {
                    _currentRatedMovie.value = it
                }
                Log.i("DetailMovieViewModel", "getTheMovieDBRatedMovie end : $isRated")
            } catch (e: Exception) {
                Log.e("DetailMovieViewModel", "getCurrentRatedMovie ERROR : ${e.message}")
            }
        }
    }


    /**
     * Add the current movie to the favorite list of the user account
     */
    fun addToFavorite() {
        _loginSessionId.value?.let { loginSessionId ->
            viewModelScope.launch {
                try {
                    Log.i("DetailMovieViewModel", "TheMovieDBAddFavorite called")
                    Log.i(
                        "DetailMovieViewModel",
                        "TheMovieDBAddFavorite sessionId : $loginSessionId"
                    )
                    Log.i(
                        "DetailMovieViewModel",
                        "TheMovieDBAddFavorite movieId : ${_currentMovieId.value}"
                    )
                    Log.i(
                        "DetailMovieViewModel",
                        "TheMovieDBAddFavorite accountId : ${_propertiesAccount.value!!.id}"
                    )

                    val jsonObject = JSONObject()
                    jsonObject.put("media_type", "movie")
                    jsonObject.put("media_id", _currentMovieId.value)
                    if (_currentMovieFavorite.value == true)
                        jsonObject.put("favorite", false)
                    if (_currentMovieFavorite.value == false)
                        jsonObject.put("favorite", true)
                    Log.i("DetailMovieViewModel", "TheMovieDBAddFavorite JsonObject : $jsonObject")

                    val requestBody =
                        jsonObject.toString().toRequestBody("application/json".toMediaTypeOrNull())
                    val result = TheMovieDBApi.retrofitService.addToFavorite(
                        _propertiesAccount.value!!.id,
                        loginSessionId,
                        requestBody
                    )
                    Log.d("DetailMovieViewModel", "result : $result")
                    Log.i("DetailMovieViewModel", "TheMovieDBAddFavorite End")
                    _currentMovieFavorite.value = _currentMovieFavorite.value != true
                } catch (e: Exception) {
                    Log.e("DetailMovieViewModel", "TheMovieDBAddFavorite ERROR : ${e.message}")
                }
            }

        }
    }

    /**
     * Add the movie to the watchlist movie of the user account
     */
    fun addToWatchlistMovie() {
        _loginSessionId.value?.let { sessionId ->
            viewModelScope.launch {
                try {
                    Log.i("DetailMovieViewModel", "TheMovieDBAddWatchlist called")
                    val jsonObject = JSONObject()
                    jsonObject.put("media_type", "movie")
                    jsonObject.put("media_id", _currentMovieId.value)
                    if (_currentWatchlistMovie.value == true)
                        jsonObject.put("watchlist", false)
                    if (_currentWatchlistMovie.value == false)
                        jsonObject.put("watchlist", true)

                    val requestBody =
                        jsonObject.toString().toRequestBody("application/json".toMediaTypeOrNull())
                    val result = TheMovieDBApi.retrofitService.addToWatchlist(
                        _propertiesAccount.value!!.id,
                        sessionId,
                        requestBody
                    )
                    _currentWatchlistMovie.value = _currentWatchlistMovie.value != true
                    Log.i("DetailMovieViewModel", "TheMovieDBAddWatchlist result : $result")
                } catch (e: Exception) {
                    Log.e("DetailMovieViewModel", "TheMovieDBAddWatchlist ERROR : ${e.message}")
                }
            }
        }
    }

    /**
     * Set the eventIsRating to true when the button rate movie is pressed
     */
    fun rateMovie() {
        _eventIsRating.value = true
    }

    /**
     * Set the eventChangeLayoutCredits to true when the user want to navigate to the credits of the movie
     */
    fun navigateToSeeDetailCredits() {
        _eventChangeLayoutCredits.value = true
    }

    /**
     * Set the eventChangeLayoutCredits to false when the navigating is done
     */
    fun navigateToSeeDetailCastDone() {
        _eventChangeLayoutCredits.value = false
    }

    /**
     * Set the guest session id with the session id given in param
     * @param sessionIdGuest the session id of the guest
     */
    fun setCurrentGuestSession(sessionIdGuest: String) {
        _guestSessionId.value = sessionIdGuest
    }

    /**
     * Set the eventChangeLayoutCredits to true when the user want to navigate to all the recommendation of the current movie
     */
    fun navigateToSeeAllRecommendation(){
        _eventChangeLayoutRecommendation.value = true
    }
    /**
     * Set the eventChangeLayoutRecommendation to false when the navigating is done
     */
    fun navigateToSeeAllRecommendationDone(){
        _eventChangeLayoutRecommendation.value = false
    }

}