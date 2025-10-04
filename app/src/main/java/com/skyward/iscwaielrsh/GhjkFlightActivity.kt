package com.skyward.iscwaielrsh

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.skyward.iscwaielrsh.zxpq.HjklApiService
import com.skyward.iscwaielrsh.zxpq.WqrtFlightData
import kotlinx.coroutines.launch

class GhjkFlightActivity : AppCompatActivity() {
    
    private lateinit var apiService: HjklApiService
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvLiveIndicator: TextView
    private lateinit var btnRefresh: Button
    private lateinit var btnGame: Button
    private lateinit var btnShop: Button
    private lateinit var btnEncyclopedia: Button
    private lateinit var btnBack: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ghjk_flight)
        
        apiService = HjklApiService()
        
        recyclerView = findViewById(R.id.recyclerFlights)
        progressBar = findViewById(R.id.progressBar)
        tvLiveIndicator = findViewById(R.id.tvLiveIndicator)
        btnRefresh = findViewById(R.id.btnRefresh)
        btnGame = findViewById(R.id.btnGame)
        btnShop = findViewById(R.id.btnShop)
        btnEncyclopedia = findViewById(R.id.btnEncyclopedia)
        btnBack = findViewById(R.id.btnBack)
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        loadFlightData()
        
        btnRefresh.setOnClickListener {
            loadFlightData()
        }
        
        btnGame.setOnClickListener {
            startActivity(Intent(this, UiopAviatorGame::class.java))
        }
        
        btnShop.setOnClickListener {
            startActivity(Intent(this, AsdfShopActivity::class.java))
        }
        
        btnEncyclopedia.setOnClickListener {
            startActivity(Intent(this, QwrtEncyclopediaActivity::class.java))
        }
        
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun loadFlightData() {
        progressBar.visibility = View.VISIBLE
        recyclerView.visibility = View.GONE
        
        lifecycleScope.launch {
            try {
                val flights = apiService.fetchLiveFlightData()
                val isLive = flights.firstOrNull()?.isLive ?: false
                
                runOnUiThread {
                    recyclerView.adapter = BnmFlightAdapter(flights)
                    progressBar.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                    
                    if (isLive) {
                        tvLiveIndicator.text = "🟢 LIVE DATA"
                        tvLiveIndicator.setBackgroundColor(android.graphics.Color.parseColor("#4CAF50"))
                    } else {
                        tvLiveIndicator.text = "🔴 MOCK DATA"
                        tvLiveIndicator.setBackgroundColor(android.graphics.Color.parseColor("#F44336"))
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                runOnUiThread {
                    progressBar.visibility = View.GONE
                }
            }
        }
    }
}

class BnmFlightAdapter(private val flights: List<WqrtFlightData>) :
    RecyclerView.Adapter<BnmFlightAdapter.ViewHolder>() {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvCallsign: TextView = view.findViewById(R.id.tvCallsign)
        val tvRoute: TextView = view.findViewById(R.id.tvRoute)
        val tvDetails: TextView = view.findViewById(R.id.tvDetails)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_flight, parent, false)
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val flight = flights[position]
        holder.tvCallsign.text = "✈️ ${flight.callsign}"
        holder.tvRoute.text = "${flight.origin} → ${flight.destination}"
        holder.tvDetails.text = "Alt: ${String.format("%.0f", flight.altitude)}m | Speed: ${String.format("%.0f", flight.velocity)}m/s\n" +
                "Lat: ${String.format("%.2f", flight.latitude)}° | Lon: ${String.format("%.2f", flight.longitude)}°"
    }
    
    override fun getItemCount() = flights.size
}

