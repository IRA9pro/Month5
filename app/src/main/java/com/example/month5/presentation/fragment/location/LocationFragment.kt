package com.example.month5.presentation.fragment.location

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import coil3.load
import coil3.request.crossfade
import com.example.month5.databinding.FragmentLocationBinding
import com.example.month5.databinding.ItemLocationBinding
import com.example.month5.domain.models.Location
import com.example.month5.presentation.models.BaseListAdapter
import com.example.month5.presentation.models.UIState
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue

class LocationFragment : Fragment() {

    private lateinit var binding: FragmentLocationBinding
    private lateinit var adapter: BaseListAdapter<Location, ItemLocationBinding>
    private val viewModel: LocationsViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLocationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initAdapter()
        observe()
    }

    private fun initAdapter() {
        adapter = BaseListAdapter(
            inflate = ItemLocationBinding::inflate,
            areItemsSame = { old: Location, new: Location -> old.id == new.id },
            onBind = { binding, item, position ->
                with(binding) {
                    tvName.text = item.name
                    tvType.text = item.type

                    root.setOnClickListener {

                    }
                }
            }
        )

        binding.rvLocationList.adapter = adapter
    }

    private fun observe() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    when (state) {
                        is UIState.Loading -> {
                            binding.rvLocationList.isVisible = false
                            binding.progressBar.isVisible = true
                        }

                        is UIState.Success -> {
                            binding.rvLocationList.isVisible = true
                            binding.progressBar.isVisible = false
                            adapter.submitList(state.data.results)
                        }

                        is UIState.Error -> {
                            binding.rvLocationList.isVisible = false
                            binding.progressBar.isVisible = false
                            Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
                }
            }
        }
    }
}