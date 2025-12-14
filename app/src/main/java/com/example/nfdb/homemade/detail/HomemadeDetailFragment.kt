package com.example.nfdb.homemade.detail

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.navigation.fragment.NavHostFragment
import com.example.nfdb.R
import com.example.nfdb.database.NFDBDatabase
import com.example.nfdb.databinding.FragmentHomemadeDetailBinding

/**
 * Fragment of the detail of a homemade movie
 */
class HomemadeDetailFragment : Fragment() {

    private lateinit var viewModel: HomemadeDetailViewModel
    private lateinit var viewModelFactory: HomemadeDetailViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val application = requireNotNull(this.activity).application
        val dataSource = NFDBDatabase.getInstance(application).homemadeMovieDao
        viewModelFactory = HomemadeDetailViewModelFactory(
            HomemadeDetailFragmentArgs.fromBundle(requireArguments()).propertyHomemade,
            dataSource,
            application
        )
        viewModel = ViewModelProvider(this,viewModelFactory)[HomemadeDetailViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding : FragmentHomemadeDetailBinding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_homemade_detail, container, false
        )
        binding.lifecycleOwner = this
        binding.viewModel = viewModel


        viewModel.propertyClearData.observe(viewLifecycleOwner, {
            if(it == true) navigateToHomemade()
        })

        return binding.root
    }

    private fun navigateToHomemade() {
        val action = HomemadeDetailFragmentDirections.actionHomemadeDetailToHomemade()
        NavHostFragment.findNavController(this).navigate(action)
        Toast.makeText(context,"Film fictif effacé", Toast.LENGTH_SHORT).show()
    }

}