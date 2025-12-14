package com.example.nfdb.seeAll.actor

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
import com.example.nfdb.databinding.FragmentSeeAllActorBinding
import com.example.nfdb.detail.ActorGridAdapter

/**
 * Fragment see all list of actors
 */
class SeeAllActorFragment : Fragment() {

    private lateinit var viewModel: SeeAllActorViewModel
    private lateinit var viewModelFactory: SeeAllActorViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("SeeAllActorFragment", "onCreate Enter")
        viewModelFactory =
            SeeAllActorViewModelFactory(SeeAllActorFragmentArgs.fromBundle(requireArguments()).actorsProperty)
        viewModel = ViewModelProvider(this, viewModelFactory)[SeeAllActorViewModel::class.java]
        Log.i("SeeAllActorFragment", "onCreate End")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.i("SeeAllActorFragment", "onCreateView Enter")
        val binding: FragmentSeeAllActorBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_see_all_actor, container, false
        )
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        binding.seeAllRecyclerView.adapter = ActorGridAdapter(ActorGridAdapter.OnClickListener {
            viewModel.changeDetailActorLayout(it)
        })

        viewModel.personId.observe(viewLifecycleOwner, { personId ->
            if(personId != null && personId != 0) navigateToDetailActor()
        })

        viewModel.propertiesPageActor.observe(viewLifecycleOwner, { page ->
            when(page){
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
        })

        Log.i("SeeAllActorFragment", "onCreateView End")
        return binding.root
    }

    private fun navigateToDetailActor() {
        Log.i("SeeAllActorFragment", "navigateToDetailActor Enter")
        val action = SeeAllActorFragmentDirections.actionSeeAllActorToDetailPerson(
            viewModel.personId.value ?: 0
        )
        NavHostFragment.findNavController(this).navigate(action)
        viewModel.changeDetailActorLayoutDone()
        Log.i("SeeAllActorFragment", "navigateToDetailActor Enter")
    }

}