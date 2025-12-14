package com.example.nfdb.account

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.example.nfdb.database.HistorySearchMovieDao
import com.example.nfdb.database.HistorySearchPeopleDao
import com.example.nfdb.network.AccountProperty
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.LogoutProperty
import com.example.nfdb.network.TheMovieDBApi
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.lang.Exception

/**
 * View model of the fragment detail account
 */
class AccountViewModel(
    private val dataSourceHistoryMovie: HistorySearchMovieDao,
    private val dataSourceHistoryActor: HistorySearchPeopleDao,
    application: Application
) : AndroidViewModel(application) {

    companion object {
        /**
         * The first page of the discover movie when navigate to see all movie
         */
        private const val NUM_PAGE = 1
    }

    /**
     * Event that handle if the button logout for the guest account is pressed or not
     */
    private val _eventLogoutGuestPressed = MutableLiveData<Boolean>()
    val eventLogoutGuestPressed: LiveData<Boolean>
        get() = _eventLogoutGuestPressed

    /**
     * Event that handle if the button logout for the login account is pressed or not
     */
    private val _eventLogoutLoginPressed = MutableLiveData<Boolean>()
    val eventLogoutLoginPressed: LiveData<Boolean>
        get() = _eventLogoutLoginPressed

    /**
     * Event that handle if the user is navigating into another fragment see all watchlist or not
     */
    private val _eventChangeLayoutWatchList = MutableLiveData<Boolean>()
    val eventChangeLayoutWatchList: LiveData<Boolean>
        get() = _eventChangeLayoutWatchList

    /**
     * Contains all the detail of the current account login
     */
    private val _propertiesAccount = MutableLiveData<AccountProperty>()
    val propertiesAccount: LiveData<AccountProperty>
        get() = _propertiesAccount

    /**
     * Contains the result of the logout request
     */
    private val _propertiesLogout = MutableLiveData<LogoutProperty>()
    val propertiesLogout: LiveData<LogoutProperty>
        get() = _propertiesLogout

    /**
     * Event that handle if the user is disconnecting from his account or not
     */
    private val _eventLogoutGuest = MutableLiveData<Boolean?>()
    val eventLogoutGuest: LiveData<Boolean?>
        get() = _eventLogoutGuest

    /**
     * Contains all the properties of the favorite movies of the account user
     */
    private val _propertiesFavoriteMovie = MutableLiveData<DiscoverMovieProperty>()
    val propertiesFavoriteMovie: LiveData<DiscoverMovieProperty>
        get() = _propertiesFavoriteMovie

    /**
     * Event that handle if the user is navigating into another fragment see all favorite or not
     */
    private val _eventChangeLayoutFavorite = MutableLiveData<Boolean>()
    val eventChangeLayoutFavorite: LiveData<Boolean>
        get() = _eventChangeLayoutFavorite

    /**
     * Contains all the properties of the rated movies of the account user
     */
    private val _propertiesRatedMovie = MutableLiveData<DiscoverMovieProperty>()
    val propertiesRatedMovie: LiveData<DiscoverMovieProperty>
        get() = _propertiesRatedMovie

    /**
     * Contains all the properties of the watchlist movies of the account user
     */
    private val _propertiesWatchListMovie = MutableLiveData<DiscoverMovieProperty>()
    val propertiesWatchListMovie: LiveData<DiscoverMovieProperty>
        get() = _propertiesWatchListMovie

    /**
     * Event that handle if the user is navigating into another fragment see all rated or not
     */
    private val _eventChangeLayoutRated = MutableLiveData<Boolean>()
    val eventChangeLayoutRated: LiveData<Boolean>
        get() = _eventChangeLayoutRated

    /**
     * Contains the current session if of the user account
     */
    private val _sessionId = MutableLiveData<String>()
    val sessionId: LiveData<String>
        get() = _sessionId

    init {
        _sessionId.value = "guest"
    }


    /**
     * Get all the detail of the current account with the session id given
     * @param sessionId the current session id
     */
    fun getTheMovieDBAccount(sessionId: String?) {
        sessionId?.let {
            viewModelScope.launch {
                try {
                    Log.i("AccountViewModel", "getTheMovieDBAccount called")
                    _sessionId.value = it
                    _propertiesAccount.value =
                        TheMovieDBApi.retrofitService.getAccountDetail(it)
                } catch (e: Exception) {
                    Log.e("AccountViewModel", "getTheMovieDBAccount ERROR : ${e.message}")
                }
            }
        }
    }

    /**
     * Get all the favorite movies of a current user account
     */
    fun getTheMovieDBFavoriteMovie() {
        _sessionId.value?.let { sessionId ->
            viewModelScope.launch {
                try {
                    Log.i(
                        "AccountViewModel",
                        "getTheMovieDBFavoriteMovie called : ${propertiesAccount.value!!.id}"
                    )
                    _propertiesFavoriteMovie.value =
                        TheMovieDBApi.retrofitService.getFavoriteMovies(
                            _propertiesAccount.value!!.id,
                            sessionId,
                            NUM_PAGE
                        )
                    _eventChangeLayoutFavorite.value = true
                    Log.i("AccountViewModel", "getTheMovieDBFavoriteMovie end")
                } catch (e: Exception) {
                    Log.e("AccountViewModel", "getTheMovieDBFavoriteMovie ERROR : ${e.message}")
                }
            }
        }
    }

    /**
     * Set the event eventChangeLayoutFavorite to false when navigating is done
     */
    fun changeLayoutSeeAllMovieFavoriteDone() {
        _eventChangeLayoutFavorite.value = false
    }

    /**
     * Delete the current session of the account user from the api and logout the account from the application
     */
    fun logoutAccount() {
        _sessionId.value.let { sessionId ->
            viewModelScope.launch {
                try {
                    Log.i("AccountViewModel", "logoutAccount called")
                    val jsonObject = JSONObject()
                    jsonObject.put("session_id", sessionId)
                    Log.i("AccountViewModel", "jsonObject : $jsonObject")
                    val requestBody =
                        jsonObject.toString().toRequestBody("application/json".toMediaTypeOrNull())
                    _propertiesLogout.value =
                        TheMovieDBApi.retrofitService.logoutSessionId(requestBody)
                    dataSourceHistoryActor.clear()
                    dataSourceHistoryMovie.clear()
                    _eventLogoutLoginPressed.value = false
                    Log.i("AccountViewModel", "End")
                } catch (e: Exception) {
                    Log.e("AccountViewModel", "ERROR : ${e.message}")
                }
            }
        }
    }

    /**
     * Set the event eventLogoutGuestPressed to true if the button logout guest is pressed
     */
    fun onLogoutGuestPressed() {
        _eventLogoutGuestPressed.value = true
    }

    /**
     * Set the event eventLogoutLoginPressed to true if the button logout login is pressed
     */
    fun onLogoutLoginPressed() {
        _eventLogoutLoginPressed.value = true
    }

    /**
     * Remove the current session guest from the application and clear the history database for person and movies
     */
    fun logoutGuest() {
        viewModelScope.launch {
            _eventLogoutGuestPressed.value = false
            _eventLogoutGuest.value = true
            dataSourceHistoryActor.clear()
            dataSourceHistoryMovie.clear()
        }
    }

    /**
     * Get the rated movies from the current account user
     */
    fun getTheMovieDBRatedMovie() {
        _sessionId.value?.let { sessionId ->
            viewModelScope.launch {
                try {
                    Log.i("AccountViewModel", "getTheMovieDBRatedMovie called")
                    _propertiesRatedMovie.value = TheMovieDBApi.retrofitService.getRatedMovies(
                        _propertiesAccount.value!!.id,
                        sessionId,
                        NUM_PAGE
                    )
                    _eventChangeLayoutRated.value = true
                    Log.i("AccountViewModel", "getTheMovieDBRatedMovie End")
                } catch (e: Exception) {
                    Log.e("AccountViewModel", "ERROR : ${e.message}")
                }
            }
        }
    }

    /**
     * Set the event eventChangeLayoutRated to false when navigating is done
     */
    fun changeLayoutSeeAllMovieRatedDone() {
        _eventChangeLayoutRated.value = false
    }

    /**
     * Get the watchlist movies from the current account user
     */
    fun getTheMovieDBWatchListMovie() {
        _sessionId.value?.let { sessionId ->
            viewModelScope.launch {
                try {
                    Log.i("AccountViewModel", "getTheMovieDBWatchListMovie called")
                    _propertiesWatchListMovie.value =
                        TheMovieDBApi.retrofitService.getWatchListMovies(
                            _propertiesAccount.value!!.id,
                            sessionId,
                            NUM_PAGE
                        )
                    _eventChangeLayoutWatchList.value = true
                    Log.i("AccountViewModel", "getTheMovieDBWatchListMovie end")
                } catch (e: Exception) {
                    Log.e("AccountViewModel", "getTheMovieDBWatchListMovie ERROR : ${e.message}")
                }
            }
        }
    }

    /**
     * Set the event eventChangeLayoutWatchList to false when navigating is done
     */
    fun changeLayoutSeeAllMovieWatchListDone() {
        _eventChangeLayoutWatchList.value = false
    }
}