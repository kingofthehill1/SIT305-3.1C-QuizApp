package com.tph.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultsActivity : AppCompatActivity() {

    private lateinit var scoreText: TextView
    private lateinit var takeNewQuizButton: Button
    private lateinit var finishButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_results)

        scoreText = findViewById(R.id.scoreText)
        takeNewQuizButton = findViewById(R.id.takeNewQuizButton)
        finishButton = findViewById(R.id.finishButton)

        val userName = intent.getStringExtra("USER_NAME") ?: "Student"
        val score = intent.getIntExtra("SCORE", 0)
        val totalQuestions = intent.getIntExtra("TOTAL_QUESTIONS", 0)

        scoreText.text = "$userName, your score is $score out of $totalQuestions"

        takeNewQuizButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        finishButton.setOnClickListener {
            finishAffinity()
        }
    }
}