package com.nammaskill.ai.utils

import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator

object AnimationUtils {

    fun View.addClickScaleAnimation(scaleTo: Float = 0.95f, duration: Long = 100) {
        this.animate()
            .scaleX(scaleTo)
            .scaleY(scaleTo)
            .setDuration(duration)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .withEndAction {
                this.animate()
                    .scaleX(1.0f)
                    .scaleY(1.0f)
                    .setDuration(duration)
                    .start()
            }
            .start()
    }

    fun View.fadeIn(duration: Long = 300) {
        this.alpha = 0f
        this.visibility = View.VISIBLE
        this.animate()
            .alpha(1f)
            .setDuration(duration)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()
    }
}
