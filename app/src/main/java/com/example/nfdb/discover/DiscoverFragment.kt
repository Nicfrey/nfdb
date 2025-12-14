package com.example.nfdb.discover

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
import com.example.nfdb.databinding.FragmentDiscoverBinding
import com.example.nfdb.detail.ActorGridAdapter
import com.example.nfdb.network.DiscoverActorProperty
import com.example.nfdb.network.DiscoverMovieProperty
import com.example.nfdb.network.MovieType

/**
 * Fragment of the discovery movies and actors
 */
class DiscoverFragment : Fragment() {

    private lateinit var viewModel: DiscoverViewModel


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding: FragmentDiscoverBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_discover, container, false
        )
        viewModel = ViewModelProvider(this)[DiscoverViewModel::class.java]

        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        binding.discoverMovieGrid.adapter = MovieGridAdapter(MovieGridAdapter.OnClickListener {
            viewModel.changeDetailMovieLayout(it)
        })

        binding.popularMovieGrid.adapter = MovieGridAdapter(MovieGridAdapter.OnClickListener {
            viewModel.changeDetailMovieLayout(it)
        })

        binding.topRatedMovieGrid.adapter = MovieGridAdapter(MovieGridAdapter.OnClickListener {
            viewModel.changeDetailMovieLayout(it)
        })

        binding.popularActorGrid.adapter = ActorGridAdapter(ActorGridAdapter.OnClickListener {
            viewModel.changeDetailPersonLayout(it)
        })

        viewModel.eventSeeAllDiscoverMovie.observe(viewLifecycleOwner, { changingLayout ->
            if(changingLayout)
                viewModel.propertiesDiscoverMovies.value?.let {
                    navigateToSeeAllMovie(it, MovieType.DISCOVER)
                }
        })

        viewModel.eventSeeAllPopularMovie.observe(viewLifecycleOwner, { changingLayout ->
            if(changingLayout)
                viewModel.propertiesPopularMovies.value?.let {
                    navigateToSeeAllMovie(it, MovieType.POPULAR)
                }
        })

        viewModel.eventSeeAllTopRatedMovie.observe(viewLifecycleOwner, { changingLayout ->
            if(changingLayout)
                viewModel.propertiesTopRatedMovies.value?.let {
                    navigateToSeeAllMovie(it, MovieType.TOP_RATED)
                }
        })

        viewModel.eventSeeAllPopularActor.observe(viewLifecycleOwner, { changingLayout ->
            if(changingLayout)
                viewModel.propertiesPopularActor.value?.let {
                    navigateToSeeAllActor(it)
                }
        })

        viewModel.eventGetMovieId.observe(viewLifecycleOwner, { changingLayout ->
            if (changingLayout) navigateToDetailMovie()
        })

        viewModel.personId.observe(viewLifecycleOwner, { personId ->
            if (personId != null && personId != 0) navigateToDetailPerson()
        })
        Log.i("DiscoverFragment", "Config done correctly")
        return binding.root
    }

    private fun navigateToSeeAllActor(discoverActorProperty: DiscoverActorProperty) {
        Log.i("DiscoverViewModel", "navigateToDetailActor Called")
        val action = DiscoverFragmentDirections.actionDiscoverToSeeAllActor(discoverActorProperty)
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.navigateToSeeAllPopularActorsDone()
        Log.i("DiscoverViewModel", "navigateToDetailActor End")
    }

    private fun navigateToSeeAllMovie(discoverMovieProperty: DiscoverMovieProperty, movieType: MovieType) {
        Log.i("DiscoverViewModel", "navigateToSeeAllMovie Called")
        val action = DiscoverFragmentDirections.actionDiscoverToSeeAllMovie(discoverMovieProperty, movieType)
        NavHostFragment.findNavController(this).navigate(action)
        when(movieType){
            MovieType.DISCOVER -> viewModel.navigateToSeeAllMovieDiscoverDone()
            MovieType.POPULAR -> viewModel.navigateToSeeAllMoviePopularDone()
            MovieType.TOP_RATED -> viewModel.navigateToSeeAllTopRatedMovieDone()
            else -> {
                // does nothing
            }
        }
        Log.i("DiscoverViewModel", "navigateToSeeAllMovie End")
    }

    private fun navigateToDetailPerson() {
        Log.i("DiscoverViewModel", "navigateToDetailPerson Called")
        val action =
            DiscoverFragmentDirections.actionDiscoverToDetailPerson(viewModel.personId.value ?: 0)
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeDetailPersonLayoutDone()
        Log.i("DiscoverViewModel", "navigateToDetailPerson End")
    }

    private fun navigateToDetailMovie() {
        Log.i("DiscoverViewModel", "navigateToDetailMovie Called")
        val action =
            DiscoverFragmentDirections.actionDiscoverToDetailMovie(viewModel.movieId.value ?: 0)
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeDetailMovieLayoutDone()
        Log.i("DiscoverFragment", "navigateToDetailMovie End")
    }
}
