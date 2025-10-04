package com.skyward.iscwaielrsh.zxpq

import android.content.Context
import android.content.SharedPreferences

class PqzStorageVault(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("skyward_vault", Context.MODE_PRIVATE)
    
    companion object {
        private const val KEY_FIRST_LAUNCH = "first_launch"
        private const val KEY_POINTS = "user_points"
        private const val KEY_QUIZ_LEVEL = "quiz_level"
        private const val KEY_QUIZ_SCORE = "quiz_score_"
        private const val KEY_GAMES_PLAYED = "games_played"
        private const val KEY_TOTAL_WINS = "total_wins"
        private const val KEY_HIGHEST_MULTIPLIER = "highest_mult"
        private const val KEY_OWNED_ITEMS = "owned_items"
    }
    
    fun isFirstLaunch(): Boolean = prefs.getBoolean(KEY_FIRST_LAUNCH, true)
    
    fun setFirstLaunchComplete() {
        prefs.edit().putBoolean(KEY_FIRST_LAUNCH, false).apply()
    }
    
    fun getPoints(): Int = prefs.getInt(KEY_POINTS, 0)
    
    fun addPoints(amount: Int) {
        val current = getPoints()
        prefs.edit().putInt(KEY_POINTS, current + amount).apply()
    }
    
    fun spendPoints(amount: Int): Boolean {
        val current = getPoints()
        return if (current >= amount) {
            prefs.edit().putInt(KEY_POINTS, current - amount).apply()
            true
        } else {
            false
        }
    }
    
    fun getQuizLevel(): Int = prefs.getInt(KEY_QUIZ_LEVEL, 1)
    
    fun setQuizLevel(level: Int) {
        prefs.edit().putInt(KEY_QUIZ_LEVEL, level).apply()
    }
    
    fun getQuizScore(level: Int): Int = prefs.getInt(KEY_QUIZ_SCORE + level, 0)
    
    fun setQuizScore(level: Int, score: Int) {
        prefs.edit().putInt(KEY_QUIZ_SCORE + level, score).apply()
    }
    
    fun getGamesPlayed(): Int = prefs.getInt(KEY_GAMES_PLAYED, 0)
    
    fun incrementGamesPlayed() {
        val current = getGamesPlayed()
        prefs.edit().putInt(KEY_GAMES_PLAYED, current + 1).apply()
    }
    
    fun getTotalWins(): Int = prefs.getInt(KEY_TOTAL_WINS, 0)
    
    fun incrementWins() {
        val current = getTotalWins()
        prefs.edit().putInt(KEY_TOTAL_WINS, current + 1).apply()
    }
    
    fun getHighestMultiplier(): Float = prefs.getFloat(KEY_HIGHEST_MULTIPLIER, 0f)
    
    fun setHighestMultiplier(multiplier: Float) {
        val current = getHighestMultiplier()
        if (multiplier > current) {
            prefs.edit().putFloat(KEY_HIGHEST_MULTIPLIER, multiplier).apply()
        }
    }
    
    fun isItemOwned(itemName: String): Boolean {
        val ownedItems = getOwnedItems()
        return ownedItems.contains(itemName)
    }
    
    fun purchaseItem(itemName: String, price: Int): Boolean {
        if (isItemOwned(itemName)) {
            return false
        }
        if (spendPoints(price)) {
            val ownedItems = getOwnedItems().toMutableSet()
            ownedItems.add(itemName)
            prefs.edit().putStringSet(KEY_OWNED_ITEMS, ownedItems).apply()
            return true
        }
        return false
    }
    
    private fun getOwnedItems(): Set<String> {
        return prefs.getStringSet(KEY_OWNED_ITEMS, emptySet()) ?: emptySet()
    }
}

