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

class ImageViewScrolling @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {
    private var iEventEnd: IEventEnd? = null
    var lastResult = 0
    var oldValue = 0
    private var binding: ImageViewScrollingBinding =
        ImageViewScrollingBinding.inflate(LayoutInflater.from(context), this, true)

    var value: Int? = null

    val ANIMATION_DURATION = 150

    init {
        value = binding.nextImage.tag.toString().toInt()
    }


    fun setEventEnd(event: IEventEnd) {
        this.iEventEnd = event
    }

    fun setValueRandom(image: Int, numRotate: Int) {
        binding.currentImage.animate()
            .translationY((-height.toFloat()))
            .setDuration(ANIMATION_DURATION.toLong()).start()

        binding.nextImage.translationY = binding.nextImage.height.toFloat()

        binding.nextImage.animate().translationY(0f).setDuration(ANIMATION_DURATION.toLong())
            .setListener(object : Animator.AnimatorListener {
                override fun onAnimationCancel(animation: Animator) {

                }

                override fun onAnimationEnd(animation: Animator) {
                    setImage(binding.nextImage, oldValue % 6)
                    setImage(binding.currentImage, lastResult)
                    binding.currentImage.translationY = 0f
                    if (oldValue != numRotate) {
                        setValueRandom(image, numRotate)
                        oldValue++
                    } else {
                        lastResult = 0
                        oldValue = 0
                        setImage(binding.nextImage, image)
                        setImage(binding.currentImage, image)
                        iEventEnd?.eventEnd(image % 6, numRotate)
                    }
                }

                override fun onAnimationRepeat(animation: Animator) {
                }

                override fun onAnimationStart(animation: Animator) {
                }
            })
    }

    private fun setImage(currentImage: ImageView, i: Int) {
        when (i) {
            Util._5bounds -> currentImage.setImageResource(R.drawable.fivepounds)
            Util._10bounds -> currentImage.setImageResource(R.drawable.tenpounds)
            Util._50bounds -> currentImage.setImageResource(R.drawable.fiftypounds)
            Util._springbok -> currentImage.setImageResource(R.drawable.springbok)
            Util._alligator -> currentImage.setImageResource(R.drawable.alligator)
            Util._hippo -> currentImage.setImageResource(R.drawable.hippo)
        }
        currentImage.tag = i
        lastResult = i
    }
}

