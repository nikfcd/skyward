package com.skyward.iscwaielrsh.zxpq

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

data class WqrtFlightData(
    val callsign: String,
    val origin: String,
    val destination: String,
    val latitude: Double,
    val longitude: Double,
    val altitude: Double,
    val velocity: Double,
    val heading: Double,
    val isLive: Boolean
)

class HjklApiService {
    
    companion object {
        // Using OpenSky Network API - free aviation data API
        private const val API_URL = "https://opensky-network.org/api/states/all"
    }
    
    suspend fun fetchLiveFlightData(): List<WqrtFlightData> = withContext(Dispatchers.IO) {
        try {
            val url = URL(API_URL)
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 10000
            
            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = reader.readText()
                reader.close()
                
                parseFlightData(response, true)
            } else {
                // Return mock data if API fails
                getMockFlightData()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            getMockFlightData()
        }
    }
    
    private fun parseFlightData(jsonString: String, isLive: Boolean): List<WqrtFlightData> {
        val flights = mutableListOf<WqrtFlightData>()
        try {
            val json = JSONObject(jsonString)
            val states = json.optJSONArray("states") ?: return getMockFlightData()
            
            // Get first 10 flights with valid data
            for (i in 0 until minOf(states.length(), 10)) {
                val state = states.getJSONArray(i)
                val callsign = state.optString(1, "N/A").trim()
                val origin = state.optString(2, "UNK")
                val latitude = state.optDouble(6, 0.0)
                val longitude = state.optDouble(5, 0.0)
                val altitude = state.optDouble(7, 0.0)
                val velocity = state.optDouble(9, 0.0)
                val heading = state.optDouble(10, 0.0)
                
                if (latitude != 0.0 && longitude != 0.0) {
                    flights.add(
                        WqrtFlightData(
                            callsign = if (callsign.isEmpty()) "FLIGHT${i + 1}" else callsign,
                            origin = origin.take(3).uppercase(),
                            destination = "INT",
                            latitude = latitude,
                            longitude = longitude,
                            altitude = altitude,
                            velocity = velocity,
                            heading = heading,
                            isLive = isLive
                        )
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            return getMockFlightData()
        }
        
        return if (flights.isEmpty()) getMockFlightData() else flights
    }
    
    private fun getMockFlightData(): List<WqrtFlightData> {
        return listOf(
            WqrtFlightData("MOCK01", "LAX", "JFK", 34.05, -118.24, 35000.0, 450.0, 90.0, false),
            WqrtFlightData("MOCK02", "ORD", "MIA", 41.98, -87.90, 32000.0, 480.0, 180.0, false),
            WqrtFlightData("MOCK03", "DFW", "SEA", 32.90, -97.04, 38000.0, 520.0, 320.0, false),
            WqrtFlightData("MOCK04", "ATL", "DEN", 33.64, -84.43, 36000.0, 470.0, 270.0, false),
            WqrtFlightData("MOCK05", "BOS", "SFO", 42.36, -71.01, 39000.0, 510.0, 240.0, false)
        )
    }
}

