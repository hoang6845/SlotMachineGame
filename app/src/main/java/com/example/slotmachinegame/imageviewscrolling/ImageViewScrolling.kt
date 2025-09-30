package com.example.slotmachinegame.imageviewscrolling

import android.animation.Animator
import android.content.Context
import android.util.AttributeSet
import android.view.FrameMetrics.ANIMATION_DURATION
import android.view.LayoutInflater
import android.view.animation.Animation
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.example.slotmachinegame.R
import com.example.slotmachinegame.databinding.ImageViewScrollingBinding

class ImageViewScrolling(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {
    private var iEventEnd: IEventEnd? = null
    var lastResult =0
    var oldValue = 0
    var numRotate = 0
    private lateinit var binding: ImageViewScrollingBinding

    var value: Int? = null

    val ANIMATION_DURATION = 150

    init {
        binding = ImageViewScrollingBinding.inflate(LayoutInflater.from(context), this, false)
        value = binding.nextImage.tag.toString().toInt()
    }


    fun setEventEnd(event: IEventEnd) {
        this.iEventEnd = event
    }

    fun setValueRandom() {
        binding.currentImage.animate()
            .translationX((-height.toFloat()))
            .setDuration(ANIMATION_DURATION.toLong()).start()

        binding.nextImage.translationY = binding.nextImage.height.toFloat()

        binding.nextImage.animate().translationY(0f).setDuration(ANIMATION_DURATION.toLong())
            .setListener(object : Animator.AnimatorListener{
                override fun onAnimationCancel(animation: Animator) {

                }

                override fun onAnimationEnd(animation: Animator) {
                    setImage(binding.currentImage, oldValue%6)
                    binding.currentImage.translationY = 0f
                    if (oldValue != numRotate){
                        setValueRandom()
                    }
                }

                override fun onAnimationRepeat(animation: Animator) {
                }

                override fun onAnimationStart(animation: Animator) {
                }
            })
    }

    private fun setImage(currentImage: ImageView, i: Int){
        when (i){
            Util._5bounds -> currentImage.setImageResource(R.drawable.fivepounds)
            Util._10bounds -> currentImage.setImageResource(R.drawable.tenpounds)
            Util._50bounds -> currentImage.setImageResource(R.drawable.fiftypounds)
            Util._springbok -> currentImage.setImageResource(R.drawable.springbok)
        }
        currentImage.tag = i
        lastResult = i
    }
}

