package com.example.nfdb.search.person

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
import com.example.nfdb.database.HistorySearchPeople
import com.example.nfdb.database.NFDBDatabase
import com.example.nfdb.databinding.FragmentSearchPersonBinding
import com.example.nfdb.search.HistoryPersonGridAdapter

/**
 * Fragment of researching a person
 */
class SearchPersonFragment : Fragment() {

    private lateinit var viewModel: SearchPersonViewModel
    private lateinit var viewModelFactory: SearchPersonViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val application = requireNotNull(this.activity).application
        val dataSource = NFDBDatabase.getInstance(application).historySearchPeopleDao
        viewModelFactory = SearchPersonViewModelFactory(dataSource, application)
        viewModel = ViewModelProvider(this, viewModelFactory)[SearchPersonViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding : FragmentSearchPersonBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_search_person, container, false
        )
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        binding.personSearchRecyclerView.adapter = PersonGridAdapter(PersonGridAdapter.OnClickListener {
            viewModel.changeLayoutDetailPerson(it)
        })

        binding.personSearchHistoryRecyclerView.adapter = HistoryPersonGridAdapter(HistoryPersonGridAdapter.OnClickListener {
            viewModel.changeLayoutDetailPersonWithHistory(it)
        })

        // Mettre la visibilité du l'historique en avant par rapport à la recherche
        binding.personSearchRecyclerView.visibility = View.GONE
        binding.personSearchHistoryRecyclerView.visibility = View.VISIBLE


        binding.searchActorText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // does nothing
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // does nothing
            }

            override fun afterTextChanged(s: Editable?) {
                if(s.toString().isEmpty()){
                    binding.personSearchRecyclerView.visibility = View.GONE
                    binding.personSearchHistoryRecyclerView.visibility = View.VISIBLE
                } else {
                    binding.personSearchRecyclerView.visibility = View.VISIBLE
                    binding.personSearchHistoryRecyclerView.visibility = View.GONE
                    viewModel.getPersonWithQuery(s.toString())
                }
            }

        })

        viewModel.personId.observe( viewLifecycleOwner, { personId ->
            if(personId != null && personId != 0) navigateToDetailPerson(personId)
        })

        return binding.root
    }

    private fun navigateToDetailPerson(personId: Int) {
        val action = SearchPersonFragmentDirections.actionSearchActorToDetailPerson(personId)
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutDetailPersonDone()
    }


}