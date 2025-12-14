package com.example.nfdb.homemade

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.database.NFDBDatabase
import com.example.nfdb.databinding.FragmentHomemadeBinding

class HomemadeFragment : Fragment() {

    /**
     * The view model of the fragment
     */
    private lateinit var viewModel: HomemadeViewModel

    /**
     * The view model factory of the fragment
     */
    private lateinit var viewModelFactory: HomemadeViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val application = requireNotNull(this.activity).application
        val dataSource = NFDBDatabase.getInstance(application).homemadeMovieDao
        viewModelFactory = HomemadeViewModelFactory(dataSource, application)
        viewModel = ViewModelProvider(this, viewModelFactory)[HomemadeViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding: FragmentHomemadeBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_homemade, container, false
        )

        binding.lifecycleOwner = this
        binding.viewModel = viewModel


        binding.homemadeMovieRecyclerView.adapter =
            HomemadeGridAdapter(HomemadeGridAdapter.OnClickListener {
                navigateToDetailHomemade(it)
            })

        binding.createMovieButton.setOnClickListener {
            navigateToCreateHomemade()
        }

        viewModel.eventCreateMovie.observe(viewLifecycleOwner, { changingLayout ->
            if (changingLayout) navigateToCreateHomemade()
        })

        viewModel.propertiesListHomemade.observe(viewLifecycleOwner, {
            if (it.isEmpty()) {
                binding.anyMovieText.visibility = View.VISIBLE
            } else {
                binding.anyMovieText.visibility = View.GONE
            }
        })

        return binding.root
    }

    private fun navigateToDetailHomemade(homemadeMovie: HomemadeMovie) {
        val action = HomemadeFragmentDirections.actionHomemadeToHomemadeDetail(homemadeMovie)
        NavHostFragment.findNavController(this).navigate(action)
    }

    private fun navigateToCreateHomemade() {
        val action = HomemadeFragmentDirections.actionHomemadeToHomemadeCreate()
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.navigateToCreateHomemadeDone()
    }

}