package com.example.nfdb.search.movie

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.database.NFDBDatabase
import com.example.nfdb.databinding.FragmentSearchMovieBinding
import com.example.nfdb.discover.MovieGridAdapter
import com.example.nfdb.search.HistoryMovieGridAdapter

/**
 * The fragment for researching a movie
 */
class SearchMovieFragment : Fragment() {

    private lateinit var viewModel: SearchMovieViewModel
    private lateinit var viewModelFactory: SearchMovieViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val application = requireNotNull(this.activity).application
        val dataSource = NFDBDatabase.getInstance(application).historySearchMovieDao
        viewModelFactory = SearchMovieViewModelFactory(dataSource, application)
        viewModel = ViewModelProvider(this, viewModelFactory)[SearchMovieViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding: FragmentSearchMovieBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_search_movie, container, false
        )
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        binding.movieSearchRecyclerView.adapter =
            MovieGridAdapter(MovieGridAdapter.OnClickListener {
                viewModel.changeDetailMovieLayout(it)
            })

        binding.movieSearchHistoryRecyclerView.adapter = HistoryMovieGridAdapter(HistoryMovieGridAdapter.OnClickListener{
            viewModel.changeDetailMovieLayoutWithHistory(it)
        })

        binding.movieSearchRecyclerView.visibility = View.GONE
        binding.movieSearchHistoryRecyclerView.visibility = View.VISIBLE

        binding.searchMovieText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // does nothing
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // does nothing
            }

            override fun afterTextChanged(s: Editable?) {
                if(s.toString().isEmpty()){
                    binding.movieSearchRecyclerView.visibility = View.GONE
                    binding.movieSearchHistoryRecyclerView.visibility = View.VISIBLE
                } else {
                    binding.movieSearchRecyclerView.visibility = View.VISIBLE
                    binding.movieSearchHistoryRecyclerView.visibility = View.GONE
                    viewModel.getMoviesWithQuery(s.toString())
                }
            }
        })

        viewModel.movieId.observe(viewLifecycleOwner, { movieId ->
            if (movieId != null && movieId != 0) navigateToDetailMovie(movieId)
        })
        return binding.root
    }

    private fun navigateToDetailMovie(movieId: Int) {
        val action = SearchMovieFragmentDirections.actionSearchMovieToDetailMovie(movieId)
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeDetailMovieLayoutDone()
    }

}