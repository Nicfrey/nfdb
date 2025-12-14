package com.example.nfdb.seeAll.movie

import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.databinding.FragmentSeeAllMovieBinding
import com.example.nfdb.discover.MovieGridAdapter


/**
 *  Fragment see all list of movies
 */
class SeeAllMovieFragment : Fragment() {

    private lateinit var viewModel: SeeAllMovieViewModel
    private lateinit var viewModelFactory: SeeAllMovieViewModelFactory

    private lateinit var sharedPreferencesLogin: SharedPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("SeeAllMovieFragment", "OnCreate Enter")
        viewModelFactory =
            SeeAllMovieViewModelFactory(
                SeeAllMovieFragmentArgs.fromBundle(requireArguments()).movieProperty,
                SeeAllMovieFragmentArgs.fromBundle(requireArguments()).movieType,
                SeeAllMovieFragmentArgs.fromBundle(requireArguments()).recommendationMovieId,
                SeeAllMovieFragmentArgs.fromBundle(requireArguments()).accountId
            )
        viewModel = ViewModelProvider(this, viewModelFactory)[SeeAllMovieViewModel::class.java]
        Log.i("SeeAllMovieFragment", "OnCreate End")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.i("SeeAllMovieFragment", "OnCreateView Enter")
        val binding: FragmentSeeAllMovieBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_see_all_movie, container, false
        )
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        sharedPreferencesLogin =
            context?.getSharedPreferences("SessionLogin", Context.MODE_PRIVATE)!!

        if (sharedPreferencesLogin.contains("session_id")) {
            viewModel.setSessionId(sharedPreferencesLogin.getString("session_id", null))
        }

        binding.seeAllRecyclerView.adapter = MovieGridAdapter(MovieGridAdapter.OnClickListener {
            viewModel.changeDetailMovieLayout(it)
        })

        viewModel.movieId.observe(viewLifecycleOwner, { movieId ->
            if (movieId != null && movieId != 0) navigateToDetailMovie()
        })

        viewModel.propertiesPageMovie.observe(viewLifecycleOwner, { page ->
            Log.i("SeeAllMovieFragment", "currentPage : $page")
            Log.i("SeeAllMovieFragment", "currentPage : ${viewModel.propertiesMovies.value}")
            Log.i("SeeAllMovieFragment", "TotalPage : ${viewModel.propertiesTotalPage.value}")
            when (page) {
                1 -> {
                    binding.previousPageButton.visibility = View.GONE
                    binding.nextPageButton.visibility = View.VISIBLE
                }
                viewModel.propertiesTotalPage.value -> {
                    binding.nextPageButton.visibility = View.GONE
                    binding.previousPageButton.visibility = View.VISIBLE
                }
                else -> {
                    binding.nextPageButton.visibility = View.VISIBLE
                    binding.previousPageButton.visibility = View.VISIBLE
                }
            }
            if ((page == viewModel.propertiesTotalPage.value && page == 1) ||
                viewModel.propertiesTotalPage.value == 0
            ) {
                binding.nextPageButton.visibility = View.GONE
                binding.previousPageButton.visibility = View.GONE
            }
        })

        Log.i("SeeAllMovieFragment", "OnCreateView End")
        return binding.root
    }

    private fun navigateToDetailMovie() {
        Log.i("SeeAllMovieFragment", "navigateToDetailMovie Enter")
        val action = SeeAllMovieFragmentDirections.actionSeeAllMovieToDetailMovie(
            (viewModel.movieId.value ?: 0)
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeDetailMovieLayoutDone()
        Log.i("SeeAllMovieFragment", "navigateToDetailMovie End")
    }
}