package com.tph.quizapp

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private lateinit var progressText: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var questionText: TextView
    private lateinit var answerButtons: List<Button>
    private lateinit var submitButton: Button
    private lateinit var nextButton: Button

    private var currentQuestionIndex = 0
    private var selectedAnswerIndex = -1
    private var score = 0
    private var hasSubmitted = false

    private val questions = listOf(
        Question(
            "What is the capital city of Australia?",
            listOf("Sydney", "Canberra", "Melbourne", "Perth"),
            1
        ),
        Question(
            "Which planet is known as the Red Planet?",
            listOf("Venus", "Mars", "Jupiter", "Saturn"),
            1
        ),
        Question(
            "What does CPU stand for?",
            listOf(
                "Central Processing Unit",
                "Computer Power Unit",
                "Core Program Utility",
                "Control Panel Unit"
            ),
            0
        ),
        Question(
            "Which language is used for Android development in this project?",
            listOf("Swift", "Kotlin", "Ruby", "PHP"),
            1
        ),
        Question(
            "Which file commonly defines Android app permissions and activities?",
            listOf("styles.xml", "AndroidManifest.xml", "build.gradle", "strings.xml"),
            1
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        progressText = findViewById(R.id.progressText)
        progressBar = findViewById(R.id.progressBar)
        questionText = findViewById(R.id.questionText)

        answerButtons = listOf(
            findViewById(R.id.answerButton1),
            findViewById(R.id.answerButton2),
            findViewById(R.id.answerButton3),
            findViewById(R.id.answerButton4)
        )

        submitButton = findViewById(R.id.submitButton)
        nextButton = findViewById(R.id.nextButton)

        progressBar.max = questions.size

        answerButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                if (!hasSubmitted) {
                    selectedAnswerIndex = index
                    highlightSelectedAnswer()
                }
            }
        }

        submitButton.setOnClickListener {
            submitAnswer()
        }

        nextButton.setOnClickListener {
            goToNextQuestion()
        }

        loadQuestion()
    }

    private fun loadQuestion() {
        val currentQuestion = questions[currentQuestionIndex]

        questionText.text = currentQuestion.questionText
        progressText.text = "Question ${currentQuestionIndex + 1} of ${questions.size}"
        progressBar.progress = currentQuestionIndex + 1

        selectedAnswerIndex = -1
        hasSubmitted = false

        answerButtons.forEachIndexed { index, button ->
            button.text = currentQuestion.options[index]
            button.isEnabled = true
            button.setTextColor(Color.WHITE)
            button.backgroundTintList = ColorStateList.valueOf(Color.rgb(98, 0, 238))
        }

        submitButton.isEnabled = true
        nextButton.isEnabled = false

        if (currentQuestionIndex == questions.lastIndex) {
            nextButton.text = "View Results"
        } else {
            nextButton.text = "Next"
        }
    }

    private fun highlightSelectedAnswer() {
        answerButtons.forEachIndexed { index, button ->
            if (index == selectedAnswerIndex) {
                button.backgroundTintList = ColorStateList.valueOf(Color.rgb(80, 80, 80))
            } else {
                button.backgroundTintList = ColorStateList.valueOf(Color.rgb(98, 0, 238))
            }

            button.setTextColor(Color.WHITE)
        }
    }

    private fun submitAnswer() {
        if (selectedAnswerIndex == -1) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show()
            return
        }

        hasSubmitted = true

        val currentQuestion = questions[currentQuestionIndex]
        val correctIndex = currentQuestion.correctAnswerIndex

        if (selectedAnswerIndex == correctIndex) {
            score++
        }

        answerButtons.forEachIndexed { index, button ->
            button.isEnabled = false

            when {
                index == correctIndex -> {
                    button.backgroundTintList = ColorStateList.valueOf(Color.rgb(46, 125, 50))
                }

                index == selectedAnswerIndex -> {
                    button.backgroundTintList = ColorStateList.valueOf(Color.rgb(198, 40, 40))
                }

                else -> {
                    button.backgroundTintList = ColorStateList.valueOf(Color.rgb(120, 120, 120))
                }
            }

            button.setTextColor(Color.WHITE)
        }

        submitButton.isEnabled = false
        nextButton.isEnabled = true
    }

    private fun goToNextQuestion() {
        if (currentQuestionIndex < questions.lastIndex) {
            currentQuestionIndex++
            loadQuestion()
        } else {
            val userName = intent.getStringExtra("USER_NAME") ?: "Student"

            val resultsIntent = Intent(this, ResultsActivity::class.java)
            resultsIntent.putExtra("USER_NAME", userName)
            resultsIntent.putExtra("SCORE", score)
            resultsIntent.putExtra("TOTAL_QUESTIONS", questions.size)
            startActivity(resultsIntent)
            finish()
        }
    }
}