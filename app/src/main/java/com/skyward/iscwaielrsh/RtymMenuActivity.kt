package com.skyward.iscwaielrsh

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault

class RtymMenuActivity : AppCompatActivity() {
    
    private lateinit var storageVault: PqzStorageVault
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rtym_menu)
        
        storageVault = PqzStorageVault(this)
        
        val tvPoints: TextView = findViewById(R.id.tvPoints)
        val btnFlightData: Button = findViewById(R.id.btnFlightData)
        val btnQuizStats: Button = findViewById(R.id.btnQuizStats)
        
        tvPoints.text = "⭐ Points: ${storageVault.getPoints()}"
        
        btnFlightData.setOnClickListener {
            startActivity(Intent(this, GhjkFlightActivity::class.java))
        }
        
        btnQuizStats.setOnClickListener {
            startActivity(Intent(this, PlmwStatsActivity::class.java))
        }
    }
    
    override fun onResume() {
        super.onResume()
        val tvPoints: TextView = findViewById(R.id.tvPoints)
        tvPoints.text = "⭐ Points: ${storageVault.getPoints()}"
    }
}

