package com.skyward.iscwaielrsh

import android.content.Context
import android.graphics.*
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.skyward.iscwaielrsh.zxpq.PqzStorageVault
import kotlin.math.min
import kotlin.random.Random

class UiopAviatorGame : AppCompatActivity() {
    
    private lateinit var gameView: MnbGameView
    private lateinit var tvMultiplier: TextView
    private lateinit var btnCashOut: Button
    private lateinit var storageVault: PqzStorageVault
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_uiop_game)
        
        storageVault = PqzStorageVault(this)
        
        gameView = findViewById(R.id.gameView)
        tvMultiplier = findViewById(R.id.tvMultiplier)
        btnCashOut = findViewById(R.id.btnCashOut)
        
        gameView.setOnMultiplierUpdateListener { multiplier ->
            tvMultiplier.text = String.format("%.2fx", multiplier)
        }
        
        gameView.setOnGameOverListener { multiplier ->
            showGameOverDialog(multiplier)
        }
        
        btnCashOut.setOnClickListener {
            gameView.cashOut()
        }
    }
    
    private fun showGameOverDialog(multiplier: Float) {
        val points = (multiplier * 100).toInt()
        storageVault.addPoints(points)
        storageVault.incrementGamesPlayed()
        if (multiplier >= 1.0f) {
            storageVault.incrementWins()
        }
        storageVault.setHighestMultiplier(multiplier)
        
        AlertDialog.Builder(this)
            .setTitle(if (multiplier >= 1.0f) "🎉 Cash Out!" else "💥 Crashed!")
            .setMessage("Multiplier: ${String.format("%.2f", multiplier)}x\nEarned: $points points!")
            .setPositiveButton("Play Again") { _, _ ->
                gameView.resetGame()
            }
            .setNegativeButton("Exit") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
    
    override fun onPause() {
        super.onPause()
        gameView.pauseGame()
    }
    
    override fun onResume() {
        super.onResume()
        gameView.resumeGame()
    }
}

class MnbGameView(context: Context, attrs: android.util.AttributeSet) : View(context, attrs) {
    
    private var multiplier = 1.0f
    private var isGameActive = false
    private var isPaused = false
    private val crashPoint = Random.nextFloat() * 5f + 1.5f
    
    private val paint = Paint().apply {
        isAntiAlias = true
    }
    
    private val planeBitmap: Bitmap
    private var planeX = 100f
    private var planeY = 0f
    private var planeAngle = 0f
    private var viewHeight = 0
    
    private val clouds = mutableListOf<Cloud>()
    private val handler = Handler(Looper.getMainLooper())
    private val updateRunnable = object : Runnable {
        override fun run() {
            if (isGameActive && !isPaused) {
                updateGame()
                invalidate()
                handler.postDelayed(this, 16)
            }
        }
    }
    
    private var onMultiplierUpdate: ((Float) -> Unit)? = null
    private var onGameOver: ((Float) -> Unit)? = null
    
    init {
        planeBitmap = BitmapFactory.decodeResource(resources, R.drawable.plane_sprite)
        startGame()
    }
    
    data class Cloud(var x: Float, var y: Float, var speed: Float)
    
    fun setOnMultiplierUpdateListener(listener: (Float) -> Unit) {
        onMultiplierUpdate = listener
    }
    
    fun setOnGameOverListener(listener: (Float) -> Unit) {
        onGameOver = listener
    }
    
    private fun startGame() {
        multiplier = 1.0f
        isGameActive = true
        planeX = 100f
        viewHeight = if (height > 0) height else 1080
        planeY = viewHeight * 0.65f  // Start at 65% from top (lower position)
        planeAngle = 0f
        clouds.clear()
        
        for (i in 0..5) {
            clouds.add(Cloud(
                Random.nextFloat() * width,
                Random.nextFloat() * viewHeight,
                Random.nextFloat() * 2f + 1f
            ))
        }
        
        handler.post(updateRunnable)
    }
    
    private fun updateGame() {
        if (multiplier >= crashPoint) {
            gameOver(false)
            return
        }
        
        multiplier += 0.01f
        planeY -= 2f
        planeAngle = min(planeAngle + 0.5f, 15f)
        
        // Keep plane within bounds (at least 10% from top)
        val minY = viewHeight * 0.1f
        if (planeY < minY) planeY = minY
        
        clouds.forEach { cloud ->
            cloud.x -= cloud.speed
            if (cloud.x < -100) {
                cloud.x = width.toFloat() + 100
                cloud.y = Random.nextFloat() * viewHeight
            }
        }
        
        onMultiplierUpdate?.invoke(multiplier)
    }
    
    fun cashOut() {
        if (isGameActive) {
            gameOver(true)
        }
    }
    
    private fun gameOver(cashedOut: Boolean) {
        isGameActive = false
        handler.removeCallbacks(updateRunnable)
        onGameOver?.invoke(if (cashedOut) multiplier else 0f)
    }
    
    fun resetGame() {
        startGame()
    }
    
    fun pauseGame() {
        isPaused = true
    }
    
    fun resumeGame() {
        if (isGameActive) {
            isPaused = false
            handler.post(updateRunnable)
        }
    }
    
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        
        // Initialize plane position if needed
        if (viewHeight == 0 && height > 0) {
            viewHeight = height
            planeY = viewHeight * 0.65f
        }
        
        // Draw sky gradient
        val gradient = LinearGradient(
            0f, 0f, 0f, height.toFloat(),
            Color.parseColor("#87CEEB"),
            Color.parseColor("#E0F6FF"),
            Shader.TileMode.CLAMP
        )
        paint.shader = gradient
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)
        paint.shader = null
        
        // Draw clouds
        paint.color = Color.WHITE
        paint.alpha = 150
        clouds.forEach { cloud ->
            canvas.drawCircle(cloud.x, cloud.y, 50f, paint)
            canvas.drawCircle(cloud.x + 40, cloud.y, 40f, paint)
            canvas.drawCircle(cloud.x - 40, cloud.y, 40f, paint)
        }
        paint.alpha = 255
        
        // Draw trajectory line
        paint.color = Color.parseColor("#FFD700")
        paint.strokeWidth = 5f
        paint.style = Paint.Style.STROKE
        val path = Path()
        val startY = viewHeight * 0.95f  // Start near bottom
        path.moveTo(0f, startY)
        for (i in 0..width step 20) {
            val progress = i.toFloat() / width
            val currentMultiplier = 1.0f + (multiplier - 1.0f) * progress
            val y = startY - ((startY - planeY) * (currentMultiplier - 1.0f) / (multiplier - 1.0f).coerceAtLeast(0.01f))
            path.lineTo(i.toFloat(), y)
        }
        canvas.drawPath(path, paint)
        paint.style = Paint.Style.FILL
        
        // Draw plane
        canvas.save()
        canvas.translate(planeX, planeY)
        canvas.rotate(-planeAngle)
        val scaledPlane = Bitmap.createScaledBitmap(planeBitmap, 120, 80, true)
        canvas.drawBitmap(scaledPlane, -60f, -40f, paint)
        canvas.restore()
        
        // Draw multiplier
        paint.color = Color.parseColor("#1976D2")
        paint.textSize = 60f
        paint.textAlign = Paint.Align.CENTER
        paint.isFakeBoldText = true
        paint.setShadowLayer(10f, 0f, 0f, Color.BLACK)
        canvas.drawText(String.format("%.2fx", multiplier), width / 2f, 100f, paint)
        paint.clearShadowLayer()
    }
    
    override fun onTouchEvent(event: MotionEvent): Boolean {
        return true
    }
}

