package com.skyward.iscwaielrsh

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault

class PlmwStatsActivity : AppCompatActivity() {
    
    private lateinit var storageVault: PqzStorageVault
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_plmw_stats)
        
        storageVault = PqzStorageVault(this)
        
        val tvGamesPlayed: TextView = findViewById(R.id.tvGamesPlayed)
        val tvTotalWins: TextView = findViewById(R.id.tvTotalWins)
        val tvHighestMult: TextView = findViewById(R.id.tvHighestMult)
        val tvQuizProgress: TextView = findViewById(R.id.tvQuizProgress)
        val btnStartQuiz: Button = findViewById(R.id.btnStartQuiz)
        val btnBack: Button = findViewById(R.id.btnBack)
        
        updateStats()
        
        btnStartQuiz.setOnClickListener {
            startActivity(Intent(this, ZxcvQuizActivity::class.java))
        }
        
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    override fun onResume() {
        super.onResume()
        updateStats()
    }
    
    private fun updateStats() {
        val tvGamesPlayed: TextView = findViewById(R.id.tvGamesPlayed)
        val tvTotalWins: TextView = findViewById(R.id.tvTotalWins)
        val tvHighestMult: TextView = findViewById(R.id.tvHighestMult)
        val tvQuizProgress: TextView = findViewById(R.id.tvQuizProgress)
        
        tvGamesPlayed.text = "🎮 Games Played: ${storageVault.getGamesPlayed()}"
        tvTotalWins.text = "🏆 Total Wins: ${storageVault.getTotalWins()}"
        tvHighestMult.text = "📈 Highest Multiplier: ${String.format("%.2f", storageVault.getHighestMultiplier())}x"
        
        val level1Score = storageVault.getQuizScore(1)
        val level2Score = storageVault.getQuizScore(2)
        val level3Score = storageVault.getQuizScore(3)
        val totalScore = level1Score + level2Score + level3Score
        
        tvQuizProgress.text = "📚 Quiz Progress:\nLevel 1: $level1Score/10\nLevel 2: $level2Score/10\nLevel 3: $level3Score/10\nTotal: $totalScore/30"
    }
}

