package com.example.nfdb.title

import android.util.Log
import android.widget.EditText
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nfdb.network.GuestProperty
import com.example.nfdb.network.SessionProperty
import com.example.nfdb.network.TheMovieDBApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.lang.Exception

/**
 * View model of the title page
 */
class TitleViewModel : ViewModel() {


    /**
     * Contains the property of the guest session
     */
    private val _guestProperty = MutableLiveData<GuestProperty>()
    val guestProperty: LiveData<GuestProperty>
        get() = _guestProperty

    /**
     * Event that handle if the the user want to connect with guest session or not
     */
    private val _eventCreatingGuest = MutableLiveData<Boolean>()
    val eventCreatingGuest: LiveData<Boolean>
        get() = _eventCreatingGuest

    /**
     * Contains the property of the login session
     */
    private val _sessionProperty = MutableLiveData<SessionProperty>()
    val sessionProperty: LiveData<SessionProperty>
        get() = _sessionProperty

    /**
     * Event that handle if the user want to create a session with an existing account
     */
    private val _eventCreateSession = MutableLiveData<Boolean?>()
    val eventCreateSession: LiveData<Boolean?>
        get() = _eventCreateSession

    /**
     * Connect the user with the correct username and the correct password
     */
    fun onConnect(usernameText: EditText, passwordText: EditText) {
        Log.i("TitleViewModel", "OnConnect Enter")
        val username = usernameText.text
        val password = passwordText.text
        viewModelScope.launch {
            try {
                if (username.isNotEmpty() && password.isNotEmpty()) {
                    Log.i("TitleViewModel", "NotEmpty both")
                    val resultToken = TheMovieDBApi.retrofitService.getNewToken()
                    val jsonObjectLogin = JSONObject()
                    jsonObjectLogin.put("username", username)
                    jsonObjectLogin.put("password", password)
                    jsonObjectLogin.put("request_token", resultToken.requestToken)

                    val requestBodyLogin =
                        jsonObjectLogin.toString()
                            .toRequestBody("application/json".toMediaTypeOrNull())

                    val response =
                        TheMovieDBApi.retrofitService.createSessionWithLogin(requestBodyLogin)
                    Log.d("TitleViewModel", "responseSession : $response")

                    val jsonObjectSession = JSONObject()
                    jsonObjectSession.put("request_token", response.requestToken)

                    val requestBodySession = jsonObjectSession.toString()
                        .toRequestBody("application/json".toMediaTypeOrNull())
                    _sessionProperty.value =
                        TheMovieDBApi.retrofitService.createSessionId(requestBodySession)
                    Log.d("TitleViewModel", "responseSession : ${_sessionProperty.value}")
                    _eventCreateSession.value = true
                }
            } catch (e: Exception) {
                Log.e("TitleViewModel", "onConnect ERROR : ${e.message}")
                _eventCreateSession.value = false
            }
        }
    }

    /**
     * Connect a user with a created session guest
     */
    fun createGuest() {
        viewModelScope.launch {
            try {
                Log.i("TitleViewModel", "Enter createGuest")
                _guestProperty.value = TheMovieDBApi.retrofitService.createGuest()
                Log.i("TitleViewModel", "After call api")
                _eventCreatingGuest.value = true
            } catch (e: Exception) {
                Log.e("TitleViewModel", "Error : ${e.message}")
            }
        }
    }


    /**
     * Set the eventCreateSession to true if a session with account already exist
     */
    fun sessionAlreadyCreated() {
        _eventCreateSession.value = true
    }

    /**
     * Set the eventCreatingGuest to true if a session with account already exist
     */
    fun guestAlreadyCreated() {
        _eventCreatingGuest.value = true
    }
}
