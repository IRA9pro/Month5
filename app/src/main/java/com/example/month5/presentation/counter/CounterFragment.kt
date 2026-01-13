package com.example.month5.presentation.counter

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
import com.example.month5.databinding.FragmentCounterBinding
import com.example.month5.presentation.model.UIState
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class CounterFragment : Fragment() {

    private lateinit var binding: FragmentCounterBinding
    private val viewModel: CounterViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCounterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeState()
        initButtons()
    }

    private fun initButtons() {
        with(binding) {
            with(viewModel) {
                btnIncrement.setOnClickListener { increment() }
                btnDecrement.setOnClickListener { decrement() }
                btnReset.setOnClickListener { reset() }
            }
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    when (state) {
                        is UIState.Loading -> {
                            binding.counter.isVisible = false
                        }

                        is UIState.Success -> {
                            binding.counter.isVisible = true
                            binding.counter.text = state.data.count.toString()
                        }

                        is UIState.Error -> {
                            binding.counter.isVisible = false
                            Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }
}