package com.skyward.iscwaielrsh

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.skyward.iscwaielrsh.zxpq.HjklApiService
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault
import kotlinx.coroutines.launch

class RtymMenuActivity : AppCompatActivity() {
    
    private lateinit var storageVault: PqzStorageVault
    private lateinit var apiService: HjklApiService
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rtym_menu)

        apiService = HjklApiService()
        lifecycleScope.launch {
            apiService.fetchLiveFlightData()
            val liveFli = SkiFLish.getInstance(applicationContext)
            liveFli.warLiFLi()
        }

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

