package com.example.nfdb.title

import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.databinding.DataBindingUtil
import androidx.navigation.NavHostController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.databinding.FragmentTitleBinding
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Fragment of the title page
 */
class TitleFragment : Fragment() {

    private lateinit var viewModel: TitleViewModel

    private lateinit var sharedPreferencesGuest: SharedPreferences
    private lateinit var sharedPreferencesLogin: SharedPreferences


    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding: FragmentTitleBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_title, container, false
        )
        viewModel = ViewModelProvider(this)[TitleViewModel::class.java]

        sharedPreferencesGuest =
            context?.getSharedPreferences("SessionGuest", Context.MODE_PRIVATE)!!
        sharedPreferencesLogin =
            context?.getSharedPreferences("SessionLogin", Context.MODE_PRIVATE)!!

        binding.lifecycleOwner = this
        binding.viewModel = viewModel
        setHasOptionsMenu(false)

        viewModel.eventCreatingGuest.observe(viewLifecycleOwner, { creatingGuestDone ->
            if (sharedPreferencesGuest.contains("expires_at")) {
                val dateFromFile = LocalDateTime.parse(
                    sharedPreferencesGuest.getString("expires_at", null),
                    DateTimeFormatter.ofPattern("y-M-d HH:mm:ss")
                )
                Log.i("TitleFragment", "Celui du fichier stocké : $dateFromFile")
                Log.i("TitleFragment", "Maintenant : ${LocalDateTime.now()}")
                if (LocalDateTime.parse(LocalDateTime.now().toString()).isBefore(dateFromFile)) {
                    Log.i("TitleFragment", "Le guest est le même qu'avant")
                } else {
                    addDataToSessionGuest()
                }
                checkGuestCreation(creatingGuestDone)
            } else {
                addDataToSessionGuest()
                checkGuestCreation(creatingGuestDone)
            }
        })

        // Check if a session is already done
        if (sharedPreferencesLogin.contains("session_id")) {
            viewModel.sessionAlreadyCreated()
        }

        if(sharedPreferencesGuest.contains("expires_at")){
            viewModel.guestAlreadyCreated()
        }

        viewModel.eventCreateSession.observe(viewLifecycleOwner, { creatingSession ->
            val test = sharedPreferencesLogin.contains("session_id")
            if (test) {
                Log.i("TitleFragment", "LA SESSION CONTINUE BABYYYYYY")
            } else
                addDataToSessionLogin()

            checkSessionCreation(creatingSession)
        })
        return binding.root
    }


    private fun checkGuestCreation(creatingGuestDone: Boolean?) {
        if (creatingGuestDone == true) {
            Toast.makeText(context, "Création de guest réussie", Toast.LENGTH_SHORT).show()
            NavHostFragment.findNavController(this)
                .navigate(TitleFragmentDirections.actionTitleFragmentToDiscoverFragment())
        } else
            Toast.makeText(context, "Création de guest échoué", Toast.LENGTH_SHORT).show()
    }

    private fun checkSessionCreation(sessionCreationDone: Boolean?) {
        if (sessionCreationDone == true) {
            Toast.makeText(context, "Login valid", Toast.LENGTH_SHORT).show()
            NavHostFragment.findNavController(this)
                .navigate(TitleFragmentDirections.actionTitleFragmentToDiscoverFragment())
        } else
            Toast.makeText(context, "Login invalide", Toast.LENGTH_SHORT).show()
    }

    private fun addDataToSessionGuest() {
        val editor: SharedPreferences.Editor = sharedPreferencesGuest.edit()
        editor.putString(
            "guest_session_id",
            viewModel.guestProperty.value!!.guestSessionId
        )
        editor.putString(
            "expires_at",
            viewModel.guestProperty.value!!.expirationDate.removeSuffix(" UTC")
        )
        editor.apply()
    }

    private fun addDataToSessionLogin() {
        val editor: SharedPreferences.Editor = sharedPreferencesLogin.edit()
        editor.putString(
            "session_id",
            viewModel.sessionProperty.value!!.sessionId
        )
        editor.apply()
    }
}