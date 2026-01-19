package com.example.month5.presentation.fragment.character

import android.graphics.Color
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
import com.example.month5.domain.models.Character
import com.example.month5.databinding.FragmentCharacterBinding
import com.example.month5.databinding.ItemCharacterBinding
import com.example.month5.presentation.models.BaseListAdapter
import com.example.month5.presentation.models.UIState
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import androidx.core.graphics.toColorInt

class CharacterFragment : Fragment() {

    private lateinit var binding: FragmentCharacterBinding
    private lateinit var adapter: BaseListAdapter<Character, ItemCharacterBinding>
    private val viewModel: CharactersViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCharacterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initAdapter()
        observe()
    }

    private fun initAdapter() {
        adapter = BaseListAdapter(
            inflate = ItemCharacterBinding::inflate,
            areItemsSame = { old: Character, new: Character -> old.id == new.id },
            onBind = { binding, item, position ->
                with(binding) {
                    tvName.text = item.name
                    tvStatus.text = item.status

                    when (item.status) {
                        "Alive" -> "#FF0000"
                        "Dead" -> "#FF0000"
                        "unknown" -> "#FF0000"
                    }

                    tvStatus.setTextColor(
                        when (item.status) {
                            "Alive" -> "#00FF00"
                            "Dead" -> "#FF0000"
                            else -> "#808080"
                        }.toColorInt())


                    tvImage.load(item.image) {
                        crossfade(true)
                    }

                    root.setOnClickListener {

                    }
                }
            }
        )

        binding.rvCharacterList.adapter = adapter
    }

    private fun observe() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    when (state) {
                        is UIState.Loading -> {
                            binding.rvCharacterList.isVisible = false
                            binding.progressBar.isVisible = true
                        }

                        is UIState.Success -> {
                            binding.rvCharacterList.isVisible = true
                            binding.progressBar.isVisible = false
                            adapter.submitList(state.data.results)
                        }

                        is UIState.Error -> {
                            binding.rvCharacterList.isVisible = false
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