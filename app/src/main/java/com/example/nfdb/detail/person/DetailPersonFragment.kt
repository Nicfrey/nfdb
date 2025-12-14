package com.example.nfdb.detail.person

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.databinding.FragmentDetailPersonBinding
import com.example.nfdb.discover.MovieGridAdapter

/**
 * Fragment for the detail of a person
 */
class DetailPersonFragment : Fragment() {

    private lateinit var viewModel: DetailPersonViewModel
    private lateinit var viewModelFactory: DetailPersonViewModelFactory


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("DetailPersonFragment", "onCreate Called")

        viewModelFactory =
            DetailPersonViewModelFactory(DetailPersonFragmentArgs.fromBundle(requireArguments()).personId)
        viewModel = ViewModelProvider(this, viewModelFactory)[DetailPersonViewModel::class.java]

        Log.i("DetailPersonFragment", "onCreate End")
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding: FragmentDetailPersonBinding =
            DataBindingUtil.inflate(inflater, R.layout.fragment_detail_person,container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.viewModel = viewModel

        binding.movieAppearingRecyclerView.adapter = MovieGridAdapter(MovieGridAdapter.OnClickListener{
            movie -> viewModel.changeLayoutMovie(movie)
        })

        binding.movieParticipateRecyclerView.adapter = MovieGridAdapter(MovieGridAdapter.OnClickListener {
            movie -> viewModel.changeLayoutMovie(movie)
        })

        viewModel.movieId.observe(viewLifecycleOwner, {
            movieId ->
            Log.i("DetailMovieFragment", "observe Called - movieId : $movieId")
            if(movieId != null && movieId != 0) navigateToDetailMovie()
        })

        viewModel.propertiesCreditMoviePerson.observe(viewLifecycleOwner, {
            if (viewModel.propertiesCreditMoviePerson.value?.cast?.size == 0)
            {
                binding.appearInText.visibility = View.GONE
            }
            if(viewModel.propertiesCreditMoviePerson.value?.crew?.size == 0)
            {
                binding.participateInText.visibility = View.GONE
            }
        })

        return binding.root
    }


    private fun navigateToDetailMovie() {
        Log.i("DetailMovieFragment", "navigateToDetailMovie Called")
        val action =
            DetailPersonFragmentDirections.actionDetailPersonToDetailMovie(
                viewModel.movieId.value ?: 0
            )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutMovieDone()
        Log.i("DetailMovieFragment", "navigateToDetailMovie End")
    }
}
