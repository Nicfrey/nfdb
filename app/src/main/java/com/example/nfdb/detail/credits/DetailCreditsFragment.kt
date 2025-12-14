package com.example.nfdb.detail.credits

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
import com.example.nfdb.databinding.FragmentDetailCreditsBinding
import com.example.nfdb.detail.ActorGridAdapter
import com.example.nfdb.detail.CrewGridAdapter

/**
 * Fragment for the credits of a movie
 */
class DetailCreditsFragment : Fragment() {

    private lateinit var viewModel: DetailCreditsViewModel
    private lateinit var viewModelFactory: DetailCreditsViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("DetailCrewFragment", "onCreate Called")
        viewModelFactory =
            DetailCreditsViewModelFactory(DetailCreditsFragmentArgs.fromBundle(requireArguments()).detailCrewProperty)
        viewModel = ViewModelProvider(this, viewModelFactory)[DetailCreditsViewModel::class.java]
        Log.i("DetailCrewFragment", "onCreate End")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.i("DetailCrewFragment", "onCreateView Called")
        val binding: FragmentDetailCreditsBinding =
            DataBindingUtil.inflate(
                inflater,
                R.layout.fragment_detail_credits,
                container,
                false
            )
        binding.lifecycleOwner = viewLifecycleOwner
        binding.viewModel = viewModel

        binding.crewRecyclerView.adapter = CrewGridAdapter(CrewGridAdapter.OnClickListener {
            viewModel.changeLayoutPersonCrew(it)
        })

        binding.actorRecyclerView.adapter = ActorGridAdapter(ActorGridAdapter.OnClickListener {
            viewModel.changeLayoutPersonCast(it)
        })

        viewModel.personId.observe(viewLifecycleOwner, { personId ->
            if (personId != null && personId != 0) navigateToDetailPerson()
        })
        Log.i("DetailCrewFragment", "onCreateView End")
        return binding.root
    }

    private fun navigateToDetailPerson() {
        Log.i("DetailCrewFragment", "navigateToDetailPerson Called")
        Log.i("DetailCrewFragment", "value of personId: ${viewModel.personId.value}")
        val action = DetailCreditsFragmentDirections.actionDetailCrewToDetailPerson(
            viewModel.personId.value ?: 0
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeLayoutPersonDone()
        Log.i("DetailCrewFragment", "navigateToDetailPerson End")
    }

}