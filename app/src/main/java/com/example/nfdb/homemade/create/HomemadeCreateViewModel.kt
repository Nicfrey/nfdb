package com.example.nfdb.homemade.create

import android.app.Application
import android.content.Context
import android.content.ContextWrapper
import android.util.Log
import android.widget.EditText
import android.widget.ImageView
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.database.HomemadeMovieDao
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch
import java.io.File

/**
 * View model of the fragment Homemade create
 */
class HomemadeCreateViewModel(private val dataSource: HomemadeMovieDao, application: Application) :
    AndroidViewModel(application) {

    /**
     * The new homemade movie created by the user
     */
    private val _propertyHomemade = MutableLiveData<HomemadeMovie>()
    val propertyHomemade: LiveData<HomemadeMovie>
        get() = _propertyHomemade

    /**
     * Event that handle if the movie created is well created or not
     */
    private val _propertySuccess = MutableLiveData<Boolean>()
    val propertySuccess: LiveData<Boolean>
        get() = _propertySuccess

    /**
     * Event that handle if the user is selecting a picture in his gallery or not
     */
    private val _eventOpenGallery = MutableLiveData<Boolean>()
    val eventOpenGallery: LiveData<Boolean>
        get() = _eventOpenGallery

    /**
     * Event that handle if the user has pressed the cancel button or not
     */
    private val _eventCancel = MutableLiveData<Boolean>()
    val eventCancel: LiveData<Boolean>
        get() = _eventCancel


    init {
        _propertySuccess.value = true
    }

    /**
     * Save the data given into the database
     */
    fun saveDataToTable(
        nameText: EditText,
        authorText: EditText,
        overviewText: TextInputLayout,
        imageHomemade: ImageView
    ) {
        var imageUri: String? = null
        imageHomemade.tag?.let {
            val cw = ContextWrapper(getApplication())
            val directory = cw.getDir("imageDir", Context.MODE_PRIVATE)
            val myPath = File(directory, System.currentTimeMillis().toString().plus(".jpg"))
            imageUri = myPath.toString()
        }
        if (nameText.text.isNotBlank() && authorText.text.isNotBlank() && overviewText.editText?.text!!.isNotBlank() && !imageUri.isNullOrBlank()) {
            val currentTime = System.currentTimeMillis()
            val homemadeMovie = HomemadeMovie(
                nameText.text.toString(),
                authorText.text.toString(),
                overviewText.editText?.text!!.toString(),
                imageUri!!,
                currentTime
            )
            viewModelScope.launch {
                addHomemadeMovie(homemadeMovie)
                _propertyHomemade.value = homemadeMovie
            }
        } else {
            _propertySuccess.value = false
        }
    }

    /**
     * Function called when the button cancel is pressed
     */
    fun onCancel(){
        _eventCancel.value = true
    }

    /**
     * Function called when the user is navigating to another fragment
     */
    fun onCancelDone(){
        _eventCancel.value = false
    }

    /**
     * Function called when the user is selecting a picture in his gallery
     */
    fun selectPicturesGallery(){
        _eventOpenGallery.value = true
    }

    /**
     * Function called when the user has selected a picture in his gallery
     */
    fun selectPicturesGalleryDone(){
        _eventOpenGallery.value = false
    }


    private suspend fun addHomemadeMovie(homemadeMovie: HomemadeMovie) {
        dataSource.insert(homemadeMovie)
    }
}