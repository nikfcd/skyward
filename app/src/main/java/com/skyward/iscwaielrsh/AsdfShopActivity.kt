package com.skyward.iscwaielrsh

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault

data class VcxzShopItem(
    val name: String,
    val price: Int,
    val emoji: String,
    val description: String
)

class AsdfShopActivity : AppCompatActivity() {
    
    private lateinit var storageVault: PqzStorageVault
    private lateinit var tvPoints: TextView
    private lateinit var recyclerView: RecyclerView
    
    private val shopItems = listOf(
        VcxzShopItem("Pilot Badge", 50, "🎖️", "Professional pilot badge"),
        VcxzShopItem("Aviator Sunglasses", 100, "🕶️", "Cool aviator sunglasses"),
        VcxzShopItem("Flight Cap", 150, "🧢", "Classic aviation cap"),
        VcxzShopItem("Leather Jacket", 250, "🧥", "Vintage leather jacket"),
        VcxzShopItem("Flight Map", 80, "🗺️", "Navigation map"),
        VcxzShopItem("Compass", 120, "🧭", "Precision compass"),
        VcxzShopItem("Altimeter", 200, "⏱️", "Professional altimeter"),
        VcxzShopItem("Headset", 180, "🎧", "Aviation headset"),
        VcxzShopItem("Logbook", 90, "📔", "Flight logbook"),
        VcxzShopItem("Model Plane", 300, "🛩️", "Collector's model"),
        VcxzShopItem("Wings Pin", 60, "✈️", "Wings pin badge"),
        VcxzShopItem("Parachute", 400, "🪂", "Emergency parachute")
    )
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_asdf_shop)
        
        storageVault = PqzStorageVault(this)
        
        tvPoints = findViewById(R.id.tvPoints)
        recyclerView = findViewById(R.id.recyclerShop)
        val btnBack: Button = findViewById(R.id.btnBack)
        
        updatePoints()
        
        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = LkjhShopAdapter(shopItems, storageVault) { item ->
            purchaseItem(item)
        }
        
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun updatePoints() {
        tvPoints.text = "⭐ Your Points: ${storageVault.getPoints()}"
    }
    
    private fun purchaseItem(item: VcxzShopItem) {
        if (storageVault.isItemOwned(item.name)) {
            Toast.makeText(this, "✅ You already own this item!", Toast.LENGTH_SHORT).show()
            return
        }
        
        AlertDialog.Builder(this)
            .setTitle("Purchase ${item.name}")
            .setMessage("${item.emoji}\n\n${item.description}\n\nPrice: ${item.price} points")
            .setPositiveButton("Buy") { _, _ ->
                if (storageVault.purchaseItem(item.name, item.price)) {
                    Toast.makeText(this, "✅ Purchased ${item.name}!", Toast.LENGTH_SHORT).show()
                    updatePoints()
                    recyclerView.adapter?.notifyDataSetChanged()
                } else {
                    Toast.makeText(this, "❌ Not enough points!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}

class LkjhShopAdapter(
    private val items: List<VcxzShopItem>,
    private val storageVault: PqzStorageVault,
    private val onItemClick: (VcxzShopItem) -> Unit
) : RecyclerView.Adapter<LkjhShopAdapter.ViewHolder>() {
    
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmoji: TextView = view.findViewById(R.id.tvItemEmoji)
        val tvName: TextView = view.findViewById(R.id.tvItemName)
        val tvPrice: TextView = view.findViewById(R.id.tvItemPrice)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_shop, parent, false)
        return ViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvEmoji.text = item.emoji
        holder.tvName.text = item.name
        
        if (storageVault.isItemOwned(item.name)) {
            holder.tvPrice.text = "✅ OWNED"
            val ownedDrawable = android.graphics.drawable.GradientDrawable()
            ownedDrawable.setColor(android.graphics.Color.parseColor("#4CAF50"))
            ownedDrawable.cornerRadius = 20f
            holder.tvPrice.background = ownedDrawable
            holder.tvPrice.setTextColor(android.graphics.Color.WHITE)
            holder.itemView.alpha = 0.7f
        } else {
            holder.tvPrice.text = "${item.price} pts"
            val priceDrawable = android.graphics.drawable.GradientDrawable()
            priceDrawable.setColor(android.graphics.Color.parseColor("#FFF3E0"))
            priceDrawable.cornerRadius = 20f
            holder.tvPrice.background = priceDrawable
            holder.tvPrice.setTextColor(android.graphics.Color.parseColor("#FF9800"))
            holder.itemView.alpha = 1.0f
        }
        
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }
    
    override fun getItemCount() = items.size
}

