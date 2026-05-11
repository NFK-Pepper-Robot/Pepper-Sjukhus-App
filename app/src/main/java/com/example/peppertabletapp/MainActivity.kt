package com.example.peppertabletapp

import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ImageView
import com.aldebaran.qi.sdk.QiContext
import com.aldebaran.qi.sdk.QiSDK
import com.aldebaran.qi.sdk.RobotLifecycleCallbacks
import com.aldebaran.qi.sdk.builder.AnimateBuilder
import com.aldebaran.qi.sdk.builder.AnimationBuilder
import com.aldebaran.qi.sdk.design.activity.RobotActivity

class MainActivity : RobotActivity(), RobotLifecycleCallbacks {

    private var qiContext: QiContext? = null
    private val handler = Handler(Looper.getMainLooper())
    private var currentPage = 0
    private var mediaPlayer: MediaPlayer? = null
    private var isAnimating = false

    private val images = listOf(
        R.drawable.xray_1, R.drawable.xray_2, R.drawable.xray_3,
        R.drawable.xray_4, R.drawable.xray_5, R.drawable.xray_6,
        R.drawable.xray_7, R.drawable.xray_8, R.drawable.xray_9,
        R.drawable.xray_10
    )

    private val audioFiles = listOf(
        R.raw.audio_2, R.raw.audio_3, R.raw.audio_4,
        R.raw.audio_5, R.raw.audio_6, R.raw.audio_7,
        R.raw.audio_8, R.raw.audio_9, R.raw.audio_10,
        R.raw.audio_11
    )

    private val animations = listOf(
        R.raw.attract_r02,
        R.raw.attract_l02,
        R.raw.attract_r03,
        R.raw.attract_l03,
        R.raw.show_hand_both_01,
        R.raw.show_hand_right_01,
        R.raw.pointfrontl_01,
        R.raw.pointmediumr_01,
        R.raw.show_hand_left_01,
        R.raw.attract_r07
    )

    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        QiSDK.register(this, this)
        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.nextFromTitle).setOnClickListener { showImagePage(0) }
        findViewById<Button>(R.id.nextButton).setOnClickListener {
            currentPage++
            if (currentPage < images.size) showImagePage(currentPage)
        }
    }

    override fun onDestroy() {
        QiSDK.unregister(this, this)
        mediaPlayer?.release()
        super.onDestroy()
    }

    override fun onRobotFocusGained(qiContext: QiContext) {
        this.qiContext = qiContext
        playAudio(R.raw.audio_1)
        Thread { runAnimationWhilePlaying(R.raw.attract_r02) }.start()
    }

    override fun onRobotFocusLost() { qiContext = null }
    override fun onRobotFocusRefused(reason: String) {}

    private fun showImagePage(index: Int) {
        handler.post {
            findViewById<View>(R.id.titlePage).visibility = View.GONE
            findViewById<View>(R.id.imagePage).visibility = View.VISIBLE
            findViewById<ImageView>(R.id.pageImage).setImageResource(images[index])
            val nextBtn = findViewById<Button>(R.id.nextButton)
            if (index == images.size - 1) {
                nextBtn.text = "Avsluta"
                nextBtn.visibility = View.VISIBLE
                nextBtn.setOnClickListener { finishAffinity() }
            } else {
                nextBtn.text = "Nästa"
                nextBtn.visibility = View.VISIBLE
            }
        }
        playAudio(audioFiles[index])
        Thread { runAnimation(animations[index]) }.start()
    }

    private fun runAnimationWhilePlaying(resourceId: Int) {
        isAnimating = true
        while (isAnimating && (mediaPlayer?.isPlaying == true || mediaPlayer == null)) {
            runAnimation(resourceId)
            Thread.sleep(500)
        }
        isAnimating = false
    }

    private fun runAnimation(resourceId: Int) {
        qiContext?.let { ctx ->
            try {
                val animation = AnimationBuilder.with(ctx)
                    .withResources(resourceId)
                    .build()
                val animate = AnimateBuilder.with(ctx)
                    .withAnimation(animation)
                    .build()
                animate.run()
            } catch (e: Exception) {
                android.util.Log.e("Rontgen", "Animation failed: ${e.message}")
            }
        }
    }

    private fun playAudio(resourceId: Int) {
        isAnimating = false
        handler.post {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer.create(this, resourceId)
            mediaPlayer?.setOnCompletionListener { isAnimating = false }
            mediaPlayer?.start()
            isAnimating = true
        }
    }
}
