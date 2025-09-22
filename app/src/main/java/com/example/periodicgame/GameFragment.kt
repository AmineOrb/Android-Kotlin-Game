package com.example.periodicgame

import android.os.Bundle
import android.os.CountDownTimer
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.periodicgame.databinding.FragmentGameBinding

class GameFragment : Fragment() {

    private lateinit var binding: FragmentGameBinding
    private var score = 0
    private var currentQuestionIndex = 0
    private lateinit var questions: List<Question>
    private var timeLeft = 120
    private lateinit var timer: CountDownTimer

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout using View Binding
        binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize questions
        initializeQuestions()

        // Start the timer
        startTimer()

        // Display the first question
        showQuestion()

        // Handle submit button click
        binding.submitButton.setOnClickListener {
            checkAnswer()
            if (currentQuestionIndex < questions.size - 1) {
                currentQuestionIndex++
                showQuestion()
            } else {
                // Stop the timer
                timer.cancel()
                // Navigate to ResultFragment with the score
                navigateToResultFragment()
            }
        }
    }

    private fun initializeQuestions() {
        val allQuestions = listOf(

            Question.Quiz("What is the atomic number of Carbon?", listOf("6", "12", "14"), 0),
            Question.Quiz("Which element is a noble gas?", listOf("Helium", "Carbon", "Oxygen"), 0),
            Question.Quiz("What is the symbol for Gold?", listOf("Au", "Ag", "Gd"), 0),
            Question.Quiz("Which element has the highest electronegativity?", listOf("Fluorine", "Oxygen", "Nitrogen"), 0),
            Question.Quiz("What is the atomic number of Oxygen?", listOf("8", "16", "32"), 0),
            Question.Quiz("Which element is used in light bulbs?", listOf("Tungsten", "Copper", "Aluminum"), 0),
            Question.Quiz("What is the lightest element?", listOf("Hydrogen", "Helium", "Lithium"), 0),
            Question.Quiz("Which element is a liquid at room temperature?", listOf("Mercury", "Bromine", "Gallium"), 1),
            Question.Quiz("What is the atomic number of Sodium?", listOf("11", "12", "13"), 0),
            Question.Quiz("Which element is used in batteries?", listOf("Lithium", "Sodium", "Potassium"), 0),
            Question.Quiz("What is the atomic mass of Neon?", listOf("20.18", "14.01", "22.99"), 0),
            Question.Quiz("Which element is known for being a superconductor?", listOf("Mercury", "Lead", "Niobium"), 2),
            Question.Quiz("What is the symbol for Silicon?", listOf("Si", "S", "Se"), 0),
            Question.Quiz("Which element is a halogen?", listOf("Chlorine", "Argon", "Nitrogen"), 0),
            Question.Quiz("What is the atomic number of Potassium?", listOf("19", "20", "18"), 0),
            Question.Quiz("Which element is used in thermometers?", listOf("Mercury", "Cadmium", "Gallium"), 0),
            Question.Quiz("What is the heaviest noble gas?", listOf("Radon", "Xenon", "Argon"), 0),
            Question.Quiz("Which element is a metalloid?", listOf("Boron", "Magnesium", "Aluminium"), 0),
            Question.Quiz("What is the atomic number of Iron?", listOf("26", "29", "12"), 0),
            Question.Quiz("Which element is used in fire extinguishers?", listOf("Carbon dioxide", "Neon", "Helium"), 0),


            Question.MatchTheElement("Hydrogen", listOf("Lightest element", "Diatomic gas", "Has 1 proton"), 0),
            Question.MatchTheElement("Oxygen", listOf("Supports combustion", "Makes up 21% of air", "Has 8 protons"), 2),
            Question.MatchTheElement("Carbon", listOf("Basis of organic chemistry", "Has 6 protons", "Forms diamonds"), 1),
            Question.MatchTheElement("Gold", listOf("Precious metal", "Symbol is Au", "Used in jewelry"), 2),
            Question.MatchTheElement("Iron", listOf("Used in construction", "Rusts easily", "Has 26 protons"), 2),
            Question.MatchTheElement("Helium", listOf("Noble gas", "Used in balloons", "Has 2 protons"), 2),
            Question.MatchTheElement("Sodium", listOf("Reactive metal", "Found in table salt", "Has 11 protons"), 2),
            Question.MatchTheElement("Chlorine", listOf("Used in disinfectants", "Greenish-yellow gas", "Has 17 protons"), 2),
            Question.MatchTheElement("Uranium", listOf("Used in nuclear reactors", "Radioactive", "Has 92 protons"), 2),
            Question.MatchTheElement("Neon", listOf("Used in neon signs", "Noble gas", "Has 10 protons"), 2),
            Question.MatchTheElement("Lithium", listOf("Used in batteries", "Has 3 protons", "Alkali metal"), 1),
            Question.MatchTheElement("Bromine", listOf("Liquid at room temperature", "Has 35 protons", "Halogen"), 0),
            Question.MatchTheElement("Silver", listOf("Used in jewelry", "Conducts electricity", "Has 47 protons"), 2),
            Question.MatchTheElement("Tin", listOf("Used in solder", "Has 50 protons", "Poor conductor of heat"), 0),
            Question.MatchTheElement("Platinum", listOf("Catalyst in chemical reactions", "Has 78 protons", "Noble metal"), 1),
            Question.MatchTheElement("Arsenic", listOf("Used in pesticides", "Metalloid", "Has 33 protons"), 1),
            Question.MatchTheElement("Krypton", listOf("Noble gas", "Used in lighting", "Has 36 protons"), 2),
            Question.MatchTheElement("Calcium", listOf("Essential for bones", "Alkaline earth metal", "Has 20 protons"), 2),
            Question.MatchTheElement("Nickel", listOf("Used in coins", "Resists corrosion", "Has 28 protons"), 1),
            Question.MatchTheElement("Manganese", listOf("Used to decolorize glass", "Has 25 protons", "Hard and brittle"), 0),


            Question.CompoundCreator(listOf("H", "O", "H"), "H2O"),
            Question.CompoundCreator(listOf("C", "O", "O"), "CO2"),
            Question.CompoundCreator(listOf("Na", "Cl"), "NaCl"),
            Question.CompoundCreator(listOf("H", "Cl"), "HCl"),
            Question.CompoundCreator(listOf("H", "O", "O", "H"), "H2O2"),
            Question.CompoundCreator(listOf("C", "H", "H", "H", "H"), "CH2"),
            Question.CompoundCreator(listOf("N", "H", "H", "H"), "NH3"),
            Question.CompoundCreator(listOf("C", "O"), "CO"),
            Question.CompoundCreator(listOf("H", "N", "O", "O"), "HNO2"),
            Question.CompoundCreator(listOf("H", "S", "O", "O", "O", "O"), "H2SO4"),
            Question.CompoundCreator(listOf("S", "O", "O"), "SO2"),
            Question.CompoundCreator(listOf("Ca", "O"), "CaO"),
            Question.CompoundCreator(listOf("P", "O", "O", "O", "O"), "P4O10"),
            Question.CompoundCreator(listOf("Al", "Cl", "Cl", "Cl"), "AlCl3"),
            Question.CompoundCreator(listOf("Fe", "O", "O", "O"), "Fe2O3"),
            Question.CompoundCreator(listOf("Cu", "O"), "CuO"),
            Question.CompoundCreator(listOf("Zn", "S"), "ZnS"),
            Question.CompoundCreator(listOf("Li", "F"), "LiF"),
            Question.CompoundCreator(listOf("Mg", "O"), "MgO"),
            Question.CompoundCreator(listOf("Na", "H", "O"), "NaOH")


        )

        // Randomly select 10 questions
        questions = allQuestions.shuffled().take(10)
    }

    private fun startTimer() {
        timer = object : CountDownTimer((timeLeft * 1000).toLong(), 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeft = (millisUntilFinished / 1000).toInt()
                // Format time as MM:SS
                val minutes = timeLeft / 60
                val seconds = timeLeft % 60
                val timeFormatted = String.format("%02d:%02d", minutes, seconds)
                binding.timerText.text = "Time left: $timeFormatted"
            }

            override fun onFinish() {
                // Time's up, navigate to ResultFragment
                navigateToResultFragment()
            }
        }.start()
    }

    private fun showQuestion() {
        // Clear the input fields before showing the next question
        binding.matchUserInput.text.clear()
        binding.compoundUserInput.text.clear()

        val question = questions[currentQuestionIndex]
        when (question) {
            is Question.Quiz -> showQuizQuestion(question)
            is Question.MatchTheElement -> showMatchTheElementQuestion(question)
            is Question.CompoundCreator -> showCompoundCreatorQuestion(question)
        }
    }

    private fun showQuizQuestion(question: Question.Quiz) {
        // Display quiz question UI
        binding.questionText.text = question.question
        binding.option1.text = "${toRoman(1)}) ${question.options[0]}"
        binding.option2.text = "${toRoman(2)}) ${question.options[1]}"
        binding.option3.text = "${toRoman(3)}) ${question.options[2]}"
        // Hide other UI elements
        binding.matchTheElementGroup.visibility = View.GONE
        binding.compoundCreatorGroup.visibility = View.GONE
        binding.quizGroup.visibility = View.VISIBLE
    }

    private fun showMatchTheElementQuestion(question: Question.MatchTheElement) {
        // Display match the element UI
        binding.elementText.text = question.element

        // Display options in the TextView elements with Roman numerals
        binding.matchOption1.text = "${toRoman(1)}) ${question.options[0]}"
        binding.matchOption2.text = "${toRoman(2)}) ${question.options[1]}"
        binding.matchOption3.text = "${toRoman(3)}) ${question.options[2]}"

        // Hide other UI elements
        binding.quizGroup.visibility = View.GONE
        binding.compoundCreatorGroup.visibility = View.GONE
        binding.matchTheElementGroup.visibility = View.VISIBLE
    }

    private fun showCompoundCreatorQuestion(question: Question.CompoundCreator) {
        // Display compound creator UI
        binding.elementsText.text = question.elements.joinToString(" + ") // Display as math equation (e.g., H + O + H)

        // Hide other UI elements
        binding.quizGroup.visibility = View.GONE
        binding.matchTheElementGroup.visibility = View.GONE
        binding.compoundCreatorGroup.visibility = View.VISIBLE
    }

    private fun checkAnswer() {
        val question = questions[currentQuestionIndex]
        when (question) {
            is Question.Quiz -> {
                val selectedOption = when (binding.optionsGroup.checkedRadioButtonId) {
                    R.id.option1 -> 0
                    R.id.option2 -> 1
                    R.id.option3 -> 2
                    else -> -1
                }
                if (selectedOption == question.correctAnswerIndex) {
                    score++
                }
            }
            is Question.MatchTheElement -> {
                // Check if the user matched the element correctly
                val userAnswer = binding.matchUserInput.text.toString()
                val correctAnswer = question.options[question.correctAnswerIndex]
                if (userAnswer == correctAnswer) {
                    score++
                }
            }
            is Question.CompoundCreator -> {
                // Check if the user created the correct compound
                val userAnswer = binding.compoundUserInput.text.toString().trim()
                val correctAnswer = question.compound // Correct compound (e.g., H₂O)

                // Normalize the user's answer and the correct answer for comparison
                if (normalizeCompound(userAnswer) == normalizeCompound(correctAnswer)) {
                    score++
                }
            }
        }
    }

    private fun navigateToResultFragment() {
        val bundle = Bundle()
        bundle.putInt("score", score)
        bundle.putInt("totalQuestions", questions.size)
        findNavController().navigate(R.id.action_gameFragment_to_resultFragment, bundle)
    }


    private fun toRoman(number: Int): String {
        return when (number) {
            1 -> "I"
            2 -> "II"
            3 -> "III"
            4 -> "IV"
            5 -> "V"
            else -> number.toString()
        }
    }


    private fun normalizeCompound(compound: String): String {
        // Remove any spaces and convert to lowercase for case-insensitive comparison
        return compound.replace(" ", "").lowercase()
    }
}