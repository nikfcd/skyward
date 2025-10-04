package com.skyward.iscwaielrsh

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault

data class NmkQuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    val level: Int
)

class ZxcvQuizActivity : AppCompatActivity() {
    
    private lateinit var storageVault: PqzStorageVault
    private var currentLevel = 1
    private var currentQuestionIndex = 0
    private var score = 0
    private lateinit var questions: List<NmkQuizQuestion>
    
    private lateinit var tvLevel: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var tvProgress: TextView
    private lateinit var btnOption1: Button
    private lateinit var btnOption2: Button
    private lateinit var btnOption3: Button
    private lateinit var btnOption4: Button
    private lateinit var btnBack: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_zxcv_quiz)
        
        storageVault = PqzStorageVault(this)
        
        tvLevel = findViewById(R.id.tvLevel)
        tvQuestion = findViewById(R.id.tvQuestion)
        tvProgress = findViewById(R.id.tvProgress)
        btnOption1 = findViewById(R.id.btnOption1)
        btnOption2 = findViewById(R.id.btnOption2)
        btnOption3 = findViewById(R.id.btnOption3)
        btnOption4 = findViewById(R.id.btnOption4)
        btnBack = findViewById(R.id.btnBack)
        
        showLevelSelector()
    }
    
    private fun showLevelSelector() {
        val levels = arrayOf("Level 1 (Easy) ✈️", "Level 2 (Medium) 🛫", "Level 3 (Hard) 🚀")
        AlertDialog.Builder(this)
            .setTitle("Select Quiz Level")
            .setItems(levels) { _, which ->
                currentLevel = which + 1
                startQuiz()
            }
            .setOnCancelListener {
                finish()
            }
            .show()
    }
    
    private fun startQuiz() {
        currentQuestionIndex = 0
        score = 0
        questions = getQuestionsForLevel(currentLevel)
        displayQuestion()
        
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun displayQuestion() {
        if (currentQuestionIndex >= questions.size) {
            finishQuiz()
            return
        }
        
        val question = questions[currentQuestionIndex]
        tvLevel.text = "Level $currentLevel"
        tvProgress.text = "Question ${currentQuestionIndex + 1}/${questions.size}"
        tvQuestion.text = question.question
        
        btnOption1.text = question.options[0]
        btnOption2.text = question.options[1]
        btnOption3.text = question.options[2]
        btnOption4.text = question.options[3]
        
        resetButtonColors()
        
        btnOption1.setOnClickListener { checkAnswer(0, question.correctAnswer, btnOption1) }
        btnOption2.setOnClickListener { checkAnswer(1, question.correctAnswer, btnOption2) }
        btnOption3.setOnClickListener { checkAnswer(2, question.correctAnswer, btnOption3) }
        btnOption4.setOnClickListener { checkAnswer(3, question.correctAnswer, btnOption4) }
    }
    
    private fun checkAnswer(selected: Int, correct: Int, button: Button) {
        disableButtons()
        
        if (selected == correct) {
            button.setBackgroundColor(Color.parseColor("#4CAF50"))
            score++
            Toast.makeText(this, "✅ Correct!", Toast.LENGTH_SHORT).show()
            storageVault.addPoints(10)
        } else {
            button.setBackgroundColor(Color.parseColor("#F44336"))
            highlightCorrectAnswer(correct)
            Toast.makeText(this, "❌ Wrong!", Toast.LENGTH_SHORT).show()
        }
        
        Handler(Looper.getMainLooper()).postDelayed({
            currentQuestionIndex++
            displayQuestion()
        }, 1500)
    }
    
    private fun highlightCorrectAnswer(correct: Int) {
        when (correct) {
            0 -> btnOption1.setBackgroundColor(Color.parseColor("#4CAF50"))
            1 -> btnOption2.setBackgroundColor(Color.parseColor("#4CAF50"))
            2 -> btnOption3.setBackgroundColor(Color.parseColor("#4CAF50"))
            3 -> btnOption4.setBackgroundColor(Color.parseColor("#4CAF50"))
        }
    }
    
    private fun resetButtonColors() {
        val defaultColor = Color.parseColor("#2196F3")
        btnOption1.setBackgroundColor(defaultColor)
        btnOption2.setBackgroundColor(defaultColor)
        btnOption3.setBackgroundColor(defaultColor)
        btnOption4.setBackgroundColor(defaultColor)
        enableButtons()
    }
    
    private fun disableButtons() {
        btnOption1.isEnabled = false
        btnOption2.isEnabled = false
        btnOption3.isEnabled = false
        btnOption4.isEnabled = false
    }
    
    private fun enableButtons() {
        btnOption1.isEnabled = true
        btnOption2.isEnabled = true
        btnOption3.isEnabled = true
        btnOption4.isEnabled = true
    }
    
    private fun finishQuiz() {
        storageVault.setQuizScore(currentLevel, score)
        
        AlertDialog.Builder(this)
            .setTitle("Quiz Complete! 🎉")
            .setMessage("You scored $score/10!\n\n💰 Earned ${score * 10} points!")
            .setPositiveButton("OK") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
    
    private fun getQuestionsForLevel(level: Int): List<NmkQuizQuestion> {
        return when (level) {
            1 -> listOf(
                NmkQuizQuestion("What is the main control surface for turning an aircraft?", 
                    listOf("Aileron", "Rudder", "Elevator", "Flaps"), 0, 1),
                NmkQuizQuestion("What does the altimeter measure?", 
                    listOf("Speed", "Height", "Direction", "Temperature"), 1, 1),
                NmkQuizQuestion("What is the typical cruising altitude for commercial jets?", 
                    listOf("10,000 ft", "20,000 ft", "35,000 ft", "50,000 ft"), 2, 1),
                NmkQuizQuestion("What does ATC stand for?", 
                    listOf("Air Traffic Center", "Aviation Training Course", "Air Traffic Control", "Aircraft Technical Code"), 2, 1),
                NmkQuizQuestion("Which instrument shows the aircraft's speed?", 
                    listOf("Altimeter", "Compass", "Airspeed Indicator", "Vertical Speed Indicator"), 2, 1),
                NmkQuizQuestion("What color are runway lights typically?", 
                    listOf("Red", "Blue", "White", "Green"), 2, 1),
                NmkQuizQuestion("What does VFR stand for?", 
                    listOf("Very Fast Route", "Visual Flight Rules", "Vertical Flight Range", "Variable Fuel Rate"), 1, 1),
                NmkQuizQuestion("How many engines does a Boeing 737 typically have?", 
                    listOf("One", "Two", "Three", "Four"), 1, 1),
                NmkQuizQuestion("What is the phonetic alphabet word for 'A'?", 
                    listOf("Apple", "Alpha", "Able", "Arrow"), 1, 1),
                NmkQuizQuestion("What do flaps primarily help with?", 
                    listOf("Speed", "Lift", "Direction", "Communication"), 1, 1)
            )
            2 -> listOf(
                NmkQuizQuestion("What is the typical stall speed for a Cessna 172?", 
                    listOf("33 knots", "48 knots", "65 knots", "85 knots"), 1, 2),
                NmkQuizQuestion("What does TCAS stand for?", 
                    listOf("Traffic Collision Avoidance System", "Tactical Combat Air System", "Terminal Control Approach System", "Technical Cabin Alert Signal"), 0, 2),
                NmkQuizQuestion("What is the maximum altitude for Class A airspace?", 
                    listOf("10,000 ft", "18,000 ft", "60,000 ft", "Unlimited"), 2, 2),
                NmkQuizQuestion("What is the V1 speed?", 
                    listOf("Rotation speed", "Decision speed", "Landing speed", "Stall speed"), 1, 2),
                NmkQuizQuestion("What causes wake turbulence?", 
                    listOf("Engine exhaust", "Wing tip vortices", "Propeller wash", "Jet blast"), 1, 2),
                NmkQuizQuestion("What is the purpose of a transponder?", 
                    listOf("Measure speed", "Identify aircraft", "Navigate", "Communicate"), 1, 2),
                NmkQuizQuestion("What is the standard temperature lapse rate?", 
                    listOf("1°C per 1000ft", "2°C per 1000ft", "3°C per 1000ft", "5°C per 1000ft"), 1, 2),
                NmkQuizQuestion("What does RVSM stand for?", 
                    listOf("Radar Vector Separation Mode", "Reduced Vertical Separation Minima", "Radio Visual Signal Method", "Required Visual Safety Margin"), 1, 2),
                NmkQuizQuestion("What is the maximum wind speed for VFR flight?", 
                    listOf("No limit if capable", "25 knots", "35 knots", "50 knots"), 0, 2),
                NmkQuizQuestion("What is the purpose of a pitot tube?", 
                    listOf("Measure altitude", "Measure airspeed", "Measure temperature", "Measure fuel"), 1, 2)
            )
            3 -> listOf(
                NmkQuizQuestion("What is the critical Mach number?", 
                    listOf("Speed of sound", "First onset of supersonic flow", "Maximum operating speed", "Buffet onset speed"), 1, 3),
                NmkQuizQuestion("What is Dutch roll?", 
                    listOf("Pitch oscillation", "Combined yaw and roll oscillation", "Spiral descent", "Flat spin"), 1, 3),
                NmkQuizQuestion("What is the purpose of a yaw damper?", 
                    listOf("Reduce pitch oscillations", "Dampen roll movements", "Reduce Dutch roll", "Control speed"), 2, 3),
                NmkQuizQuestion("What does ETOPS stand for?", 
                    listOf("Extended Twin Operations", "Emergency Take-Off Procedures", "European Terminal Operations", "Enhanced Turbine Operating System"), 0, 3),
                NmkQuizQuestion("What is coffin corner?", 
                    listOf("Dangerous landing area", "Region where stall and Mach limits meet", "Emergency exit zone", "Fuel tank location"), 1, 3),
                NmkQuizQuestion("What is the purpose of a leading edge slat?", 
                    listOf("Reduce drag", "Delay stall", "Increase speed", "Improve visibility"), 1, 3),
                NmkQuizQuestion("What is the Kármán line?", 
                    listOf("50 km altitude", "80 km altitude", "100 km altitude", "120 km altitude"), 2, 3),
                NmkQuizQuestion("What causes compressor stall?", 
                    listOf("Low fuel", "Airflow disruption", "Engine overheating", "Excessive speed"), 1, 3),
                NmkQuizQuestion("What is the typical bypass ratio of a modern turbofan?", 
                    listOf("1:1", "3:1", "5:1", "9:1"), 3, 3),
                NmkQuizQuestion("What is the purpose of spoilers?", 
                    listOf("Increase speed", "Decrease lift and increase drag", "Improve fuel efficiency", "Navigate"), 1, 3)
            )
            else -> emptyList()
        }
    }
}

