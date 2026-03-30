package com.example.movieapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val llApName = findViewById<LinearLayout>(R.id.llAppName)
        val tvTagline = findViewById<TextView>(R.id.tvTagline)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        //Load animation
        val slideUpFade = AnimationUtils.loadAnimation(this, R.anim.fade_slide_up)
        val fadeInDelay = AnimationUtils.loadAnimation(this, R.anim.fade_in_delay)

        //Run Animation cho tên app
        llApName.alpha = 1f
        llApName.startAnimation(slideUpFade)

        //Run Amination cho Tag line
        tvTagline.alpha = 1f
        tvTagline.startAnimation(fadeInDelay)

        //ProgressBar fade in sau 600ms
        Handler(Looper.getMainLooper()).postDelayed({
            progressBar.alpha = 1f
            val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in_delay)
            progressBar.startAnimation(fadeIn)
        }, 600L)

        // Chuyển màn hình sau 2 giây
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, SplashActivity::class.java))
            @Suppress("DEPRECATION")
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 2000L)

    }
}