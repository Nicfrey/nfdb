package com.example.nfdb.account

import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.database.NFDBDatabase
import com.example.nfdb.databinding.FragmentAccountBinding
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.MovieType

/**
 * Fragment of the account detail
 */
class AccountFragment : Fragment() {

    private lateinit var viewModel: AccountViewModel
    private lateinit var viewModelFactory: AccountViewModelFactory

    private lateinit var sharedPreferencesGuest: SharedPreferences
    private lateinit var sharedPreferencesLogin: SharedPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val application = requireNotNull(this.activity).application
        val dataSourceMovie = NFDBDatabase.getInstance(application).historySearchMovieDao
        val dataSourceActor = NFDBDatabase.getInstance(application).historySearchPeopleDao
        viewModelFactory = AccountViewModelFactory(dataSourceMovie, dataSourceActor, application)
        viewModel = ViewModelProvider(this, viewModelFactory)[AccountViewModel::class.java]

        //Get session id or guest session id
        sharedPreferencesGuest =
            context?.getSharedPreferences("SessionGuest", Context.MODE_PRIVATE)!!
        sharedPreferencesLogin =
            context?.getSharedPreferences("SessionLogin", Context.MODE_PRIVATE)!!

        if (sharedPreferencesLogin.contains("session_id")) {
            viewModel.getTheMovieDBAccount(
                sharedPreferencesLogin.getString("session_id", null).toString()
            )
        }


    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding: FragmentAccountBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_account, container, false
        )
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        viewModel.sessionId.observe(viewLifecycleOwner, {
            if (it.equals("guest")) {
                binding.scrollViewGuest.visibility = View.VISIBLE
                binding.scrollViewAccount.visibility = View.GONE
            } else {
                binding.scrollViewGuest.visibility = View.GONE
                binding.scrollViewAccount.visibility = View.VISIBLE
            }
        })

        viewModel.eventLogoutLoginPressed.observe(viewLifecycleOwner, { isPressed ->
            if (isPressed) createPopUp(true)
        })

        viewModel.eventLogoutGuestPressed.observe(viewLifecycleOwner, { isPressed ->
            if (isPressed) createPopUp(false)
        })

        viewModel.eventChangeLayoutFavorite.observe(viewLifecycleOwner, { changeLayout ->
            if (changeLayout) navigateToSeeAllMovieFavorite(viewModel.propertiesFavoriteMovie.value!!)
        })

        viewModel.eventChangeLayoutRated.observe(viewLifecycleOwner, { changeLayout ->
            if (changeLayout) navigateToSeeAllMovieRated(viewModel.propertiesRatedMovie.value!!)
        })

        viewModel.eventChangeLayoutWatchList.observe(viewLifecycleOwner, { changeLayout ->
            if (changeLayout) navigateToSeeAllMovieWatchList(viewModel.propertiesWatchListMovie.value!!)
        })

        viewModel.propertiesLogout.observe(viewLifecycleOwner, {
            if (it.success) {
                navigateToTitle()
                clearSessionAccount()
                Toast.makeText(context, "Déconnexion réussie", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "La déconnexion a échoué", Toast.LENGTH_SHORT).show()
            }
        })

        viewModel.eventLogoutGuest.observe(viewLifecycleOwner, {
            it?.let {
                if (it) {
                    navigateToTitle()
                    clearSessionGuest()
                    Toast.makeText(context, "Déconnexion réussie", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "La déconnexion a échoué", Toast.LENGTH_SHORT).show()
                }
            }
        })
        return binding.root
    }

    private fun navigateToSeeAllMovieWatchList(watchListMovie: DiscoverMovieProperty) {
        Log.i("AccountFragment", "navigateToSeeAllMovieWatchList enter")
        val action = AccountFragmentDirections.actionAccountToSeeAllMovie(
            watchListMovie,
            MovieType.WATCHLIST
        ).setAccountId(
            viewModel.propertiesAccount.value?.id!!
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutSeeAllMovieWatchListDone()
    }

    private fun navigateToSeeAllMovieRated(ratedMovie: DiscoverMovieProperty) {
        Log.i("AccountFragment", "navigateToSeeAllMovieRated enter")
        val action = AccountFragmentDirections.actionAccountToSeeAllMovie(
            ratedMovie,
            MovieType.RATED_ACCOUNT
        ).setAccountId(
            viewModel.propertiesAccount.value?.id!!
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutSeeAllMovieRatedDone()
    }

    private fun navigateToSeeAllMovieFavorite(favoritesMovie: DiscoverMovieProperty) {
        Log.i("AccountFragment", "navigateToSeeAllMovieFavorite enter")
        val action = AccountFragmentDirections.actionAccountToSeeAllMovie(
            favoritesMovie,
            MovieType.FAVORITE_ACCOUNT
        ).setAccountId(
            viewModel.propertiesAccount.value?.id!!
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutSeeAllMovieFavoriteDone()
    }

    private fun clearSessionGuest() {
        val editor: SharedPreferences.Editor = sharedPreferencesGuest.edit()
        editor.clear()
        editor.apply()
    }

    private fun clearSessionAccount() {
        val editor: SharedPreferences.Editor = sharedPreferencesLogin.edit()
        editor.clear()
        editor.apply()
    }

    private fun navigateToTitle() {
        val action = AccountFragmentDirections.actionAccountToTitle()
        NavHostFragment.findNavController(this).navigate(action)
    }

    private fun createPopUp(isAccount: Boolean) {
        val builder = AlertDialog.Builder(context)
        builder.setMessage("Voulez-vous vous déconnecter ?")
            .setPositiveButton("Oui") { dialog, _ ->
                if (isAccount)
                    viewModel.logoutAccount()
                else
                    viewModel.logoutGuest()
                dialog.dismiss()
            }.setNegativeButton("Non") { dialog, _ ->
                dialog.cancel()
            }.show()
    }

}