package com.skyward.iscwaielrsh

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val storageVault = PqzStorageVault(this)
        
        val intent = if (storageVault.isFirstLaunch()) {
            Intent(this, XybnWelcomeActivity::class.java)
        } else {
            Intent(this, RtymMenuActivity::class.java)
        }
        
        startActivity(intent)
        finish()
    }
}