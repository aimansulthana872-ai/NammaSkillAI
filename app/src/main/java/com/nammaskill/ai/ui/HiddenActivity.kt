package com.nammaskill.ai.ui

import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.animation.ValueAnimator
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.nammaskill.ai.databinding.ActivityHiddenBinding
import com.nammaskill.ai.utils.AnimationUtils.addClickScaleAnimation

class HiddenActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHiddenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHiddenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Fade in entire layout
        binding.rootLayout.alpha = 0f
        binding.rootLayout.animate()
            .alpha(1f)
            .setDuration(300)
            .start()

        // Heart pulse animation
        startHeartPulse()

        // Button click with scale animation
        binding.btnForever.setOnClickListener {
            it.addClickScaleAnimation()
            // Optional: Close after some time or just stay
        }
    }

    private fun startHeartPulse() {
        val scaleX = PropertyValuesHolder.ofFloat(View.SCALE_X, 1f, 1.2f)
        val scaleY = PropertyValuesHolder.ofFloat(View.SCALE_Y, 1f, 1.2f)
        ObjectAnimator.ofPropertyValuesHolder(binding.ivHeart, scaleX, scaleY).apply {
            duration = 1000
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.REVERSE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }
}
