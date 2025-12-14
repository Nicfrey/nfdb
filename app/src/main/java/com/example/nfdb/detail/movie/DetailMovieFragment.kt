package com.example.nfdb.detail.movie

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
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.databinding.DataBindingUtil
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.databinding.FragmentDetailMovieBinding
import com.example.nfdb.detail.ActorGridAdapter
import com.example.nfdb.discover.MovieGridAdapter
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.MovieType
import com.example.nfdb.network.detail.DetailCastProperty

/**
 * Fragment of the detail of a movie
 */
class DetailMovieFragment : Fragment() {

    private lateinit var binding: FragmentDetailMovieBinding

    private lateinit var viewModel: DetailMovieViewModel
    private lateinit var viewModelFactory: DetailMovieViewModelFactory

    private lateinit var sharedPreferencesGuest: SharedPreferences
    private lateinit var sharedPreferencesLogin: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("DetailMovieFragment", "onCreate Called")

        //Get session id or guest session id
        sharedPreferencesGuest =
            context?.getSharedPreferences("SessionGuest", Context.MODE_PRIVATE)!!
        sharedPreferencesLogin =
            context?.getSharedPreferences("SessionLogin", Context.MODE_PRIVATE)!!
        viewModelFactory =
            DetailMovieViewModelFactory(DetailMovieFragmentArgs.fromBundle(requireArguments()).movieId)
        viewModel = ViewModelProvider(this, viewModelFactory)[DetailMovieViewModel::class.java]
        Log.i("DetailMovieFragment", "onCreate End")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.i("DetailMovieFragment", "onCreateView Called")
        binding =
            DataBindingUtil.inflate(inflater, R.layout.fragment_detail_movie, container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.viewModel = viewModel

        //Display add favorite button or not
        if (sharedPreferencesGuest.contains("expires_at")) {
            val sessionIdGuest =
                sharedPreferencesGuest.getString("guest_session_id", null).toString()
            viewModel.setCurrentGuestSession(sessionIdGuest)
        }
        if (sharedPreferencesLogin.contains("session_id")) {
            val sessionIdLogin = sharedPreferencesLogin.getString("session_id", null).toString()
            Log.i("DetailMovieFragment", "sessionId : $sessionIdLogin")
            viewModel.getTheMovieDBAccount(sessionIdLogin)
        }

        // adapter of the recycler
        binding.actorRecyclerView.adapter =
            ActorGridAdapter(ActorGridAdapter.OnClickListener { cast ->
                viewModel.changeLayoutPerson(cast)
            })

        binding.movieRecyclerView.adapter = MovieGridAdapter(MovieGridAdapter.OnClickListener {
            viewModel.changeLayoutMovie(it)
        })


        // all the observer
        viewModel.eventChangeLayoutRecommendation.observe(viewLifecycleOwner, { changeLayout ->
            if (changeLayout)
                viewModel.propertiesRecommendation.value?.let {
                    navigateToSeeAllRecommendation(it)
                }
        })

        viewModel.currentMovieFavorite.observe(viewLifecycleOwner, {
            Log.i("DetailMovieFragment", "Observe currentMovieFavorite : $it")
            if (it) {
                binding.addFavoriteButton.setText(R.string.remove_favorite_text_button)
            } else {
                binding.addFavoriteButton.setText(R.string.add_favorite_text_button)
            }
        })

        viewModel.propertiesAccount.observe(viewLifecycleOwner, {
            viewModel.getCurrentFavoriteMovie()
            viewModel.getCurrentRatedMovie()
            viewModel.getCurrentWatchlistMovie()
        })

        viewModel.currentRatedMovie.observe(viewLifecycleOwner, {
            binding.rateButton.text = it.toString()
        })

        viewModel.currentWatchlistMovie.observe(viewLifecycleOwner, {
            if (it)
                binding.addWatchlistMovieButton.setText(R.string.remove_watchlist_text_button)
            else
                binding.addWatchlistMovieButton.setText(R.string.add_watchlist_text_button)
        })

        viewModel.personId.observe(viewLifecycleOwner, { personId ->
            if (personId != null && personId != 0) navigateToDetailPerson()
        })

        viewModel.eventChangeLayoutMovie.observe(viewLifecycleOwner, { changingLayout ->
            if (changingLayout) navigateToDetailMovie()
        })

        viewModel.eventChangeLayoutCredits.observe(viewLifecycleOwner, { changingLayout ->
            if (changingLayout)
                viewModel.propertiesCasts.value?.let {
                    navigateToSeeDetailCast(it)
                }
        })

        viewModel.guestSessionId.observe(viewLifecycleOwner, {
            binding.addFavoriteButton.visibility = View.GONE
            binding.addWatchlistMovieButton.visibility = View.GONE
        })

        viewModel.loginSessionId.observe(viewLifecycleOwner, {
            binding.addFavoriteButton.visibility = View.VISIBLE
            binding.addWatchlistMovieButton.visibility = View.VISIBLE
        })

        viewModel.eventIsRating.observe(viewLifecycleOwner, { isRating ->
            if (isRating) createDialogSpinnerRating()
        })

        Log.i("DetailMovieFragment", "onCreateView End")
        return binding.root
    }


