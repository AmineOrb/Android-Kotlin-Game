package com.example.periodicgame

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.periodicgame.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout using View Binding
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Navigate to ElementDetailsFragment when the button is clicked
        binding.elementDetailsButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_elementDetailsFragment)
        }

        // Navigate to GameFragment when the button is clicked
        binding.startGameButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_gameFragment)
        }

        // Setup the music switch to control the background music
        setupMusicSwitch()
    }

    private fun setupMusicSwitch() {
        binding.musicSwitch.apply {
            isChecked = MusicService.isPlaying()
            setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    MusicService.startMusic(requireContext())
                } else {
                    MusicService.stopMusic()
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        //  the switch reflects the current state of music playing
        updateMusicSwitch()
    }

    private fun updateMusicSwitch() {
        binding.musicSwitch.isChecked = MusicService.isPlaying()
    }
}
