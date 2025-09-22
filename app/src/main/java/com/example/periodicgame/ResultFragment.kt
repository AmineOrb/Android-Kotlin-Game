package com.example.periodicgame

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.periodicgame.databinding.FragmentResultBinding

class ResultFragment : Fragment() {
    private lateinit var binding: FragmentResultBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout using View Binding
        binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get the score and total questions from arguments
        val score = arguments?.getInt("score") ?: 0
        val totalQuestions = arguments?.getInt("totalQuestions") ?: 1

        // Calculate percentage
        val percentage = (score.toDouble() / totalQuestions) * 100
        binding.scoreText.text = "Your score: ${"%.2f".format(percentage)}%"

        // Determine the feedback based on the score percentage
        val feedback = when {
            percentage < 40 -> "Keep Practicing! You're at the beginning stages, but with more study, you'll improve!"
            percentage < 70 -> " Good Effort! You're doing well and have a solid understanding, but there's room to grow even stronger."
            else -> " Excellent Work! You're an outstanding student with a high level of understanding!"
        }
        binding.feedbackText.text = feedback

        // Return to Home Screen
        binding.homeButton.setOnClickListener {
            findNavController().navigate(R.id.action_resultFragment_to_homeFragment)
        }
    }
}