    private fun navigateToSeeAllRecommendation(discoverMovieProperty: DiscoverMovieProperty) {
        Log.i("DetailMovieFragment", "navigateToSeeAllRecommendation Called")
        viewModel.currentMovieId.value?.let {
            val action = DetailMovieFragmentDirections.actionDetailMovieToSeeAllMovie(
                discoverMovieProperty,
                MovieType.RECOMMENDATION,
            ).setRecommendationMovieId(it)
            NavHostFragment.findNavController(this).navigate(action)
            viewModel.navigateToSeeAllRecommendationDone()
        }
        Log.i("DetailMovieFragment", "navigateToSeeAllRecommendation End")
    }


    private fun navigateToDetailMovie() {
        Log.i("DetailMovieFragment", "navigateToDetailMovie Called")
        val action =
            DetailMovieFragmentDirections.actionDetailMovieSelf(
                viewModel.movieId.value ?: 0
            )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutMovieDone()
        Log.i("DetailMovieFragment", "navigateToDetailMovie End")
    }

    private fun navigateToDetailPerson() {
        Log.i("DetailMovieFragment", "navigateToDetailPerson Called")
        Log.i("DetailMovieFragment", "value of personId: ${viewModel.personId.value}")
        val action = DetailMovieFragmentDirections.actionDetailMovieToDetailPerson(
            viewModel.personId.value ?: 0
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutPersonDone()
        Log.i("DetailMovieFragment", "navigateToDetailPerson End")
    }

    private fun navigateToSeeDetailCast(detailCastProperty: DetailCastProperty) {
        Log.i("DetailMovieFragment", "navigateToDetailCast Called")
        Log.i("DetailMovieFragment", "value of cast id : ${detailCastProperty.id}")
        val action = DetailMovieFragmentDirections.actionDetailMovieToDetailCast(
            detailCastProperty
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.navigateToSeeDetailCastDone()
        Log.i("DetailMovieFragment", "navigateToDetailCast End")
    }

    private fun createDialogSpinnerRating() {
        val builder = AlertDialog.Builder(context)
        val input = Spinner(context)
        val ratingRange = arrayOf(
            0.5, 1.0, 1.5, 2.0, 2.5, 3.0, 3.5, 4.0, 4.5, 5.0, 5.0, 6.0, 6.5, 7.0, 7.5, 8.0, 8.5,
            9.0, 9.5, 10.0
        )
        input.adapter = ArrayAdapter(
            requireContext(),
            R.layout.support_simple_spinner_dropdown_item,
            ratingRange
        )
        builder.setMessage("Mettez votre note sur 10")
        viewModel.currentRatedMovie.value?.let {
            builder.setMessage("Changez votre note sur 10")
            input.setSelection(ratingRange.indexOf(it))
        }
        builder.setView(input).setPositiveButton("Confirmer") { dialog, _ ->
            viewModel.currentMovieId.value?.let {
                viewModel.theMovieDBRateMovie(
                    input.selectedItem.toString().toDouble()
                )
            }
            dialog.dismiss()
        }.setNegativeButton("Annuler") { dialog, _ ->
            dialog.cancel()
        }.show()
    }

}