package com.example.month5.presentation

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import com.example.month5.R
import com.example.month5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.barBottom.setOnItemSelectedListener { menuItem ->
            with(binding.fragmentContainer.findNavController()) {
                when (menuItem.itemId) {
                    R.id.character -> {
                        navigate(R.id.characterFragment)
                        true
                    }
                    R.id.location -> {
                        navigate(R.id.locationFragment)
                        true
                    }
                    R.id.episode -> {
                        navigate(R.id.episodeFragment)
                        true
                    }
                    else -> false
                }
            }
        }
    }
}