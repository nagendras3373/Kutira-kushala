package com.mindmatrix.kutirakushala

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.kutirakushala.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Simple fade in animation for logo
        binding.logoImageView.alpha = 0f
        binding.logoImageView.animate().setDuration(1500).alpha(1f).start()

        Handler(Looper.getMainLooper()).postDelayed({
            // Check if user is logged in via Firebase
            // For now, proceed to onboarding
            startActivity(Intent(this, OnboardingActivity::class.java))
            finish()
        }, 3000)
    }
}
