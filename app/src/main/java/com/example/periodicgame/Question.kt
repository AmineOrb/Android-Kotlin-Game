package com.example.periodicgame


sealed class Question {
    // Quiz question
    data class Quiz(
        val question: String,
        val options: List<String>,
        val correctAnswerIndex: Int
    ) : Question()

    // Match the Element question
    data class MatchTheElement(
        val element: String,
        val options: List<String>,
        val correctAnswerIndex: Int
    ) : Question()

    // Compound Creator question
    data class CompoundCreator(
        val elements: List<String>,
        val compound: String
    ) : Question()
}
