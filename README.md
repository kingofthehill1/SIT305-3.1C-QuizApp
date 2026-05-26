# Quiz App - SIT305 Task 3.1C

## Overview

This Android application was developed for SIT305 Credit Task 3.1C. The app allows users to attempt a multiple-choice quiz, receive immediate visual feedback after submitting each answer, track their progress throughout the quiz, and view their final score on a results screen.

The purpose of the app is to provide a simple interactive quiz experience where the user can enter their name, complete a set of quiz questions, and clearly see whether their selected answers are correct or incorrect.

## Features

- Enter and save the user's name before starting the quiz
- Retain the user's name when taking a new quiz
- Display multiple-choice quiz questions
- Allow the user to select one answer per question
- Submit the selected answer for checking
- Turn the correct answer green after submission
- Turn the selected incorrect answer red when the user chooses the wrong option
- Lock answer buttons after submission to prevent changes
- Display a real-time progress bar during the quiz
- Show the current question number out of the total number of questions
- Move through questions using a Next button
- Change the final Next button to View Results on the last question
- Display the user's final score on a results screen
- Provide a Take New Quiz button to return to the main screen
- Provide a Finish button to close the application

## Technologies Used

- Kotlin
- Android Studio
- XML layouts
- Android Activities
- Intents
- SharedPreferences
- ProgressBar
- TextView
- Button
- Toast messages

## App Screens

### Main Screen

The main screen allows the user to enter their name before beginning the quiz. The name is saved using SharedPreferences so that when the user finishes a quiz and chooses to take a new one, their name remains in the input field.

### Quiz Screen

The quiz screen displays the current question, four possible answer options, a progress bar, a question progress label, a Submit button, and a Next button.

When the user selects an answer and taps Submit, the app checks the selected answer against the correct answer. The correct answer turns green. If the selected answer is incorrect, the chosen answer turns red while the correct answer also turns green. After submission, all answer buttons are disabled so the user cannot change their response for that question.

The Next button becomes enabled only after an answer has been submitted. On the final question, the button text changes to View Results.

### Results Screen

The results screen displays the user's final score using their saved name. It includes two buttons:

- Take New Quiz: returns the user to the main screen while keeping their name in the input field
- Finish: closes the application

## Quiz Data

The quiz questions are stored directly inside the app as a hardcoded list of Question objects. Each question contains:

- the question text
- four answer options
- the index of the correct answer

This keeps the app simple and reliable for the task requirements.

## Key Kotlin Files

### MainActivity.kt

Handles the starting screen, user name input, name validation, SharedPreferences name saving, and navigation to the quiz screen.

### Question.kt

Defines the Question data class used to store each quiz question, its answer options, and the correct answer index.

### QuizActivity.kt

Controls the main quiz logic. It loads questions, handles answer selection, checks submitted answers, updates the score, changes button colours for visual feedback, locks answers after submission, updates the progress bar, and navigates to the results screen after the final question.

### ResultsActivity.kt

Displays the user's final score and handles the Take New Quiz and Finish actions.

## How to Run

1. Open the project in Android Studio.
2. Allow Gradle to sync.
3. Select an emulator or physical Android device.
4. Click Run.
5. Enter a name on the main screen.
6. Tap Start Quiz to begin.

## Testing Flow

The app can be tested using the following flow:

1. Open the app.
2. Enter a name in the name field.
3. Tap Start Quiz.
4. Confirm that the quiz screen opens.
5. Select an answer option.
6. Tap Submit.
7. Confirm that the correct answer turns green.
8. If the selected answer is wrong, confirm that the selected answer turns red.
9. Confirm that answer options cannot be changed after submission.
10. Tap Next.
11. Confirm that the progress bar and question number update.
12. Complete all quiz questions.
13. Tap View Results on the final question.
14. Confirm that the results screen displays the final score.
15. Tap Take New Quiz.
16. Confirm that the main screen opens and the user's name is still filled in.
17. Complete another quiz or return to the results screen.
18. Tap Finish.
19. Confirm that the app closes.