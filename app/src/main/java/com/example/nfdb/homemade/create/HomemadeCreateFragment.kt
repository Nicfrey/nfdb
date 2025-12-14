package com.example.nfdb.homemade.create

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.net.toUri
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.database.NFDBDatabase
import com.example.nfdb.databinding.FragmentHomemadeCreateBinding
import java.io.File
import java.io.FileOutputStream

/**
 * Fragment of the creation of homemade movie
 */
class HomemadeCreateFragment : Fragment() {

    private lateinit var viewModel: HomemadeCreateViewModel
    private lateinit var viewModelFactory: HomemadeCreateViewModelFactory
    private lateinit var binding: FragmentHomemadeCreateBinding

    companion object;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val application = requireNotNull(this.activity).application
        val dataSource = NFDBDatabase.getInstance(application).homemadeMovieDao
        viewModelFactory = HomemadeCreateViewModelFactory(dataSource, application)
        viewModel = ViewModelProvider(this, viewModelFactory)[HomemadeCreateViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_homemade_create, container, false
        )
        binding.lifecycleOwner = this
        binding.viewModel = viewModel



        viewModel.eventOpenGallery.observe(viewLifecycleOwner, { selectingPictures ->
            if(selectingPictures)
                openGalleryForImage()
        })

        viewModel.propertyHomemade.observe(viewLifecycleOwner, {
            saveFile(it)
            navigateToHomemade()
            Toast.makeText(context, "Création du film ${it.title} terminé", Toast.LENGTH_SHORT)
                .show()
        })

        viewModel.propertySuccess.observe(viewLifecycleOwner, {
            if (it == false) displayPopUpError()
        })

        viewModel.eventCancel.observe(viewLifecycleOwner, { cancelPressed ->
            if(cancelPressed) navigateToHomemade()
        })

        return binding.root
    }

    private fun saveFile(homemadeMovie: HomemadeMovie) {
        val bitmapImage = MediaStore.Images.Media.getBitmap(
            context?.contentResolver,
            binding.imageHomemade.tag.toString().toUri()
        )
        Log.e(
            "HomemadeCreateFragment",
            "saveButton.setOnClickListener myPath : ${homemadeMovie.imagePath} "
        )
        var fos: FileOutputStream? = null
        try {
            fos = FileOutputStream(homemadeMovie.imagePath)
            bitmapImage.compress(Bitmap.CompressFormat.JPEG, 100, fos)
        } catch (e: Exception) {
            Log.e(
                "HomemadeCreateFragment",
                "saveButton.setOnClickListener ERROR : ${e.message} "
            )
        } finally {
            try {
                Log.i(
                    "HomemadeCreateFragment",
                    "saveButton.setOnClickListener finally passed"
                )
                fos?.close()
            } catch (e: Exception) {
                Log.e(
                    "HomemadeCreateFragment",
                    "saveButton.setOnClickListener ERROR : ${e.message} "
                )
            }
        }
    }

    private fun navigateToHomemade() {
        val action =
            HomemadeCreateFragmentDirections.actionHomemadeCreateFragmentToHomemadeFragment()
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.onCancelDone()
    }


    private fun openGalleryForImage() {
        val intent = Intent(Intent.ACTION_PICK).setType("image/*")
        startActivityForResult(intent, 100)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK && requestCode == 100) {
            binding.imageHomemade.setImageURI(data?.data) // handle chosen image
            binding.imageHomemade.tag = data?.data.toString()
            Log.i("AAAA", "data : ${data?.data}")
            viewModel.selectPicturesGalleryDone()
        }
    }

    private fun displayPopUpError() {
        Toast.makeText(
            context, "Un des champs est vide. \n Veuillez recommencez", Toast.LENGTH_SHORT
        ).show()
    }


}