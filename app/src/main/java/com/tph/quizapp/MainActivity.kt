package com.tph.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var nameInput: EditText
    private lateinit var startButton: Button

    private val prefsName = "QuizAppPrefs"
    private val keyUserName = "USER_NAME"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nameInput = findViewById(R.id.nameInput)
        startButton = findViewById(R.id.startButton)

        val sharedPreferences = getSharedPreferences(prefsName, MODE_PRIVATE)
        val savedName = sharedPreferences.getString(keyUserName, "")

        nameInput.setText(savedName)

        startButton.setOnClickListener {
            val userName = nameInput.text.toString().trim()

            if (userName.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sharedPreferences.edit()
                .putString(keyUserName, userName)
                .apply()

            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("USER_NAME", userName)
            startActivity(intent)
        }
    }
}