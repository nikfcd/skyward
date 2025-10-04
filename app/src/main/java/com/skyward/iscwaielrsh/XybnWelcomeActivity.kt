package com.skyward.iscwaielrsh

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault

data class VbnmOnboardCard(
    val title: String,
    val description: String,
    val emoji: String
)

class XybnWelcomeActivity : AppCompatActivity() {
    
    private lateinit var viewPager: ViewPager2
    private lateinit var btnNext: Button
    private lateinit var storageVault: PqzStorageVault
    
    private val onboardingCards = listOf(
        VbnmOnboardCard(
            "Welcome to Sky Ward ✈️",
            "Experience the thrill of aviation! Explore live flight data, test your knowledge, and enjoy exciting games.",
            "✈️"
        ),
        VbnmOnboardCard(
            "Track Flights 🌍",
            "Monitor real-time flight information from around the world. See live aircraft data and learn about aviation.",
            "🌍"
        ),
        VbnmOnboardCard(
            "Test Your Knowledge 📚",
            "Challenge yourself with aviation quizzes across multiple levels. Earn points and unlock rewards!",
            "📚"
        ),
        VbnmOnboardCard(
            "Play & Earn 🎮",
            "Enjoy the Aviator mini-game! Earn points to unlock exclusive items in the shop.",
            "🎮"
        )
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_xybn_welcome)
        
        storageVault = PqzStorageVault(this)
        
        viewPager = findViewById(R.id.viewPager)
        btnNext = findViewById(R.id.btnNext)
        
        val adapter = QwrtOnboardingAdapter(onboardingCards)
        viewPager.adapter = adapter
        
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position == onboardingCards.size - 1) {
                    btnNext.text = "Get Started 🚀"
                } else {
                    btnNext.text = "Next"
                }
            }
        })
        
        btnNext.setOnClickListener {
            if (viewPager.currentItem < onboardingCards.size - 1) {
                viewPager.currentItem = viewPager.currentItem + 1
            } else {
                storageVault.setFirstLaunchComplete()
                startActivity(Intent(this, RtymMenuActivity::class.java))
                finish()
            }
        }
    }
}

class QwrtOnboardingAdapter(private val cards: List<VbnmOnboardCard>) :
    RecyclerView.Adapter<QwrtOnboardingAdapter.ViewHolder>() {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvCardTitle)
        val tvDescription: TextView = view.findViewById(R.id.tvCardDescription)
        val tvEmoji: TextView = view.findViewById(R.id.tvCardEmoji)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_onboard_card, parent, false)
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val card = cards[position]
        holder.tvTitle.text = card.title
        holder.tvDescription.text = card.description
        holder.tvEmoji.text = card.emoji
    }
    
    override fun getItemCount() = cards.size
}

